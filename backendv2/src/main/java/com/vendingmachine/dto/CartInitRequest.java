package com.vendingmachine.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CartInitRequest {
    @NotBlank(message = "Session ID is required")
    private String sessionId;
    
    @NotNull(message = "Machine ID is required")
    private Integer machineId;

    public CartInitRequest() {
    }

    public CartInitRequest(String sessionId, Integer machineId) {
        this.sessionId = sessionId;
        this.machineId = machineId;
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
}
