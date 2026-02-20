package com.xweche.service;

import com.xweche.dto.PropertyDto;
import com.xweche.entity.Favorite;
import com.xweche.entity.Property;
import com.xweche.entity.User;
import com.xweche.repository.FavoriteRepository;
import com.xweche.repository.PropertyRepository;
import com.xweche.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private PropertyService propertyService;

    @Transactional
    public boolean toggleFavorite(Long userId, Long propertyId) {
        if (favoriteRepository.existsByUserIdAndPropertyId(userId, propertyId)) {
            favoriteRepository.deleteByUserIdAndPropertyId(userId, propertyId);
            // Décrémenter le compteur saves
            propertyRepository.findById(propertyId).ifPresent(p -> {
                if (p.getSaves() > 0) p.setSaves(p.getSaves() - 1);
                propertyRepository.save(p);
            });
            return false;
        } else {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
            Property property = propertyRepository.findById(propertyId)
                    .orElseThrow(() -> new RuntimeException("Propriété non trouvée"));

            Favorite favorite = new Favorite();
            favorite.setUser(user);
            favorite.setProperty(property);
            favoriteRepository.save(favorite);

            // Incrémenter le compteur saves
            property.setSaves(property.getSaves() + 1);
            propertyRepository.save(property);
            return true;
        }
    }

    public List<Long> getFavoriteIds(Long userId) {
        return favoriteRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(f -> f.getProperty().getId())
                .collect(Collectors.toList());
    }

    public boolean isFavorite(Long userId, Long propertyId) {
        return favoriteRepository.existsByUserIdAndPropertyId(userId, propertyId);
    }
}
