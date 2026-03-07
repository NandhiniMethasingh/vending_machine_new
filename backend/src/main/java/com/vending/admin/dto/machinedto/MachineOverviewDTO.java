package com.vending.admin.dto.machinedto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MachineOverviewDTO {

    private Long machineId;
    private String serialNumber;
    private String organization;
    private String location;
    private String status;

    private LocalDateTime lastRestocked;
    private LocalDateTime lastMaintained;

    private Integer todayTransactions;
    private BigDecimal todaySales;

    private Integer stockOutSlots;

    public MachineOverviewDTO() {
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getLastRestocked() {
        return lastRestocked;
    }

    public void setLastRestocked(LocalDateTime lastRestocked) {
        this.lastRestocked = lastRestocked;
    }

    public LocalDateTime getLastMaintained() {
        return lastMaintained;
    }

    public void setLastMaintained(LocalDateTime lastMaintained) {
        this.lastMaintained = lastMaintained;
    }

    public Integer getTodayTransactions() {
        return todayTransactions;
    }

    public void setTodayTransactions(Integer todayTransactions) {
        this.todayTransactions = todayTransactions;
    }

    public BigDecimal getTodaySales() {
        return todaySales;
    }

    public void setTodaySales(BigDecimal todaySales) {
        this.todaySales = todaySales;
    }

    public Integer getStockOutSlots() {
        return stockOutSlots;
    }

    public void setStockOutSlots(Integer stockOutSlots) {
        this.stockOutSlots = stockOutSlots;
    }
}