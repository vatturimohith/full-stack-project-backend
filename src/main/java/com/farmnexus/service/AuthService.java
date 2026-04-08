package com.farmnexus.service;

import com.farmnexus.dto.LoginRequest;
import com.farmnexus.dto.RegisterRequest;
import com.farmnexus.dto.UserResponse;
import com.farmnexus.model.User;
import com.farmnexus.model.UserRole;
import com.farmnexus.repository.UserRepository;
import com.farmnexus.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public UserResponse register(RegisterRequest request) {
        // Validate input
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Username is required");
        }
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }
        if (request.getRole() == null) {
            throw new IllegalArgumentException("Role is required");
        }

        String username = request.getUsername().toLowerCase().trim();

        // Check if username already exists
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Create new user
        String userId = "u-" + UUID.randomUUID();
        User user = new User();
        user.setId(userId);
        user.setName(request.getName().trim());
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setCreatedAt(LocalDateTime.now());
        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        // Generate token
        String token = jwtTokenProvider.generateTokenFromUsername(savedUser.getUsername());

        return new UserResponse(savedUser, token);
    }

    public UserResponse login(LoginRequest request) {
        String username = request.getUsername().toLowerCase().trim();

        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, request.getPassword())
        );

        // Get user
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        // Generate token
        String token = jwtTokenProvider.generateToken(authentication);

        return new UserResponse(user, token);
    }

    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return new UserResponse(user, null);
    }
}
