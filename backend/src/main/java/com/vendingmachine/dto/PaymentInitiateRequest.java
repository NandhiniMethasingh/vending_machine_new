package com.vendingmachine.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PaymentInitiateRequest {
    
    @NotNull(message = "Cart ID is required")
    private Integer cartId;
    
    @NotBlank(message = "Session ID is required")
    private String sessionId;
    
    @NotBlank(message = "Payment method is required")
    private String paymentMethod;
    
    @NotBlank(message = "Idempotency key is required")
    private String idempotencyKey;
    
    private String customerEmail;
    
    @Pattern(regexp = "^\\d{10}$", message = "Phone number must be 10 digits")
    private String customerPhone;
    
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
    
    // Default constructor
    public PaymentInitiateRequest() {}
    
    // Getters and Setters
    public Integer getCartId() {
        return cartId;
    }
    
    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getIdempotencyKey() {
        return idempotencyKey;
    }
    
    public void setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
    }
    
    public String getCustomerEmail() {
        return customerEmail;
    }
    
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
    
    public String getCustomerPhone() {
        return customerPhone;
    }
    
    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
}
