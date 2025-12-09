package com.vending.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import java.util.UUID;

public class DispenseStatusUpdateDTO {
    
    @NotNull(message = "Dispense ID is required")
    private UUID dispenseId;
    
    @NotNull(message = "Status is required")
    @Min(value = 1, message = "Status must be 1 (SUCCESS), 2 (FAILED), or 3 (PENDING)")
    @Max(value = 3, message = "Status must be 1 (SUCCESS), 2 (FAILED), or 3 (PENDING)")
    private Integer status;
    
    private String errorMessage;

    // Default constructor
    public DispenseStatusUpdateDTO() {
    }

    // Getters and Setters
    public UUID getDispenseId() {
        return dispenseId;
    }

    public void setDispenseId(UUID dispenseId) {
        this.dispenseId = dispenseId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
