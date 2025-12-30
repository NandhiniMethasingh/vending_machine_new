package com.vendingmachine.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_cart")
public class Cart {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "crt_id")
    private Integer id;
    
    @Column(name = "crt_session_id", nullable = false, length = 64)
    private String sessionId;
    
    @Column(name = "crt_machine_id", nullable = false)
    private Integer machineId;
    
    @Column(name = "crt_total_pieces", columnDefinition = "INT DEFAULT 0")
    private Integer totalPieces = 0;
    
    @Column(name = "crt_total_amount", precision = 10, scale = 2)
    private BigDecimal totalAmount = BigDecimal.ZERO;
    
    @Column(name = "crt_status")
    private Integer status;
    
    @Column(name = "crt_created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "crt_updated_on")
    private LocalDateTime updatedAt;
    
    @Column(name = "crt_timestamp")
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
    
    // Constructors
    public Cart() {}
    
    public Cart(String sessionId, Integer machineId) {
        this.sessionId = sessionId;
        this.machineId = machineId;
    }
    
    // Getters and Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public Integer getMachineId() {
        return machineId;
    }
    
    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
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
