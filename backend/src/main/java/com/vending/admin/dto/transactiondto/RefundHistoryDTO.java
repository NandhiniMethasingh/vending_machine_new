package com.vending.admin.dto.transactiondto;



import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RefundHistoryDTO {

    private Integer transactionId;
    private String machine;
    private String paymentMode;
    private BigDecimal amount;
    private BigDecimal refundAmount;
    private String refundReference;
    private String status;
    private LocalDateTime refundTime;

    public RefundHistoryDTO(Integer transactionId,
                            String machine,
                            String paymentMode,
                            BigDecimal amount,
                            BigDecimal refundAmount,
                            String refundReference,
                            String status,
                            LocalDateTime refundTime) {

        this.transactionId = transactionId;
        this.machine = machine;
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.refundAmount = refundAmount;
        this.refundReference = refundReference;
        this.status = status;
        this.refundTime = refundTime;
    }

    public Integer getTransactionId() { return transactionId; }
    public String getMachine() { return machine; }
    public String getPaymentMode() { return paymentMode; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getRefundAmount() { return refundAmount; }
    public String getRefundReference() { return refundReference; }
    public String getStatus() { return status; }
    public LocalDateTime getRefundTime() { return refundTime; }
}