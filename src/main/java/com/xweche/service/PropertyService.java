package com.xweche.service;

import com.xweche.dto.OwnerDto;
import com.xweche.dto.PropertyDto;
import com.xweche.entity.Property;
import com.xweche.entity.User;
import com.xweche.repository.PropertyRepository;
import com.xweche.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyService {
    
    @Autowired
    private PropertyRepository propertyRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public Page<PropertyDto> getAvailableProperties(int page, int size, String city) {
        Pageable pageable = PageRequest.of(page, size);
        
        Page<Property> properties;
        if (city != null && !city.trim().isEmpty()) {
            properties = propertyRepository.findByCityAndIsAvailableTrueOrderByPublishedAtDesc(city, pageable);
        } else {
            properties = propertyRepository.findByIsAvailableTrueOrderByPublishedAtDesc(pageable);
        }
        
        return properties.map(this::convertToDto);
    }
    
    public PropertyDto getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));
        
        // Incrémenter le compteur de vues
        property.setViews(property.getViews() + 1);
        propertyRepository.save(property);
        
        return convertToDto(property);
    }
    
    public List<PropertyDto> getOwnerProperties(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Propriétaire non trouvé"));
        
        List<Property> properties = propertyRepository.findByOwnerOrderByPublishedAtDesc(owner);
        
        return properties.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public void updatePropertyStatus(Long propertyId, Long ownerId, boolean isAvailable) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));
        
        // Vérifier que l'utilisateur est bien le propriétaire
        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cette propriété");
        }
        
        property.setAvailable(isAvailable);
        propertyRepository.save(property);
    }
    
    // Méthode utilitaire pour convertir Property en PropertyDto
    private PropertyDto convertToDto(Property property) {
        PropertyDto dto = new PropertyDto();
        dto.setId(property.getId());
        dto.setTitle(property.getTitle());
        dto.setPrice(property.getPrice());
        dto.setCity(property.getCity());
        dto.setDistrict(property.getDistrict());
        dto.setBedrooms(property.getBedrooms());
        dto.setLivingRooms(property.getLivingRooms());
        dto.setShowers(property.getShowers());
        dto.setImageUrls(property.getImageUrls());
        dto.setVideoUrls(property.getVideoUrls());
        dto.setDescription(property.getDescription());
        dto.setAmenities(property.getAmenities());
        dto.setDepositMonths(property.getDepositMonths());
        dto.setAdvanceMonths(property.getAdvanceMonths());
        dto.setAvailable(property.isAvailable());
        dto.setViews(property.getViews());
        dto.setSaves(property.getSaves());
        dto.setPublishedAt(property.getPublishedAt());
        
        // Convertir le propriétaire
        User owner = property.getOwner();
        int houseCount = (int) propertyRepository.countByOwnerAndIsAvailableTrue(owner);
        
        OwnerDto ownerDto = new OwnerDto(
            owner.getId(),
            owner.getName(),
            owner.getAvatarUrl(),
            owner.isVerified(),
            houseCount
        );
        dto.setOwner(ownerDto);
        
        return dto;
    }
}