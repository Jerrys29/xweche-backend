package com.xweche.dto;

public class OwnerDto {
    
    private Long id;
    private String name;
    private String avatarUrl;
    private boolean isVerified;
    private int houseCount;
    
    // Constructeurs
    public OwnerDto() {}
    
    public OwnerDto(Long id, String name, String avatarUrl, boolean isVerified, int houseCount) {
        this.id = id;
        this.name = name;
        this.avatarUrl = avatarUrl;
        this.isVerified = isVerified;
        this.houseCount = houseCount;
    }
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    
    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }
    
    public int getHouseCount() { return houseCount; }
    public void setHouseCount(int houseCount) { this.houseCount = houseCount; }
}