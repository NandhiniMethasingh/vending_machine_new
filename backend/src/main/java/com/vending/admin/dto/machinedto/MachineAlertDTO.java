package com.vending.admin.dto.machinedto;

import java.io.Serializable;

public class MachineAlertDTO implements Serializable {

    private Integer slotNumber;
    private Integer itemId;
    private Integer quantity;
    private Integer capacity;
    private String alert;

    public MachineAlertDTO() {
    }

    public MachineAlertDTO(Integer slotNumber,
                           Integer itemId,
                           Integer quantity,
                           Integer capacity,
                           String alert) {
        this.slotNumber = slotNumber;
        this.itemId = itemId;
        this.quantity = quantity;
        this.capacity = capacity;
        this.alert = alert;
    }

    public Integer getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(Integer slotNumber) {
        this.slotNumber = slotNumber;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getAlert() {
        return alert;
    }

    public void setAlert(String alert) {
        this.alert = alert;
    }
}