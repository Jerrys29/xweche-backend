package com.xweche.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.xweche.dto.AuthRequest;
import com.xweche.dto.AuthResponse;
import com.xweche.dto.RegisterRequest;
import com.xweche.dto.UpdateProfileRequest;
import com.xweche.entity.User;
import com.xweche.repository.UserRepository;
import com.xweche.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    
    @Autowired
    private AuthService authService;

    @Autowired
    private UserRepository userRepository;
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        try {
            AuthResponse response = authService.register(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/me")
    public ResponseEntity<AuthResponse> getCurrentUser(Authentication authentication) {
        try {
            Long userId = (Long) authentication.getDetails();
            User user = authService.getCurrentUser(userId);
            
            AuthResponse response = new AuthResponse(
                null, // Pas besoin de renvoyer le token
                user.getId(),
                user.getName(),
                user.getPhone(),
                user.getRole(),
                user.getCity(),
                user.getAvatarUrl(),
                user.isVerified()
            );
            
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestBody UpdateProfileRequest request, Authentication authentication) {
        try {
            Long userId = (Long) authentication.getDetails();
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            if (request.getName() != null && !request.getName().isBlank()) {
                user.setName(request.getName());
            }
            if (request.getCity() != null) {
                user.setCity(request.getCity());
            }
            if (request.getAvatarUrl() != null) {
                user.setAvatarUrl(request.getAvatarUrl());
            }
            userRepository.save(user);

            AuthResponse response = new AuthResponse(
                null,
                user.getId(),
                user.getName(),
                user.getPhone(),
                user.getRole(),
                user.getCity(),
                user.getAvatarUrl(),
                user.isVerified()
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}