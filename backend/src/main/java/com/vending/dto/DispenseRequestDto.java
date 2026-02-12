package com.vending.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class DispenseRequestDto {
    
    @NotBlank(message = "Session ID is required")
    private String sessionId;
    
    @NotNull(message = "Order ID is required")
    @Positive(message = "Order ID must be positive")
    private Integer orderId;
    
    @NotNull(message = "Vending machine ID is required")
    @Positive(message = "Vending machine ID must be positive")
    private Integer vmMchId;
    
    @NotBlank(message = "Payment reference is required")
    private String paymentReference;

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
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

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }
}
