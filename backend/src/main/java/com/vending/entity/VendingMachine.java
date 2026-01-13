package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vending_machines")
public class VendingMachine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vm_mch_id")
    private Integer machineId;
    
    @Column(name = "vm_mch_serial_number", unique = true, nullable = false, length = 128)
    private String serialNumber;
    
    @Column(name = "vm_mch_org_id", nullable = false)
    private Integer orgId;
    
    @Column(name = "vm_mch_status")
    private Integer status;
    
    @Column(name = "vm_mch_last_restocked")
    private LocalDateTime lastRestocked;
    
    @Column(name = "vm_mch_last_maintained")
    private LocalDateTime lastMaintained;
    
    @Column(name = "vm_mch_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "vm_mch_updated_on")
    private LocalDateTime updatedOn;
    
    @Column(name = "vm_mch_timestamp")
    private LocalDateTime timestamp;

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Integer getOrgId() {
        return orgId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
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

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        timestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedOn = LocalDateTime.now();
        timestamp = LocalDateTime.now();
    }
}
