package com.vending.admin.dto.transactiondto;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionListDTO {

    private String txnId;
    private String machine;
    private String location;
    private String method;
    private BigDecimal amount;
    private String status;
    private LocalDateTime time;
    private Integer transactionId;

    public TransactionListDTO(String txnId,
                              String machine,
                              String location,
                              String method,
                              BigDecimal amount,
                              String status,
                              LocalDateTime time,
                              Integer transactionId) {
        this.txnId = txnId;
        this.machine = machine;
        this.location = location;
        this.method = method;
        this.amount = amount;
        this.status = status;
        this.time = time;
        this.transactionId = transactionId;
    }

    public String getTxnId() { return txnId; }
    public String getMachine() { return machine; }
    public String getLocation() { return location; }
    public String getMethod() { return method; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public LocalDateTime getTime() { return time; }
    public Integer getTransactionId() { return transactionId; }
}