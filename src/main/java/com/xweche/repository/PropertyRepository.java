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
    
    // Filtre avancé avec recherche, prix, et chambres
    @Query("SELECT p FROM Property p WHERE " +
           "p.isAvailable = true AND " +
           "(:search IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(p.city) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(p.district) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:city IS NULL OR LOWER(p.city) = LOWER(:city)) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) AND " +
           "(:bedrooms IS NULL OR p.bedrooms >= :bedrooms) " +
           "ORDER BY p.publishedAt DESC")
    Page<Property> findWithFilters(
            @Param("search") String search,
            @Param("city") String city,
            @Param("minPrice") java.math.BigDecimal minPrice,
            @Param("maxPrice") java.math.BigDecimal maxPrice,
            @Param("bedrooms") Integer bedrooms,
            Pageable pageable);

    // Compter les propriétés actives d'un owner
    long countByOwnerAndIsAvailableTrue(User owner);

    // Statistiques owner : total vues
    @Query("SELECT COALESCE(SUM(p.views), 0) FROM Property p WHERE p.owner.id = :ownerId")
    long sumViewsByOwnerId(@Param("ownerId") Long ownerId);

    // Statistiques owner : total propriétés
    long countByOwnerId(Long ownerId);

    // Statistiques owner : propriétés actives
    long countByOwnerIdAndIsAvailableTrue(Long ownerId);
}