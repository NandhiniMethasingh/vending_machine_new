package com.vendingmachine.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class RefundRequest {
    
    @NotNull(message = "Payment ID is required")
    private String paymentId;
    
    @NotNull(message = "Refund amount is required")
    @DecimalMin(value = "0.01", message = "Refund amount must be greater than 0")
    private BigDecimal refundAmount;
    
    @Size(max = 500, message = "Reason must not exceed 500 characters")
    private String reason;
    
    private Boolean partialRefund;
    private String refundReference;
    
    // Default constructor
    public RefundRequest() {}
    
    // Getters and Setters
    public String getPaymentId() {
        return paymentId;
    }
    
    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    
    public BigDecimal getRefundAmount() {
        return refundAmount;
    }
    
    public void setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
    }
    
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
    
    public Boolean getPartialRefund() {
        return partialRefund;
    }
    
    public void setPartialRefund(Boolean partialRefund) {
        this.partialRefund = partialRefund;
    }
    
    public String getRefundReference() {
        return refundReference;
    }
    
    public void setRefundReference(String refundReference) {
        this.refundReference = refundReference;
    }
}
