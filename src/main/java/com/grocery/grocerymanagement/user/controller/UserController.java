package com.grocery.grocerymanagement.user.controller;

import com.grocery.grocerymanagement.user.model.User;
import com.grocery.grocerymanagement.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody java.util.Map<String, Object> request) {
        User user = new User();
        user.setName((String) request.get("name"));
        user.setEmail((String) request.get("email"));
        user.setPassword((String) request.get("password"));
        user.setRole(User.Role.valueOf((String) request.get("role")));
        user.setStaffId((String) request.get("staffId"));

        String adminCode = (String) request.get("adminCode");

        return ResponseEntity.ok(userService.registerUser(user, adminCode));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userService.updateUser(id, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}