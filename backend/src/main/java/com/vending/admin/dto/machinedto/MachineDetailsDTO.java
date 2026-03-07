package com.vending.admin.dto.machinedto;

import java.time.LocalDateTime;

public class MachineDetailsDTO {

    private Integer machineId;
    private String serialNumber;
    private Integer orgId;
    private Integer status;
    private LocalDateTime lastRestocked;
    private LocalDateTime lastMaintained;
    private LocalDateTime createdAt;

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Integer getOrgId() {
        return orgId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}