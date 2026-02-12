package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_fulfillment")
public class Fulfillment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ffl_id")
    private Integer fflId;
    
    @Column(name = "ffl_order_id", nullable = false)
    private Integer orderId;
    
    @Column(name = "ffl_vm_mch_id", nullable = false)
    private Integer vmMchId;
    
    @Column(name = "ffl_status", nullable = false)
    private Integer status;
    
    @Column(name = "ffl_initiated_at")
    private LocalDateTime initiatedAt;
    
    @Column(name = "ffl_completed_at")
    private LocalDateTime completedAt;
    
    @Column(name = "ffl_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "ffl_updated_on")
    private LocalDateTime updatedOn;
    
    @Column(name = "ffl_timestamp")
    private LocalDateTime timestamp;

    public Integer getFflId() {
        return fflId;
    }

    public void setFflId(Integer fflId) {
        this.fflId = fflId;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getVmMchId() {
        return vmMchId;
    }

    public void setVmMchId(Integer vmMchId) {
        this.vmMchId = vmMchId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getInitiatedAt() {
        return initiatedAt;
    }

    public void setInitiatedAt(LocalDateTime initiatedAt) {
        this.initiatedAt = initiatedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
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
