package com.xweche.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;
import java.util.List;

public class CreatePropertyRequest {

    @NotBlank(message = "Le titre est requis")
    private String title;

    @NotNull(message = "Le prix est requis")
    @Positive(message = "Le prix doit être positif")
    private BigDecimal price;

    @NotBlank(message = "La ville est requise")
    private String city;

    @NotBlank(message = "Le quartier est requis")
    private String district;

    @Min(value = 0, message = "Le nombre de chambres ne peut pas être négatif")
    private int bedrooms;

    @Min(value = 0, message = "Le nombre de salons ne peut pas être négatif")
    private int livingRooms;

    @Min(value = 0, message = "Le nombre de douches ne peut pas être négatif")
    private int showers;

    private String description;

    @Min(value = 0, message = "Les mois de caution ne peuvent pas être négatifs")
    private int depositMonths;

    @Min(value = 0, message = "Les mois d'avance ne peuvent pas être négatifs")
    private int advanceMonths;

    private List<String> imageUrls;
    private List<String> videoUrls;
    private List<String> amenities;

    // Constructeurs
    public CreatePropertyRequest() {
    }

    // Getters et Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public int getLivingRooms() {
        return livingRooms;
    }

    public void setLivingRooms(int livingRooms) {
        this.livingRooms = livingRooms;
    }

    public int getShowers() {
        return showers;
    }

    public void setShowers(int showers) {
        this.showers = showers;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDepositMonths() {
        return depositMonths;
    }

    public void setDepositMonths(int depositMonths) {
        this.depositMonths = depositMonths;
    }

    public int getAdvanceMonths() {
        return advanceMonths;
    }

    public void setAdvanceMonths(int advanceMonths) {
        this.advanceMonths = advanceMonths;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(List<String> imageUrls) {
        this.imageUrls = imageUrls;
    }

    public List<String> getVideoUrls() {
        return videoUrls;
    }

    public void setVideoUrls(List<String> videoUrls) {
        this.videoUrls = videoUrls;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }
}