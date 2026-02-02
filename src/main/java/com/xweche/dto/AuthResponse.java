package com.xweche.dto;

import com.xweche.entity.UserRole;

public class AuthResponse {
    
    private String token;
    private String type = "Bearer";
    private Long userId;
    private String name;
    private String phone;
    private UserRole role;
    private String city;
    private String avatarUrl;
    private boolean isVerified;
    
    // Constructeurs
    public AuthResponse() {}
    
    public AuthResponse(String token, Long userId, String name, String phone, 
                       UserRole role, String city, String avatarUrl, boolean isVerified) {
        this.token = token;
        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.role = role;
                this.city = city;
        this.avatarUrl = avatarUrl;
        this.isVerified = isVerified;
    }
    
    // Getters et Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    
    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }
}