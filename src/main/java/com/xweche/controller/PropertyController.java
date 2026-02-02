package com.xweche.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.xweche.dto.PropertyDto;
import com.xweche.service.PropertyService;

@RestController
@RequestMapping("/api/properties")
@CrossOrigin(origins = "http://localhost:3000")
public class PropertyController {
    
    @Autowired
    private PropertyService propertyService;
    
    // Endpoint public pour le feed des locataires
    @GetMapping("/public")
    public ResponseEntity<Page<PropertyDto>> getPublicProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String city) {
        
        Page<PropertyDto> properties = propertyService.getAvailableProperties(page, size, city);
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
    public ResponseEntity<List<PropertyDto>> getMyProperties(Authentication authentication) {
        try {
            Long ownerId = (Long) authentication.getDetails();
            List<PropertyDto> properties = propertyService.getOwnerProperties(ownerId);
            return ResponseEntity.ok(properties);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Endpoint protégé pour changer le statut d'une propriété
    @PutMapping("/owner/{id}/status")
    public ResponseEntity<Void> updatePropertyStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> statusUpdate,
            Authentication authentication) {
        try {
            Long ownerId = (Long) authentication.getDetails();
            boolean isAvailable = statusUpdate.get("isAvailable");
            
            propertyService.updatePropertyStatus(id, ownerId, isAvailable);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}