package com.vending.admin.dto.machinedto;



public class MachineStatusDistributionDTO {

    private Double activePercentage;
    private Double maintenancePercentage;
    private Double inactivePercentage;

    public MachineStatusDistributionDTO() {}

    public MachineStatusDistributionDTO(Double activePercentage,
                                        Double maintenancePercentage,
                                        Double inactivePercentage) {
        this.activePercentage = activePercentage;
        this.maintenancePercentage = maintenancePercentage;
        this.inactivePercentage = inactivePercentage;
    }

    public Double getActivePercentage() {
        return activePercentage;
    }

    public void setActivePercentage(Double activePercentage) {
        this.activePercentage = activePercentage;
    }

    public Double getMaintenancePercentage() {
        return maintenancePercentage;
    }

    public void setMaintenancePercentage(Double maintenancePercentage) {
        this.maintenancePercentage = maintenancePercentage;
    }

    public Double getInactivePercentage() {
        return inactivePercentage;
    }

    public void setInactivePercentage(Double inactivePercentage) {
        this.inactivePercentage = inactivePercentage;
    }
}