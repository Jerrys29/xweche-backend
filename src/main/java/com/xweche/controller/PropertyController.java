package com.xweche.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.xweche.dto.CreatePropertyRequest;
import com.xweche.dto.PropertyDto;
import com.xweche.entity.User;
import com.xweche.repository.UserRepository;
import com.xweche.service.PropertyService;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "http://localhost:3000")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @Autowired
    private UserRepository userRepository;

    // Helper method to extract User from Authentication
    private User getAuthenticatedUser(Authentication authentication) {
        String phone = authentication.getName();
        return userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    // Endpoint public pour le feed des locataires avec filtres
    @GetMapping("/public")
    public ResponseEntity<Page<PropertyDto>> getPublicProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer bedrooms) {

        Page<PropertyDto> properties = propertyService.getAvailableProperties(page, size, search, city, minPrice, maxPrice, bedrooms);
        return ResponseEntity.ok(properties);
    }

    // Endpoint public pour voir le détail d'une propriété
    @GetMapping("/public/{id}")
    public ResponseEntity<PropertyDto> getPublicProperty(@PathVariable Long id) {
        try {
            PropertyDto property = propertyService.getPropertyById(id);
            return ResponseEntity.ok(property);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Endpoint protégé pour les propriétaires - voir leurs propriétés
    @GetMapping("/owner/my-properties")
    public ResponseEntity<?> getMyProperties(Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            List<PropertyDto> properties = propertyService.getOwnerProperties(user.getId());
            return ResponseEntity.ok(properties);
        } catch (Exception e) {
            e.printStackTrace(); // Log the full stack trace to console
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Endpoint protégé pour créer une propriété
    @PostMapping("/owner/create")
    public ResponseEntity<?> createProperty(@RequestBody CreatePropertyRequest request, Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            PropertyDto property = propertyService.createProperty(request, user.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(property);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Endpoint protégé pour les statistiques de l'owner
    @GetMapping("/owner/stats")
    public ResponseEntity<?> getOwnerStats(Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            Map<String, Object> stats = propertyService.getOwnerStats(user.getId());
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Endpoint protégé pour changer le statut d'une propriété
    @PutMapping("/owner/{id}/status")
    public ResponseEntity<?> updatePropertyStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> statusUpdate,
            Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            boolean isAvailable = statusUpdate.get("isAvailable");

            propertyService.updatePropertyStatus(id, user.getId(), isAvailable);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Modifier une propriété existante
    @PutMapping("/owner/{id}")
    public ResponseEntity<?> updateProperty(
            @PathVariable Long id,
            @RequestBody CreatePropertyRequest request,
            Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            PropertyDto property = propertyService.updateProperty(id, user.getId(), request);
            return ResponseEntity.ok(property);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Supprimer une propriété
    @DeleteMapping("/owner/{id}")
    public ResponseEntity<?> deleteProperty(@PathVariable Long id, Authentication authentication) {
        try {
            User user = getAuthenticatedUser(authentication);
            propertyService.deleteProperty(id, user.getId());
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}