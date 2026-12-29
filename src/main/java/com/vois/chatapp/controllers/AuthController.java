package com.vois.chatapp.controllers;

import com.vois.chatapp.entities.User;
import com.vois.chatapp.repositories.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;


        public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
        }

        // Register
    @PostMapping("/register")

    public String register(@Valid @RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return "Error: Username is already taken!";
        }
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("ROLE_CUSTOMER");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);
        return "User registered successfully!";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return "Error: Invalid username or password!";
        }

        Optional<User> existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser.isPresent()
                && passwordEncoder.matches(user.getPassword(), existingUser.get().getPassword())) {
            return "Login successful!";
        }

        return "Error: Invalid username or password!";
    }
}