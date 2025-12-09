package com.vending.intermediate.dtos;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class CheckoutRequestDTO {
    
    @NotNull(message = "Machine ID is required")
    private UUID machineId;
    
    private String paymentMethod;

    // Default constructor
    public CheckoutRequestDTO() {
    }

    // Getters and Setters
    public UUID getMachineId() {
        return machineId;
    }

    public void setMachineId(UUID machineId) {
        this.machineId = machineId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
