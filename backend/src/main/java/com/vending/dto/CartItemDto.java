package com.vending.dto;

import java.math.BigDecimal;

public class CartItemDto {
    private Integer cartItemId;
    private Integer itemId;
    private Integer quantity;
    private String itemName;
    private String itemDescription;
    private String itemImageUrl;
    private Integer itemCategory;
    private BigDecimal unitPrice;
    private BigDecimal totalAmount;
    private BigDecimal taxRate;

    public CartItemDto() {}

    public CartItemDto(Integer cartItemId, Integer itemId, Integer quantity, String itemName, String itemDescription, 
                     String itemImageUrl, Integer itemCategory, BigDecimal unitPrice, BigDecimal totalAmount, BigDecimal taxRate) {
        this.cartItemId = cartItemId;
        this.itemId = itemId;
        this.quantity = quantity;
        this.itemName = itemName;
        this.itemDescription = itemDescription;
        this.itemImageUrl = itemImageUrl;
        this.itemCategory = itemCategory;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
        this.taxRate = taxRate;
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

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getItemImageUrl() {
        return itemImageUrl;
    }

    public void setItemImageUrl(String itemImageUrl) {
        this.itemImageUrl = itemImageUrl;
    }

    public Integer getItemCategory() {
        return itemCategory;
    }

    public void setItemCategory(Integer itemCategory) {
        this.itemCategory = itemCategory;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(Integer cartItemId) {
        this.cartItemId = cartItemId;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }
}
