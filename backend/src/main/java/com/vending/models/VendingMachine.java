package com.vending.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tb_vending_machines")
public class VendingMachine {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "mch_id", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "mch_secret", nullable = false, unique = true, length = 128)
    private String secret;

    @Column(name = "mch_location", length = 255)
    private String location;

    @Column(name = "mch_status", nullable = false)
    private Integer status = 1; // Default to ACTIVE

    @Column(name = "mch_last_restocked")
    private Instant lastRestocked;

    @Column(name = "mch_last_maintained")
    private Instant lastMaintained;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    // Default constructor for JPA
    public VendingMachine() {
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Instant getLastRestocked() {
        return lastRestocked;
    }

    public void setLastRestocked(Instant lastRestocked) {
        this.lastRestocked = lastRestocked;
    }

    public Instant getLastMaintained() {
        return lastMaintained;
    }

    public void setLastMaintained(Instant lastMaintained) {
        this.lastMaintained = lastMaintained;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
