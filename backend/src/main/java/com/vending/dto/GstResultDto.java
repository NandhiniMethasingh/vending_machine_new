package com.vending.dto;

import java.math.BigDecimal;

public class GstResultDto {

    private BigDecimal baseAmount;
    private BigDecimal gstAmount;
    private BigDecimal totalAmount;
    private BigDecimal gstPercent;
    private Integer gstType;

    public GstResultDto(
            BigDecimal baseAmount,
            BigDecimal gstAmount,
            BigDecimal totalAmount,
            BigDecimal gstPercent,
            Integer gstType
    ) {
        this.baseAmount = baseAmount;
        this.gstAmount = gstAmount;
        this.totalAmount = totalAmount;
        this.gstPercent = gstPercent;
        this.gstType = gstType;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public BigDecimal getGstAmount() {
        return gstAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getGstPercent() {
        return gstPercent;
    }

    public Integer getGstType() {
        return gstType;
    }
}
