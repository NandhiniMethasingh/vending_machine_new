package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_rate_card_master")
public class RateCard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rcm_id")
    private Integer id;
    
    @Column(name = "rcm_person_id", nullable = false)
    private Integer personId;
    
    @Column(name = "rcm_vending_machine_id", nullable = false)
    private Integer vendingMachineId;
    
    @Column(name = "rcm_item_id", nullable = false)
    private Integer itemId;
    
    @Column(name = "rcm_loc_id")
    private Integer locationId;
    
    @Column(name = "rcm_item_price", precision = 10, scale = 2)
    private BigDecimal itemPrice;
    
    @Column(name = "rcm_effective_price_from")
    private LocalDate effectivePriceFrom;
    
    @Column(name = "rcm_effective_price_to")
    private LocalDate effectivePriceTo;
    
    @Column(name = "rcm_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "rcm_updated_on")
    private LocalDateTime updatedAt;
    
    @Column(name = "rcm_timestamp")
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
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Integer getPersonId() {
        return personId;
    }
    
    public void setPersonId(Integer personId) {
        this.personId = personId;
    }
    
    public Integer getVendingMachineId() {
        return vendingMachineId;
    }
    
    public void setVendingMachineId(Integer vendingMachineId) {
        this.vendingMachineId = vendingMachineId;
    }
    
    public Integer getItemId() {
        return itemId;
    }
    
    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }
    
    public Integer getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }
    
    public BigDecimal getItemPrice() {
        return itemPrice;
    }
    
    public void setItemPrice(BigDecimal itemPrice) {
        this.itemPrice = itemPrice;
    }
    
    public LocalDate getEffectivePriceFrom() {
        return effectivePriceFrom;
    }
    
    public void setEffectivePriceFrom(LocalDate effectivePriceFrom) {
        this.effectivePriceFrom = effectivePriceFrom;
    }
    
    public LocalDate getEffectivePriceTo() {
        return effectivePriceTo;
    }
    
    public void setEffectivePriceTo(LocalDate effectivePriceTo) {
        this.effectivePriceTo = effectivePriceTo;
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
