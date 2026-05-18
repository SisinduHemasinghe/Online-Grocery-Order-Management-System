package com.grocery.grocerymanagement.user.controller;

import com.grocery.grocerymanagement.config.JwtUtil;
import com.grocery.grocerymanagement.user.model.User;
import com.grocery.grocerymanagement.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String role = request.get("role");
        String password = request.get("password");
        User user;

        if ("ADMIN".equals(role)) {
            String staffId = request.get("staffId");
            user = userService.findByStaffId(staffId);
            if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("message", "Invalid Staff ID or Password");
                return ResponseEntity.status(401).body(Collections.unmodifiableMap(errorResponse));
            }
        } else {
            String email = request.get("email");
            user = userService.findByEmail(email);
            if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("message", "Invalid Email or Password");
                return ResponseEntity.status(401).body(Collections.unmodifiableMap(errorResponse));
            }
        }

        String token = jwtUtil.generateToken(user.getEmail());
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("id", user.getId());
        response.put("role", user.getRole());
        response.put("email", user.getEmail());
        return ResponseEntity.ok(Collections.unmodifiableMap(response));
    }
}