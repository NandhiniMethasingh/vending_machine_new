package com.vending.admin.dto.machinedto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MachineTransactionDTO implements Serializable {

    private Integer paymentId;
    private Integer orderId;
    private BigDecimal amount;
    private Integer paymentMode;
    private Integer status;
    private LocalDateTime transactionTime;

    public MachineTransactionDTO() {}

    public MachineTransactionDTO(Integer paymentId,
                                 Integer orderId,
                                 BigDecimal amount,
                                 Integer paymentMode,
                                 Integer status,
                                 LocalDateTime transactionTime) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.status = status;
        this.transactionTime = transactionTime;
    }

    public Integer getPaymentId() { return paymentId; }
    public void setPaymentId(Integer paymentId) { this.paymentId = paymentId; }

    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Integer getPaymentMode() { return paymentMode; }
    public void setPaymentMode(Integer paymentMode) { this.paymentMode = paymentMode; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public LocalDateTime getTransactionTime() { return transactionTime; }
    public void setTransactionTime(LocalDateTime transactionTime) { this.transactionTime = transactionTime; }
}