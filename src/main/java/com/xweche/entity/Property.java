package com.xweche.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "properties")
public class Property {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @Column(nullable = false)
    private String city;
    
    @Column(nullable = false)
    private String district;
    
    private int bedrooms;
    private int livingRooms;
    private int showers;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "property_images", joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "image_url")
    private List<String> imageUrls = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "property_videos", joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "video_url")
    private List<String> videoUrls = new ArrayList<>();

    @Column(columnDefinition = "TEXT")
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "property_amenities", joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "amenity")
    private List<String> amenities = new ArrayList<>();
    
    private int depositMonths;
    private int advanceMonths;
    
    private boolean isAvailable = true;
    private int views = 0;
    private int saves = 0;
    
    @CreationTimestamp
    private LocalDateTime publishedAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    // Constructeurs
    public Property() {}
    
    // Getters et Setters (génère-les avec ton IDE ou ajoute-les manuellement)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    
    public int getBedrooms() { return bedrooms; }
    public void setBedrooms(int bedrooms) { this.bedrooms = bedrooms; }
    
    public int getLivingRooms() { return livingRooms; }
    public void setLivingRooms(int livingRooms) { this.livingRooms = livingRooms; }
    
    public int getShowers() { return showers; }
    public void setShowers(int showers) { this.showers = showers; }
    
    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
    
    public List<String> getVideoUrls() { return videoUrls; }
    public void setVideoUrls(List<String> videoUrls) { this.videoUrls = videoUrls; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public List<String> getAmenities() { return amenities; }
    public void setAmenities(List<String> amenities) { this.amenities = amenities; }
    
    public int getDepositMonths() { return depositMonths; }
    public void setDepositMonths(int depositMonths) { this.depositMonths = depositMonths; }
    
    public int getAdvanceMonths() { return advanceMonths; }
    public void setAdvanceMonths(int advanceMonths) { this.advanceMonths = advanceMonths; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    
    public int getViews() { return views; }
    public void setViews(int views) { this.views = views; }
    
    public int getSaves() { return saves; }
    public void setSaves(int saves) { this.saves = saves; }
    
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}