package com.vending.admin.dto.transactiondto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionIssueDTO {

    private Integer transactionId;
    private String machine;
    private String paymentMode;
    private BigDecimal amount;
    private String status;
    private String failureReason;
    private LocalDateTime createdAt;

    public TransactionIssueDTO(Integer transactionId,
                               String machine,
                               String paymentMode,
                               BigDecimal amount,
                               String status,
                               String failureReason,
                               LocalDateTime createdAt) {

        this.transactionId = transactionId;
        this.machine = machine;
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.status = status;
        this.failureReason = failureReason;
        this.createdAt = createdAt;
    }

    public Integer getTransactionId() { return transactionId; }
    public String getMachine() { return machine; }
    public String getPaymentMode() { return paymentMode; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getFailureReason() { return failureReason; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
