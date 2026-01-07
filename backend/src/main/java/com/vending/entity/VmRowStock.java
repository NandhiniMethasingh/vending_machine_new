package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vm_row_stock")
public class VmRowStock {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vms_id")
    private Integer vmsId;
    
    @Column(name = "vms_vmi_id")
    private Integer vmsVmiId;
    
    @Column(name = "vms_quantity")
    private Integer vmsQuantity;
    
    @Column(name = "vms_last_vending_date")
    private LocalDateTime vmsLastVendingDate;
    
    @Column(name = "vms_last_loading_date")
    private LocalDateTime vmsLastLoadingDate;
    
    @Column(name = "vms_last_dispense_date")
    private LocalDateTime vmsLastDispenseDate;
    
    @Column(name = "vms_created_at", updatable = false)
    private LocalDateTime vmsCreatedAt;
    
    @Column(name = "vms_updated_on")
    private LocalDateTime vmsUpdatedOn;
    
    @Column(name = "vms_timestamp")
    private LocalDateTime vmsTimestamp;

    public Integer getVmsId() {
        return vmsId;
    }

    public void setVmsId(Integer vmsId) {
        this.vmsId = vmsId;
    }

    public Integer getVmsVmiId() {
        return vmsVmiId;
    }

    public void setVmsVmiId(Integer vmsVmiId) {
        this.vmsVmiId = vmsVmiId;
    }

    public Integer getVmsQuantity() {
        return vmsQuantity;
    }

    public void setVmsQuantity(Integer vmsQuantity) {
        this.vmsQuantity = vmsQuantity;
    }

    public LocalDateTime getVmsLastVendingDate() {
        return vmsLastVendingDate;
    }

    public void setVmsLastVendingDate(LocalDateTime vmsLastVendingDate) {
        this.vmsLastVendingDate = vmsLastVendingDate;
    }

    public LocalDateTime getVmsLastLoadingDate() {
        return vmsLastLoadingDate;
    }

    public void setVmsLastLoadingDate(LocalDateTime vmsLastLoadingDate) {
        this.vmsLastLoadingDate = vmsLastLoadingDate;
    }

    public LocalDateTime getVmsLastDispenseDate() {
        return vmsLastDispenseDate;
    }

    public void setVmsLastDispenseDate(LocalDateTime vmsLastDispenseDate) {
        this.vmsLastDispenseDate = vmsLastDispenseDate;
    }

    public LocalDateTime getVmsCreatedAt() {
        return vmsCreatedAt;
    }

    public void setVmsCreatedAt(LocalDateTime vmsCreatedAt) {
        this.vmsCreatedAt = vmsCreatedAt;
    }

    public LocalDateTime getVmsUpdatedOn() {
        return vmsUpdatedOn;
    }

    public void setVmsUpdatedOn(LocalDateTime vmsUpdatedOn) {
        this.vmsUpdatedOn = vmsUpdatedOn;
    }

    public LocalDateTime getVmsTimestamp() {
        return vmsTimestamp;
    }

    public void setVmsTimestamp(LocalDateTime vmsTimestamp) {
        this.vmsTimestamp = vmsTimestamp;
    }

    @PrePersist
    protected void onCreate() {
        vmsCreatedAt = LocalDateTime.now();
        vmsTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        vmsUpdatedOn = LocalDateTime.now();
        vmsTimestamp = LocalDateTime.now();
    }
}
