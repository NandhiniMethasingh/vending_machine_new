package com.vending.admin.dto.machinedto;

public class MachineDashboardSummaryDTO {

    private int totalMachines;
    private int onlineMachines;
    private int offlineMachines;
    private int lowStockItems;
    private int newMachines;
    private int maintenanceRequired;
    private int itemsRestocked;
    private double uptime;

    public MachineDashboardSummaryDTO(int totalMachines,
                               int onlineMachines,
                               int offlineMachines,
                               int lowStockItems,
                               int newMachines,
                               int maintenanceRequired,
                               int itemsRestocked,
                               double uptime) {
        this.totalMachines = totalMachines;
        this.onlineMachines = onlineMachines;
        this.offlineMachines = offlineMachines;
        this.lowStockItems = lowStockItems;
        this.newMachines = newMachines;
        this.maintenanceRequired = maintenanceRequired;
        this.itemsRestocked = itemsRestocked;
        this.uptime = uptime;
    }

    public int getTotalMachines() { return totalMachines; }
    public int getOnlineMachines() { return onlineMachines; }
    public int getOfflineMachines() { return offlineMachines; }
    public int getLowStockItems() { return lowStockItems; }
    public int getNewMachines() { return newMachines; }
    public int getMaintenanceRequired() { return maintenanceRequired; }
    public int getItemsRestocked() { return itemsRestocked; }
    public double getUptime() { return uptime; }
    
}
