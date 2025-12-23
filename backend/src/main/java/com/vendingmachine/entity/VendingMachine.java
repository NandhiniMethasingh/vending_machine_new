package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vending_machines")
public class VendingMachine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mch_id")
    private Integer id;
    
    @Column(name = "mch_serial_number", nullable = false, unique = true, length = 128)
    private String serialNumber;
    
    @Column(name = "mch_org_id", nullable = false)
    private Integer organizationId;
    
    @Column(name = "mch_status")
    private Integer status;
    
    @Column(name = "mch_last_restocked")
    private LocalDateTime lastRestocked;
    
    @Column(name = "mch_last_maintained")
    private LocalDateTime lastMaintained;
    
    @Column(name = "mch_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "mch_updated_on")
    private LocalDateTime updatedAt;
    
    @Column(name = "mch_timestamp")
    private LocalDateTime timestamp;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        timestamp = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
        timestamp = LocalDateTime.now();
    }
    
    public VendingMachine() {}
    
    public VendingMachine(String serialNumber, Integer organizationId) {
        this.serialNumber = serialNumber;
        this.organizationId = organizationId;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getSerialNumber() {
        return serialNumber;
    }
    
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    
    public Integer getOrganizationId() {
        return organizationId;
    }
    
    public void setOrganizationId(Integer organizationId) {
        this.organizationId = organizationId;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public LocalDateTime getLastRestocked() {
        return lastRestocked;
    }
    
    public void setLastRestocked(LocalDateTime lastRestocked) {
        this.lastRestocked = lastRestocked;
    }
    
    public LocalDateTime getLastMaintained() {
        return lastMaintained;
    }
    
    public void setLastMaintained(LocalDateTime lastMaintained) {
        this.lastMaintained = lastMaintained;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
