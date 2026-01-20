package com.springlove.chef_kitchen_app.dto;

import com.springlove.chef_kitchen_app.enums.ProviderEnum;

import java.time.LocalDateTime;
import java.util.List;

public class UserProfileResponseDTO {

    private int id;

    private String username;

    private ProviderEnum provider;

    private String providerUserId;

    private String email;

    private LocalDateTime createdAt;

    private List<String> roles;

    private Boolean isEnabled;

    public UserProfileResponseDTO() {
    }

    public UserProfileResponseDTO(int id, String username, ProviderEnum provider, String providerUserId, String email, LocalDateTime createdAt, List<String> roles, Boolean isEnabled) {
        this.id = id;
        this.username = username;
        this.provider = provider;
        this.providerUserId = providerUserId;
        this.email = email;
        this.createdAt = createdAt;
        this.roles = roles;
        this.isEnabled = isEnabled;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public ProviderEnum getProvider() {
        return provider;
    }

    public void setProvider(ProviderEnum provider) {
        this.provider = provider;
    }

    public String getProviderUserId() {
        return providerUserId;
    }

    public void setProviderUserId(String providerUserId) {
        this.providerUserId = providerUserId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getEnabled() {
        return isEnabled;
    }

    public void setEnabled(Boolean enabled) {
        isEnabled = enabled;
    }
}
