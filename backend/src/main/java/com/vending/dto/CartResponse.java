package com.vending.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartResponse {
    private Integer cartId;
    private String sessionId;
    private Integer vmMchId;
    private List<CartItemDto> items;
    private Integer totalItems;
    private BigDecimal totalAmount;
    private String message;

    public CartResponse() {}

    public CartResponse(Integer cartId, String sessionId, Integer vmMchId, 
                     List<CartItemDto> items, Integer totalItems, BigDecimal totalAmount, String message) {
        this.cartId = cartId;
        this.sessionId = sessionId;
        this.vmMchId = vmMchId;
        this.items = items;
        this.totalItems = totalItems;
        this.totalAmount = totalAmount;
        this.message = message;
    }

    public Integer getCartId() {
        return cartId;
    }

    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getVmMchId() {
        return vmMchId;
    }

    public void setVmMchId(Integer vmMchId) {
        this.vmMchId = vmMchId;
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
