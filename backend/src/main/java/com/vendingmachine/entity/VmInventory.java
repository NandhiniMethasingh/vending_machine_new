package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vm_inventory_master")
public class VmInventory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vmi_id")
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vmi_slt_id", nullable = false)
    private MachineSlot slot;
    
    @Column(name = "vmi_slt_quantity", nullable = false)
    private Integer slotQuantity;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vmi_vending_machine_id", nullable = false)
    private VendingMachine vendingMachine;
    
    @Column(name = "vmi_last_vending_date")
    private LocalDateTime lastVendingDate;
    
    @Column(name = "vmi_last_loading_date")
    private LocalDateTime lastLoadingDate;
    
    @Column(name = "vmi_last_dispense_date")
    private LocalDateTime lastDispenseDate;
    
    @Column(name = "vmi_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "vmi_updated_on")
    private LocalDateTime updatedAt;
    
    @Column(name = "vmi_timestamp")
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
    
    public VmInventory() {}
    
    public VmInventory(MachineSlot slot, Integer slotQuantity, VendingMachine vendingMachine) {
        this.slot = slot;
        this.slotQuantity = slotQuantity;
        this.vendingMachine = vendingMachine;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public MachineSlot getSlot() {
        return slot;
    }
    
    public void setSlot(MachineSlot slot) {
        this.slot = slot;
    }
    
    public Integer getSlotQuantity() {
        return slotQuantity;
    }
    
    public void setSlotQuantity(Integer slotQuantity) {
        this.slotQuantity = slotQuantity;
    }
    
    public VendingMachine getVendingMachine() {
        return vendingMachine;
    }
    
    public void setVendingMachine(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }
    
    public LocalDateTime getLastVendingDate() {
        return lastVendingDate;
    }
    
    public void setLastVendingDate(LocalDateTime lastVendingDate) {
        this.lastVendingDate = lastVendingDate;
    }
    
    public LocalDateTime getLastLoadingDate() {
        return lastLoadingDate;
    }
    
    public void setLastLoadingDate(LocalDateTime lastLoadingDate) {
        this.lastLoadingDate = lastLoadingDate;
    }
    
    public LocalDateTime getLastDispenseDate() {
        return lastDispenseDate;
    }
    
    public void setLastDispenseDate(LocalDateTime lastDispenseDate) {
        this.lastDispenseDate = lastDispenseDate;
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
