package com.vending.dto;

import java.math.BigDecimal;

public class CartTotalsResponseDto {

	private BigDecimal subTotal;
	private BigDecimal gstAmount;
	private BigDecimal totalAmount;
	private BigDecimal gstRate;
	private Integer gstType;

	public CartTotalsResponseDto(BigDecimal subTotal, BigDecimal gstAmount, BigDecimal totalAmount, BigDecimal gstRate,
			Integer gstType) {
		this.subTotal = subTotal;
		this.gstAmount = gstAmount;
		this.totalAmount = totalAmount;
		this.gstRate = gstRate;
		this.gstType = gstType;
	}

	public BigDecimal getSubTotal() {
		return subTotal;
	}

	public BigDecimal getGstAmount() {
		return gstAmount;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public BigDecimal getGstRate() {
		return gstRate;
	}

	public Integer getGstType() {
		return gstType;
	}
}
