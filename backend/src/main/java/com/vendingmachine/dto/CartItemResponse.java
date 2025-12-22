package com.vendingmachine.dto;

import java.math.BigDecimal;

public class CartItemResponse {
    
    private Integer cartItemId;
    private Integer itemId;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal taxRate;
    private BigDecimal totalAmount;
    
    // Constructors
    public CartItemResponse() {}
    
    public CartItemResponse(Integer cartItemId, Integer itemId, Integer quantity, 
                          BigDecimal unitPrice, BigDecimal taxRate, BigDecimal totalAmount) {
        this.cartItemId = cartItemId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.taxRate = taxRate;
        this.totalAmount = totalAmount;
    }
    
    // Getters and Setters
    public Integer getCartItemId() {
        return cartItemId;
    }
    
    public void setCartItemId(Integer cartItemId) {
        this.cartItemId = cartItemId;
    }
    
    public Integer getItemId() {
        return itemId;
    }
    
    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
    
    public BigDecimal getTaxRate() {
        return taxRate;
    }
    
    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
