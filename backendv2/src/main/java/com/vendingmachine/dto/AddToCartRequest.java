package com.vendingmachine.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public class AddToCartRequest {
    @NotNull(message = "Cart ID is required")
    private Integer cartId;
    
    @NotNull(message = "Item ID is required")
    private Integer itemId;
    
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    public AddToCartRequest() {
    }

    public AddToCartRequest(Integer cartId, Integer itemId, Integer quantity) {
        this.cartId = cartId;
        this.itemId = itemId;
        this.quantity = quantity;
    }

    public Integer getCartId() {
        return cartId;
    }

    public void setCartId(Integer cartId) {
        this.cartId = cartId;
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
}
