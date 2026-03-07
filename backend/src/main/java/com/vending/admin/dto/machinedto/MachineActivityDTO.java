package com.vending.admin.dto.machinedto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MachineActivityDTO {

    private LocalDateTime timestamp;
    private String activityType;
    private String productName;
    private BigDecimal amount;
    private String status;

    public MachineActivityDTO() {}

    public MachineActivityDTO(LocalDateTime timestamp, String activityType,
                              String productName, BigDecimal amount, String status) {
        this.timestamp = timestamp;
        this.activityType = activityType;
        this.productName = productName;
        this.amount = amount;
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}