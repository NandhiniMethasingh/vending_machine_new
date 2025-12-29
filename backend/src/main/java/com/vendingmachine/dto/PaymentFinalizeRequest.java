package com.vendingmachine.dto;

import jakarta.validation.constraints.NotNull;

public class PaymentFinalizeRequest {
    
    @NotNull(message = "Payment ID is required")
    private String paymentId;
    
    @NotNull(message = "Gateway payment ID is required")
    private String gatewayPaymentId;
    
    private String gatewayResponse;
    private Boolean forceComplete;
    
    // Default constructor
    public PaymentFinalizeRequest() {}
    
    // Getters and Setters
    public String getPaymentId() {
        return paymentId;
    }
    
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    
    public String getGatewayPaymentId() {
        return gatewayPaymentId;
    }
    
    public void setGatewayPaymentId(String gatewayPaymentId) {
        this.gatewayPaymentId = gatewayPaymentId;
    }
    
    public String getGatewayResponse() {
        return gatewayResponse;
    }
    
    public void setGatewayResponse(String gatewayResponse) {
        this.gatewayResponse = gatewayResponse;
    }
    
    public Boolean getForceComplete() {
        return forceComplete;
    }
    
    public void setForceComplete(Boolean forceComplete) {
        this.forceComplete = forceComplete;
    }
}
