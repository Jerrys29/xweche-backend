package com.xweche.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.xweche.dto.AuthRequest;
import com.xweche.dto.AuthResponse;
import com.xweche.dto.RegisterRequest;
import com.xweche.entity.User;
import com.xweche.repository.UserRepository;
import com.xweche.security.JwtUtil;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public AuthResponse login(AuthRequest request) {
        // Vérifier si l'utilisateur existe avec ce téléphone et ce rôle
        User user = userRepository.findByPhoneAndRole(request.getPhone(), request.getRole())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé ou rôle incorrect"));
        
        // Vérifier le mot de passe
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }
        
        // Générer le token JWT
        String token = jwtUtil.generateToken(
            user.getPhone(), 
            user.getRole().name(), 
            user.getId()
        );
        
        // Retourner la réponse
        return new AuthResponse(
            token,
            user.getId(),
            user.getName(),
            user.getPhone(),
            user.getRole(),
            user.getCity(),
            user.getAvatarUrl(),
            user.isVerified()
        );
    }
    
    public AuthResponse register(RegisterRequest request) {
        // Vérifier si le téléphone existe déjà
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Ce numéro de téléphone est déjà utilisé");
        }
        
        // Créer le nouvel utilisateur
        User user = new User();
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setCity(request.getCity());
        
        // Générer une URL d'avatar par défaut
        user.setAvatarUrl("https://picsum.photos/seed/" + request.getPhone() + "/200");
        
        // Sauvegarder
        user = userRepository.save(user);
        
        // Générer le token JWT
        String token = jwtUtil.generateToken(
            user.getPhone(), 
            user.getRole().name(), 
            user.getId()
        );
        
        // Retourner la réponse
        return new AuthResponse(
            token,
            user.getId(),
            user.getName(),
            user.getPhone(),
            user.getRole(),
            user.getCity(),
            user.getAvatarUrl(),
            user.isVerified()
        );
    }
    
    public User getCurrentUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }
}