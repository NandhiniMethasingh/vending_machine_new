package com.vending.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class OrderCheckoutRequest {
    
    @NotBlank(message = "Session ID is required")
    private String sessionId;
    
    @NotNull(message = "Vending machine ID is required")
    private Integer vmMchId;
    
    private Integer userId; // Optional - for registered users
    
    @NotNull(message = "Payment mode is required")
    private Integer paymentMode;
    
    private String paymentReference;
    
    private String guestUserDetails; // JSON string with guest details for guest orders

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

    public Integer getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(Integer paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public String getGuestUserDetails() {
        return guestUserDetails;
    }

    public void setGuestUserDetails(String guestUserDetails) {
        this.guestUserDetails = guestUserDetails;
    }
}
