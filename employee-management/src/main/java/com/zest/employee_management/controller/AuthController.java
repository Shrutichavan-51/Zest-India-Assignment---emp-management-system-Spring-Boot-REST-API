package com.zest.employee_management.controller;

import com.zest.employee_management.entity.User;
import com.zest.employee_management.repository.UserRepository;
import com.zest.employee_management.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        // Encrypt password using BCrypt
        user.setPassword(
                encoder.encode(user.getPassword())
        );

        // Save user in database
        userRepository.save(user);

        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = userRepository
                .findByUsername(user.getUsername())
                .orElse(null);

        if (dbUser == null) {
            return "User Not Found";
        }

        // Check encrypted password
        if (encoder.matches(
                user.getPassword(),
                dbUser.getPassword())) {

            // Generate JWT token
            return jwtUtil.generateToken(user.getUsername());
        }

        return "Invalid Credentials";
    }
}