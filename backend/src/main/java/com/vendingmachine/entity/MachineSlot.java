package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_machine_slots")
public class MachineSlot {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "slt_id")
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slt_vending_machine_id", nullable = false)
    private VendingMachine vendingMachine;
    
    @Column(name = "slt_slot_number", nullable = false)
    private Integer slotNumber;
    
    @Column(name = "slt_max_capacity", nullable = false)
    private Integer maxCapacity;
    
    @Column(name = "slt_rotations")
    private Integer rotations;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slt_item_id")
    private Product item;
    
    @Column(name = "slt_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "slt_updated_on")
    private LocalDateTime updatedAt;
    
    @Column(name = "slt_timestamp")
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
    
    public MachineSlot() {}
    
    public MachineSlot(VendingMachine vendingMachine, Integer slotNumber, Integer maxCapacity) {
        this.vendingMachine = vendingMachine;
        this.slotNumber = slotNumber;
        this.maxCapacity = maxCapacity;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public VendingMachine getVendingMachine() {
        return vendingMachine;
    }
    
    public void setVendingMachine(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }
    
    public Integer getSlotNumber() {
        return slotNumber;
    }
    
    public void setSlotNumber(Integer slotNumber) {
        this.slotNumber = slotNumber;
    }
    
    public Integer getMaxCapacity() {
        return maxCapacity;
    }
    
    public void setMaxCapacity(Integer maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    
    public Integer getRotations() {
        return rotations;
    }
    
    public void setRotations(Integer rotations) {
        this.rotations = rotations;
    }
    
    public Product getItem() {
        return item;
    }
    
    public void setItem(Product item) {
        this.item = item;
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
