package com.vending.admin.dto.machinedto;



public interface DashboardSummaryProjection {

    Integer getTotalMachines();
    Integer getOnlineMachines();
    Integer getOfflineMachines();
    Integer getLowStockItems();
    Integer getNewMachines();
    Integer getMaintenanceRequired();
    Integer getItemsRestocked();
    Double getUptime();
}
