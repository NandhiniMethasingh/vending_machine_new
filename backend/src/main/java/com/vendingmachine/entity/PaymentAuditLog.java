package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_payment_audit_log")
public class PaymentAuditLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long id;
    
    @Column(name = "log_payment_id", nullable = false)
    private String paymentId;
    
    @Column(name = "log_action", nullable = false)
    private String action; // e.g., PAYMENT_INITIATED, PAYMENT_VERIFIED, PAYMENT_COMPLETED, etc.
    
    @Column(name = "log_status", nullable = false)
    private String status; // The payment status after this action
    
    @Column(name = "log_message")
    private String message;
    
    @Column(name = "log_metadata", columnDefinition = "TEXT")
    private String metadata; // JSON string with additional context
    
    @Column(name = "log_created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "log_created_by")
    private String createdBy; // Could be user ID, system, or service name
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (createdBy == null) {
            createdBy = "SYSTEM";
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
