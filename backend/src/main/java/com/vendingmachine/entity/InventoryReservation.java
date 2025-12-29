package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_inventory_reservations")
public class InventoryReservation {
    
    @Id
    @Column(name = "res_id")
    private String id;
    
    @Column(name = "res_machine_id", nullable = false)
    private Long machineId;
    
    @Column(name = "res_slot_id", nullable = false)
    private Long slotId;
    
    @Column(name = "res_item_id", nullable = false)
    private Long itemId;
    
    @Column(name = "res_quantity", nullable = false)
    private Integer quantity;
    
    @Column(name = "res_status", nullable = false)
    private String status; // RESERVED, CONFIRMED, RELEASED, EXPIRED
    
    @Column(name = "res_order_id")
    private String orderId;
    
    @Column(name = "res_payment_id")
    private String paymentId;
    
    @Column(name = "res_expires_at", nullable = false)
    private LocalDateTime expiresAt;
    
    @Column(name = "res_created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "res_updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "res_metadata", columnDefinition = "TEXT")
    private String metadata;
    
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
        if (expiresAt == null) {
            expiresAt = now.plusMinutes(15); // Default 15 min expiry
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public Long getSlotId() {
        return slotId;
    }

    public void setSlotId(Long slotId) {
        this.slotId = slotId;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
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

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }
}
