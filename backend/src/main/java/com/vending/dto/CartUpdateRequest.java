package com.vending.dto;

import java.util.List;

public class CartUpdateRequest {
    private String sessionId;
    private Integer userId;
    private List<ItemQuantityRequest> items;

    public CartUpdateRequest() {}

    public CartUpdateRequest(String sessionId, Integer userId, List<ItemQuantityRequest> items) {
        this.sessionId = sessionId;
        this.userId = userId;
        this.items = items;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public List<ItemQuantityRequest> getItems() {
        return items;
    }

    public void setItems(List<ItemQuantityRequest> items) {
        this.items = items;
    }

    public static class ItemQuantityRequest {
        private Integer itemId;
        private Integer quantity;

        public ItemQuantityRequest() {}

        public ItemQuantityRequest(Integer itemId, Integer quantity) {
            this.itemId = itemId;
            this.quantity = quantity;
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
}
