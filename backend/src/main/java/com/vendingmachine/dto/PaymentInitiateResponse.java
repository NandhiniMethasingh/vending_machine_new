package com.vendingmachine.dto;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class PaymentInitiateResponse {
    
    private String paymentId;
    private String orderId;
    private String reservationId;
    private BigDecimal amount;
    private String currency;
    private String status;
    private String paymentMethod;
    private LocalDateTime initiatedAt;
    private LocalDateTime expiresAt;
    private String message;
    
    // Default constructor
    public PaymentInitiateResponse() {}
    
    // Constructor with fields
    public PaymentInitiateResponse(String paymentId, String orderId, String reservationId, 
                                  BigDecimal amount, String currency, String status, 
                                  String paymentMethod, LocalDateTime initiatedAt, 
                                  LocalDateTime expiresAt, String message) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.reservationId = reservationId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.initiatedAt = initiatedAt;
        this.expiresAt = expiresAt;
        this.message = message;
    }
    
    // Getters and Setters
    public String getPaymentId() {
        return paymentId;
    }
    
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    
    public String getOrderId() {
        return orderId;
    }
    
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public String getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public LocalDateTime getInitiatedAt() {
        return initiatedAt;
    }
    
    public void setInitiatedAt(LocalDateTime initiatedAt) {
        this.initiatedAt = initiatedAt;
    }
    
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
    
    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
}
