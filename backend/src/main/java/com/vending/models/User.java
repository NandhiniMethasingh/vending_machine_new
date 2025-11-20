package com.vending.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "users_tb")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "user_id_usr", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "email_usr", nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "password_hash_usr", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "full_name_usr", length = 255)
    private String name;

    @Column(name = "phone_usr", length = 50)
    private String phone;

    @Column(name = "role_usr", nullable = false, length = 20)
    private String role = "CUSTOMER";

    @Column(name = "created_at_usr", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "last_login_usr")
    private Instant lastLogin;

    // Default constructor for JPA
    public User() {
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Instant lastLogin) {
        this.lastLogin = lastLogin;
    }
}

