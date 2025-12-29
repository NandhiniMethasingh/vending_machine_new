package com.vendingmachine.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartResponse {
    
    private Integer cartId;
    private Integer totalPieces;
    private BigDecimal totalAmount;
    private String status;
    private List<CartItemResponse> items;
    
    // Constructors
    public CartResponse() {}
    
    public CartResponse(Integer cartId, Integer totalPieces, BigDecimal totalAmount, 
                       String status, List<CartItemResponse> items) {
        this.cartId = cartId;
        this.totalPieces = totalPieces;
        this.totalAmount = totalAmount;
        this.status = status;
        this.items = items;
    }
    
    // Getters and Setters
    public Integer getCartId() {
        return cartId;
    }
    
    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }
    
    public Integer getTotalPieces() {
        return totalPieces;
    }
    
    public void setTotalPieces(Integer totalPieces) {
        this.totalPieces = totalPieces;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public List<CartItemResponse> getItems() {
        return items;
    }
    
    public void setItems(List<CartItemResponse> items) {
        this.items = items;
    }
}
