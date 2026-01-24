package com.vending.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendRequestDto {

    @JsonProperty("slot_id")
    private int slotId;

    @JsonProperty("quantity")
    private int quantity;

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
