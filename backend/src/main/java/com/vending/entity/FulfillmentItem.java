package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_fulfillment_items")
public class FulfillmentItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ffli_id")
    private Integer ffliId;
    
    @Column(name = "ffli_ffl_id", nullable = false)
    private Integer fflId;
    
    @Column(name = "ffli_vm_mch_id", nullable = false)
    private Integer vmMchId;
    
    @Column(name = "ffli_row_id", nullable = false)
    private Integer rowId;
    
    @Column(name = "ffli_item_id", nullable = false)
    private Integer itemId;
    
    @Column(name = "ffli_quantity", nullable = false)
    private Integer quantity;
    
    @Column(name = "ffli_requested_qty", nullable = false)
    private Integer requestedQty;
    
    @Column(name = "ffli_delivered_qty", nullable = false)
    private Integer deliveredQty;
    
    @Column(name = "ffli_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "ffli_updated_on")
    private LocalDateTime updatedOn;
    
    @Column(name = "ffli_timestamp")
    private LocalDateTime timestamp;

    public Integer getFfliId() {
        return ffliId;
    }

    public void setFfliId(Integer ffliId) {
        this.ffliId = ffliId;
    }

    public Integer getFflId() {
        return fflId;
    }

    public void setFflId(Integer fflId) {
        this.fflId = fflId;
    }

    public Integer getVmMchId() {
        return vmMchId;
    }

    public void setVmMchId(Integer vmMchId) {
        this.vmMchId = vmMchId;
    }

    public Integer getRowId() {
        return rowId;
    }

    public void setRowId(Integer rowId) {
        this.rowId = rowId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getRequestedQty() {
        return requestedQty;
    }

    public void setRequestedQty(Integer requestedQty) {
        this.requestedQty = requestedQty;
    }

    public Integer getDeliveredQty() {
        return deliveredQty;
    }

    public void setDeliveredQty(Integer deliveredQty) {
        this.deliveredQty = deliveredQty;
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
