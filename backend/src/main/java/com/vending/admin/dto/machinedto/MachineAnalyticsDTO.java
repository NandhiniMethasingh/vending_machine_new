package com.vending.admin.dto.machinedto;

import java.math.BigDecimal;
import java.io.Serializable;

public class MachineAnalyticsDTO implements Serializable {

    private Long machineId;
    private BigDecimal todaySales;
    private Long todayTransactions;
    private BigDecimal weeklySales;
    private Double averageOrderValue;

    public MachineAnalyticsDTO(Long machineId,
                               BigDecimal todaySales,
                               Long todayTransactions,
                               BigDecimal weeklySales,
                               Double averageOrderValue) {
        this.machineId = machineId;
        this.todaySales = todaySales;
        this.todayTransactions = todayTransactions;
        this.weeklySales = weeklySales;
        this.averageOrderValue = averageOrderValue;
    }

    public Long getMachineId() {
        return machineId;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public BigDecimal getTodaySales() {
        return todaySales;
    }

    public void setTodaySales(BigDecimal todaySales) {
        this.todaySales = todaySales;
    }

    public Long getTodayTransactions() {
        return todayTransactions;
    }

    public void setTodayTransactions(Long todayTransactions) {
        this.todayTransactions = todayTransactions;
    }

    public BigDecimal getWeeklySales() {
        return weeklySales;
    }

    public void setWeeklySales(BigDecimal weeklySales) {
        this.weeklySales = weeklySales;
    }

    public Double getAverageOrderValue() {
        return averageOrderValue;
    }

    public void setAverageOrderValue(Double averageOrderValue) {
        this.averageOrderValue = averageOrderValue;
    }
}