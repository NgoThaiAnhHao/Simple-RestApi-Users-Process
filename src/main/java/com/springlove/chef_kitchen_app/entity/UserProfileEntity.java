package com.springlove.chef_kitchen_app.entity;

import com.springlove.chef_kitchen_app.enums.ProviderEnum;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users_identities")
public class UserProfileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "username")
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(name = "provider")
    private ProviderEnum provider;

    @Column(name = "provider_user_id")
    private String providerUserId;

    @Column(name = "email")
    private String email;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void add() {
        this.provider = ProviderEnum.DEFAULT;
        this.createdAt = LocalDateTime.now();
    }

    public UserProfileEntity() {
    }

    public UserProfileEntity(int id, String username, ProviderEnum provider, String providerUserId, String email, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.provider = provider;
        this.providerUserId = providerUserId;
        this.email = email;
        this.createdAt = createdAt;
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
}
