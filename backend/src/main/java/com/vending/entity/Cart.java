package com.vending.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_cart")
public class Cart {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "crt_id")
    private Integer cartId;
    
    @Column(name = "crt_session_id", nullable = false, length = 64)
    private String sessionId;
    
    @Column(name = "crt_vm_mch_id", nullable = false)
    private Integer vmMchId;
    
    @Column(name = "crt_user_id")
    private Integer userId;

    @Column(name = "crt_cus_person_id")
    private Integer cusPersonId;

    @Column(name = "crt_total_pieces")
    private Integer totalPieces = 0;
    
    @Column(name = "crt_total_amount", precision = 10, scale = 2)
    private BigDecimal totalAmount = BigDecimal.ZERO;
    
    @Column(name = "crt_status")
    private Integer status = 1; // 1 = Active, 2 = Inactive
    
    @Column(name = "crt_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "crt_updated_on")
    private LocalDateTime updatedOn;
    
    @Column(name = "crt_timestamp")
    private LocalDateTime timestamp;

    public Integer getCartId() {
        return cartId;
    }

    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }
    
    // Alias method for consistency with database column name
    public Integer getCrtId() {
        return cartId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getVmMchId() {
        return vmMchId;
    }

    public void setVmMchId(Integer vmMchId) {
        this.vmMchId = vmMchId;
    }
    
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getCusPersonId() {
        return cusPersonId;
    }

    public void setCusPersonId(Integer cusPersonId) {
    this.cusPersonId = cusPersonId;
    }


    public Integer getTotalPieces() {
        return totalPieces;
    }

    public void setTotalPieces(Integer totalPieces) {
        this.totalPieces = totalPieces;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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
