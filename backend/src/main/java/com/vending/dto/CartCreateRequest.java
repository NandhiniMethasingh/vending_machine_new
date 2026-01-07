package com.vending.dto;

public class CartCreateRequest {
    private Integer machineId;
    private String sessionId;
    private Integer userId;

    public CartCreateRequest() {}

    public CartCreateRequest(Integer machineId, String sessionId, Integer userId) {
        this.machineId = machineId;
        this.sessionId = sessionId;
        this.userId = userId;
    }

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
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
}
