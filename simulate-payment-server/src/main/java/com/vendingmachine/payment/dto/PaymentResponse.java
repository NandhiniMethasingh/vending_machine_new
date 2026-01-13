package com.vendingmachine.payment.dto;

public class PaymentResponse {
    
    private String paymentId;
    private String orderId;
    private boolean success;
    private String message;
    
    // Constructors
    public PaymentResponse() {}
    
    public PaymentResponse(String paymentId, String orderId, boolean success, String message) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.success = success;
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
}
