package com.vendingmachine.dto;

public class CartInitResponse {
    private Integer cartId;
    private String sessionId;
    private Integer machineId;
    private String status;

    public CartInitResponse() {
    }

    public CartInitResponse(Integer cartId, String sessionId, Integer machineId, String status) {
        this.cartId = cartId;
        this.sessionId = sessionId;
        this.machineId = machineId;
        this.status = status;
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

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
