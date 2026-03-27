package com.vending.admin.dto.transactiondto;



import java.math.BigDecimal;

public class RefundResponseDTO {

    private Integer paymentId;
    private BigDecimal refundAmount;
    private String status;
    private String message;

    public RefundResponseDTO(Integer paymentId, BigDecimal refundAmount, String status, String message) {
        this.paymentId = paymentId;
        this.refundAmount = refundAmount;
        this.status = status;
        this.message = message;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public BigDecimal getRefundAmount() {
        return refundAmount;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
