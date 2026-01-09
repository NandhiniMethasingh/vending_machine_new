package com.vending.dto;

import java.util.List;

public class CartDeleteRequest {
    private String sessionId;
    private Integer userId;
    private List<Integer> itemIds;

    public CartDeleteRequest() {}

    public CartDeleteRequest(String sessionId, Integer userId, List<Integer> itemIds) {
        this.sessionId = sessionId;
        this.userId = userId;
        this.itemIds = itemIds;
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

    public List<Integer> getItemIds() {
        return itemIds;
    }

    public void setItemIds(List<Integer> itemIds) {
        this.itemIds = itemIds;
    }
}
