package com.xweche.controller;

import com.xweche.entity.User;
import com.xweche.repository.UserRepository;
import com.xweche.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/favorites")
@CrossOrigin(origins = "http://localhost:3000")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @Autowired
    private UserRepository userRepository;

    private User getAuthenticatedUser(Authentication authentication) {
        String phone = authentication.getName();
        return userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    // Toggle favori (ajouter ou retirer)
    @PostMapping("/{propertyId}")
    public ResponseEntity<?> toggleFavorite(@PathVariable Long propertyId, Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            boolean isFavorited = favoriteService.toggleFavorite(user.getId(), propertyId);
            return ResponseEntity.ok(Map.of("isFavorited", isFavorited));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Liste des IDs de mes favoris
    @GetMapping
    public ResponseEntity<?> getMyFavorites(Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            List<Long> ids = favoriteService.getFavoriteIds(user.getId());
            return ResponseEntity.ok(ids);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Vérifier si une propriété est en favori
    @GetMapping("/{propertyId}")
    public ResponseEntity<?> checkFavorite(@PathVariable Long propertyId, Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            boolean isFavorited = favoriteService.isFavorite(user.getId(), propertyId);
            return ResponseEntity.ok(Map.of("isFavorited", isFavorited));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
