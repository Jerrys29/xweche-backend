package com.xweche.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PropertyDto {
    
    private Long id;
    private String title;
    private BigDecimal price;
    private String city;
    private String district;
    private int bedrooms;
    private int livingRooms;
    private int showers;
    private List<String> imageUrls;
    private List<String> videoUrls;
    private String description;
    private List<String> amenities;
    private int depositMonths;
    private int advanceMonths;
    private boolean isAvailable;
    private int views;
    private int saves;
    private LocalDateTime publishedAt;
    
    // Informations du propriétaire (simplifiées)
    private OwnerDto owner;
    
    // Constructeurs
    public PropertyDto() {}
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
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
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }
    
    public OwnerDto getOwner() { return owner; }
    public void setOwner(OwnerDto owner) { this.owner = owner; }
}