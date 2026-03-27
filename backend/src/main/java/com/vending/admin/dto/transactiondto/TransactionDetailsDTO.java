package com.vending.admin.dto.transactiondto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionDetailsDTO {

    private Integer transactionId;
    private String machine;
    private Integer orderId;
    private String paymentMode;
    private String paymentStatus;
    private BigDecimal amount;
    private String transactionReference;
    private String gatewayPaymentId;
    private String gatewayResponse;
    private String failureReason;
    private BigDecimal refundAmount;
    private String refundReference;
    private LocalDateTime initiatedAt;
    private LocalDateTime completedAt;

    public TransactionDetailsDTO(
            Integer transactionId,
            String machine,
            Integer orderId,
            String paymentMode,
            String paymentStatus,
            BigDecimal amount,
            String transactionReference,
            String gatewayPaymentId,
            String gatewayResponse,
            String failureReason,
            BigDecimal refundAmount,
            String refundReference,
            LocalDateTime initiatedAt,
            LocalDateTime completedAt) {

        this.transactionId = transactionId;
        this.machine = machine;
        this.orderId = orderId;
        this.paymentMode = paymentMode;
        this.paymentStatus = paymentStatus;
        this.amount = amount;
        this.transactionReference = transactionReference;
        this.gatewayPaymentId = gatewayPaymentId;
        this.gatewayResponse = gatewayResponse;
        this.failureReason = failureReason;
        this.refundAmount = refundAmount;
        this.refundReference = refundReference;
        this.initiatedAt = initiatedAt;
        this.completedAt = completedAt;
    }

    public Integer getTransactionId() { return transactionId; }
    public String getMachine() { return machine; }
    public Integer getOrderId() { return orderId; }
    public String getPaymentMode() { return paymentMode; }
    public String getPaymentStatus() { return paymentStatus; }
    public BigDecimal getAmount() { return amount; }
    public String getTransactionReference() { return transactionReference; }
    public String getGatewayPaymentId() { return gatewayPaymentId; }
    public String getGatewayResponse() { return gatewayResponse; }
    public String getFailureReason() { return failureReason; }
    public BigDecimal getRefundAmount() { return refundAmount; }
    public String getRefundReference() { return refundReference; }
    public LocalDateTime getInitiatedAt() { return initiatedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
}
