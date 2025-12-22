package com.vendingmachine.payment.dto;

import java.time.LocalDateTime;

public class PaymentResponse {
    
    private String paymentId;
    private String orderId;
    private boolean success;
    private String message;
    private String status;
    private LocalDateTime processedAt;
    private String transactionId;
    private String gatewayResponse;
    
    // Constructors
    public PaymentResponse() {}
    
    public PaymentResponse(String paymentId, String orderId, boolean success, String message) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.success = success;
        this.message = message;
        this.processedAt = LocalDateTime.now();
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
    
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getProcessedAt() {
        return processedAt;
    }
    
    public void setProcessedAt(LocalDateTime processedAt) {
        this.processedAt = processedAt;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    public String getGatewayResponse() {
        return gatewayResponse;
    }
    
    public void setGatewayResponse(String gatewayResponse) {
        this.gatewayResponse = gatewayResponse;
    }
}
