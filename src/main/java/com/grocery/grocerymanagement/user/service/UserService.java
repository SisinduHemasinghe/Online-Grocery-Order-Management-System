package com.grocery.grocerymanagement.user.service;

import com.grocery.grocerymanagement.user.model.User;
import com.grocery.grocerymanagement.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerUser(User user, String adminCode) {
        if (user.getRole() == User.Role.ADMIN) {
            if (!"248".equals(adminCode)) {
                throw new RuntimeException("Invalid Admin Master Code");
            }
            if (user.getStaffId() == null || user.getStaffId().isEmpty()) {
                throw new RuntimeException("Staff ID is required for Admin");
            }
            if (userRepository.existsByStaffId(user.getStaffId())) {
                throw new RuntimeException("Staff ID already registered");
            }
        } else {
            if (userRepository.existsByEmail(user.getEmail())) {
                throw new RuntimeException("Email already registered");
            }
            user.setRole(User.Role.CUSTOMER);
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User findByStaffId(String staffId) {
        return userRepository.findByStaffId(staffId).orElse(null);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User updateUser(Long id, User updatedUser) {
        User existing = getUserById(id);
        existing.setName(updatedUser.getName());
        existing.setEmail(updatedUser.getEmail());
        return userRepository.save(existing);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}