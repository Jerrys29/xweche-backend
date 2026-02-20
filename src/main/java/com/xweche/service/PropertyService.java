package com.xweche.service;

import com.xweche.dto.CreatePropertyRequest;
import com.xweche.dto.OwnerDto;
import com.xweche.dto.PropertyDto;
import com.xweche.entity.Property;
import com.xweche.entity.User;
import com.xweche.entity.UserRole;
import com.xweche.repository.ConversationRepository;
import com.xweche.repository.PropertyRepository;
import com.xweche.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ConversationRepository conversationRepository;

    @Transactional(readOnly = true)
    public Page<PropertyDto> getAvailableProperties(int page, int size, String search, String city,
                                                     BigDecimal minPrice, BigDecimal maxPrice, Integer bedrooms) {
        Pageable pageable = PageRequest.of(page, size);

        // Si tous les filtres sont vides, utiliser la requête simple
        boolean noFilters = (search == null || search.isBlank()) &&
                            (city == null || city.isBlank()) &&
                            minPrice == null && maxPrice == null && bedrooms == null;

        if (noFilters) {
            return propertyRepository.findByIsAvailableTrueOrderByPublishedAtDesc(pageable).map(this::convertToDto);
        }

        // Normaliser les paramètres optionnels
        String searchParam = (search != null && !search.isBlank()) ? search.trim() : null;
        String cityParam = (city != null && !city.isBlank()) ? city.trim() : null;

        return propertyRepository.findWithFilters(searchParam, cityParam, minPrice, maxPrice, bedrooms, pageable)
                .map(this::convertToDto);
    }

    public Map<String, Object> getOwnerStats(Long ownerId) {
        long totalHouses = propertyRepository.countByOwnerId(ownerId);
        long activeHouses = propertyRepository.countByOwnerIdAndIsAvailableTrue(ownerId);
        long totalViews = propertyRepository.sumViewsByOwnerId(ownerId);
        Integer totalUnread = conversationRepository.countTotalOwnerUnread(ownerId);

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalHouses", totalHouses);
        stats.put("activeHouses", activeHouses);
        stats.put("totalViews", totalViews);
        stats.put("unreadMessages", totalUnread != null ? totalUnread : 0);
        return stats;
    }

    @Transactional
    public PropertyDto getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));

        // Incrémenter le compteur de vues
        property.setViews(property.getViews() + 1);
        propertyRepository.save(property);

        return convertToDto(property);
    }

    @Transactional(readOnly = true)
    public List<PropertyDto> getOwnerProperties(Long ownerId) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Propriétaire non trouvé"));

        List<Property> properties = propertyRepository.findByOwnerOrderByPublishedAtDesc(owner);

        return properties.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void updatePropertyStatus(Long propertyId, Long ownerId, boolean isAvailable) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));

        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cette propriété");
        }

        property.setAvailable(isAvailable);
        propertyRepository.save(property);
    }

    @Transactional
    public PropertyDto updateProperty(Long propertyId, Long ownerId, CreatePropertyRequest request) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));

        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cette propriété");
        }

        property.setTitle(request.getTitle());
        property.setPrice(request.getPrice());
        property.setCity(request.getCity());
        property.setDistrict(request.getDistrict());
        property.setBedrooms(request.getBedrooms());
        property.setLivingRooms(request.getLivingRooms());
        property.setShowers(request.getShowers());
        property.setDescription(request.getDescription());
        property.setDepositMonths(request.getDepositMonths());
        property.setAdvanceMonths(request.getAdvanceMonths());
        if (request.getImageUrls() != null) property.setImageUrls(request.getImageUrls());
        if (request.getVideoUrls() != null) property.setVideoUrls(request.getVideoUrls());
        if (request.getAmenities() != null) property.setAmenities(request.getAmenities());

        property = propertyRepository.save(property);
        return convertToDto(property);
    }

    @Transactional
    public void deleteProperty(Long propertyId, Long ownerId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));

        if (!property.getOwner().getId().equals(ownerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à supprimer cette propriété");
        }

        propertyRepository.delete(property);
    }

    // Ajouter cette méthode à la classe PropertyService existante

    @Transactional
    public PropertyDto createProperty(CreatePropertyRequest request, Long ownerId) {
        // Vérifier que l'utilisateur est bien un propriétaire
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Propriétaire non trouvé"));

        if (owner.getRole() != UserRole.OWNER) {
            throw new RuntimeException("Seuls les propriétaires peuvent créer des annonces");
        }

        // Créer la nouvelle propriété
        Property property = new Property();
        property.setOwner(owner);
        property.setTitle(request.getTitle());
        property.setPrice(request.getPrice());
        property.setCity(request.getCity());
        property.setDistrict(request.getDistrict());
        property.setBedrooms(request.getBedrooms());
        property.setLivingRooms(request.getLivingRooms());
        property.setShowers(request.getShowers());
        property.setDescription(request.getDescription());
        property.setDepositMonths(request.getDepositMonths());
        property.setAdvanceMonths(request.getAdvanceMonths());
        property.setAvailable(true);

        // Ajouter les listes (images, vidéos, équipements)
        if (request.getImageUrls() != null) {
            property.setImageUrls(request.getImageUrls());
        }
        if (request.getVideoUrls() != null) {
            property.setVideoUrls(request.getVideoUrls());
        }
        if (request.getAmenities() != null) {
            property.setAmenities(request.getAmenities());
        }

        // Sauvegarder
        property = propertyRepository.save(property);

        // Retourner le DTO
        return convertToDto(property);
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
                houseCount);
        dto.setOwner(ownerDto);

        return dto;
    }
}