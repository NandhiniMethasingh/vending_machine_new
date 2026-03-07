package com.vending.admin.dto.machinedto;

import java.io.Serializable;

public class MachineStockDTO implements Serializable {

    private Integer slotId;
    private Integer slotNumber;
    private Integer itemName;
    private Integer quantity;
    private Integer capacity;
    private String stockStatus;

    public MachineStockDTO() {
    }

    public MachineStockDTO(Integer slotId,
                           Integer slotNumber,
                           Integer itemName,
                           Integer quantity,
                           Integer capacity,
                           String stockStatus) {

        this.slotId = slotId;
        this.slotNumber = slotNumber;
        this.itemName = itemName;
        this.quantity = quantity;
        this.capacity = capacity;
        this.stockStatus = stockStatus;
    }

    public Integer getSlotId() {
        return slotId;
    }

    public void setSlotId(Integer slotId) {
        this.slotId = slotId;
    }

    public Integer getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(Integer slotNumber) {
        this.slotNumber = slotNumber;
    }

    public Integer getItemName() {
        return itemName;
    }

    public void setItemName(Integer itemName) {
        this.itemName = itemName;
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

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }
}