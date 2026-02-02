package com.xweche.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.xweche.entity.Property;
import com.xweche.entity.User;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    
    // Propriétés disponibles avec pagination
    Page<Property> findByIsAvailableTrueOrderByPublishedAtDesc(Pageable pageable);
    
    // Propriétés par ville
    Page<Property> findByCityAndIsAvailableTrueOrderByPublishedAtDesc(String city, Pageable pageable);
    
    // Propriétés d'un propriétaire
    List<Property> findByOwnerOrderByPublishedAtDesc(User owner);
    
    // Recherche par titre ou description
    @Query("SELECT p FROM Property p WHERE " +
           "(LOWER(p.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "p.isAvailable = true ORDER BY p.publishedAt DESC")
    Page<Property> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    // Compter les propriétés actives d'un owner
    long countByOwnerAndIsAvailableTrue(User owner);
}