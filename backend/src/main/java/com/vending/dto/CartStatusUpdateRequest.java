package com.vending.dto;

public class CartStatusUpdateRequest {

    private String sessionId;
    private Integer machineId;
    private Integer cartId;
    private Integer status;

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

    public Integer getCartId() {
        return cartId;
    }
    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }

    public Integer getStatus() {
        return status;
    }
    public void setStatus(Integer status) {
        this.status = status;
    }
}
