package com.xweche.dto;

import com.xweche.entity.UserRole;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AuthRequest {
    
    @NotBlank(message = "Le téléphone est requis")
    private String phone;
    
    @NotBlank(message = "Le mot de passe est requis")
    private String password;
    
    @NotNull(message = "Le rôle est requis")
    private UserRole role;
    
    // Constructeurs
    public AuthRequest() {}
    
    public AuthRequest(String phone, String password, UserRole role) {
        this.phone = phone;
        this.password = password;
        this.role = role;
    }
    
    // Getters et Setters
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
}