package com.vending.admin.dto.machinedto;

import java.io.Serializable;

public class MachineSummaryDTO implements Serializable {

    private Long machineId;
    private Long totalSlots;
    private Long lowStockSlots;
    private Long outOfStockSlots;
    private Long totalInventory;
    private Long totalCapacity;

    public MachineSummaryDTO() {
    }

    public MachineSummaryDTO(Long machineId,
                             Long totalSlots,
                             Long lowStockSlots,
                             Long outOfStockSlots,
                             Long totalInventory,
                             Long totalCapacity) {

        this.machineId = machineId;
        this.totalSlots = totalSlots;
        this.lowStockSlots = lowStockSlots;
        this.outOfStockSlots = outOfStockSlots;
        this.totalInventory = totalInventory;
        this.totalCapacity = totalCapacity;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public Long getTotalSlots() {
        return totalSlots;
    }

    public void setTotalSlots(Long totalSlots) {
        this.totalSlots = totalSlots;
    }

    public Long getLowStockSlots() {
        return lowStockSlots;
    }

    public void setLowStockSlots(Long lowStockSlots) {
        this.lowStockSlots = lowStockSlots;
    }

    public Long getOutOfStockSlots() {
        return outOfStockSlots;
    }

    public void setOutOfStockSlots(Long outOfStockSlots) {
        this.outOfStockSlots = outOfStockSlots;
    }

    public Long getTotalInventory() {
        return totalInventory;
    }

    public void setTotalInventory(Long totalInventory) {
        this.totalInventory = totalInventory;
    }

    public Long getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(Long totalCapacity) {
        this.totalCapacity = totalCapacity;
    }
}