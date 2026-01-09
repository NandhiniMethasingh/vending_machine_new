package com.vending.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class VendingDashboardResponse {
    
    @NotEmpty(message = "Items list cannot be empty")
    private List<VendingDashboardItemDto> items;
    
    private Integer machineId;
    
    private String message;

    public List<VendingDashboardItemDto> getItems() {
        return items;
    }

    public void setItems(List<VendingDashboardItemDto> items) {
        this.items = items;
    }

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
