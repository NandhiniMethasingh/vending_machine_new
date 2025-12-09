package com.vending.dto;

import java.util.UUID;

public class DispenseInstructionDTO {
    
    private UUID dispenseId;
    private UUID slotId;
    private Integer slotNumber;
    private Integer quantity;
    private String productName;

    // Default constructor
    public DispenseInstructionDTO() {
    }

    // Getters and Setters
    public UUID getDispenseId() {
        return dispenseId;
    }

    public void setDispenseId(UUID dispenseId) {
        this.dispenseId = dispenseId;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void setSlotId(UUID slotId) {
        this.slotId = slotId;
    }

    public Integer getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(Integer slotNumber) {
        this.slotNumber = slotNumber;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}
