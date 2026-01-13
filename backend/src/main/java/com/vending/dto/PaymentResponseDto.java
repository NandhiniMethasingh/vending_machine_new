package com.vending.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponseDto {
    
    @NotNull(message = "Payment ID is required")
    private Integer paymentId;
    
    private String sessionId;
    
    private Integer vmMchId;
    
    private Integer orderId;
    
    @NotNull(message = "Total amount is required")
    private BigDecimal totalAmount;
    
    @NotNull(message = "Status is required")
    private Integer status;
    
    private Integer paymentMode;
    
    private String transactionReference;
    
    private String attemptKey;
    
    private String gatewayPaymentId;
    
    private String gatewayResponse;
    
    private String failureReason;
    
    private BigDecimal refundAmount;
    
    private String refundReference;
    
    private Integer retryCount;
    
    private LocalDateTime nextRetryAt;
    
    private LocalDateTime initiatedAt;
    
    private LocalDateTime completedAt;
    
    private LocalDateTime lastVerifiedAt;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedOn;
    
    private String message;

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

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

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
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

    public Integer getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(Integer paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getAttemptKey() {
        return attemptKey;
    }

    public void setAttemptKey(String attemptKey) {
        this.attemptKey = attemptKey;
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

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(BigDecimal refundAmount) {
        this.refundAmount = refundAmount;
    }

    public String getRefundReference() {
        return refundReference;
    }

    public void setRefundReference(String refundReference) {
        this.refundReference = refundReference;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public LocalDateTime getNextRetryAt() {
        return nextRetryAt;
    }

    public void setNextRetryAt(LocalDateTime nextRetryAt) {
        this.nextRetryAt = nextRetryAt;
    }

    public LocalDateTime getInitiatedAt() {
        return initiatedAt;
    }

    public void setInitiatedAt(LocalDateTime initiatedAt) {
        this.initiatedAt = initiatedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public LocalDateTime getLastVerifiedAt() {
        return lastVerifiedAt;
    }

    public void setLastVerifiedAt(LocalDateTime lastVerifiedAt) {
        this.lastVerifiedAt = lastVerifiedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    // Default constructor
    public PaymentResponseDto() {}
    
    // Full constructor
    public PaymentResponseDto(Integer paymentId, String sessionId, Integer vmMchId, Integer orderId,
                           BigDecimal totalAmount, Integer status, Integer paymentMode,
                           String transactionReference, String attemptKey, String gatewayPaymentId,
                           String gatewayResponse, String failureReason, BigDecimal refundAmount,
                           String refundReference, Integer retryCount, LocalDateTime nextRetryAt,
                           LocalDateTime initiatedAt, LocalDateTime completedAt, LocalDateTime lastVerifiedAt,
                           LocalDateTime createdAt, LocalDateTime updatedOn, String message) {
        this.paymentId = paymentId;
        this.sessionId = sessionId;
        this.vmMchId = vmMchId;
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMode = paymentMode;
        this.transactionReference = transactionReference;
        this.attemptKey = attemptKey;
        this.gatewayPaymentId = gatewayPaymentId;
        this.gatewayResponse = gatewayResponse;
        this.failureReason = failureReason;
        this.refundAmount = refundAmount;
        this.refundReference = refundReference;
        this.retryCount = retryCount;
        this.nextRetryAt = nextRetryAt;
        this.initiatedAt = initiatedAt;
        this.completedAt = completedAt;
        this.lastVerifiedAt = lastVerifiedAt;
        this.createdAt = createdAt;
        this.updatedOn = updatedOn;
        this.message = message;
    }
}
