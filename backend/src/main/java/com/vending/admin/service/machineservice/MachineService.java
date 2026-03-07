package com.vending.admin.service.machineservice;

import com.vending.admin.dto.machinedto.MachineStockDTO;
import java.util.List;

import com.vending.admin.dto.machinedto.MachineActivityDTO;
import com.vending.admin.dto.machinedto.MachineAlertDTO;
import com.vending.admin.dto.machinedto.MachineAnalyticsDTO;
import com.vending.admin.dto.machinedto.MachineSummaryDTO;
import com.vending.admin.dto.machinedto.MachineTransactionDTO;

public interface MachineService {

    List<MachineStockDTO> getMachineStock(Long machineId);

    List<MachineAlertDTO> getMachineAlerts(Long machineId);

    MachineSummaryDTO getMachineSummary(Long machineId);

    List<MachineTransactionDTO> getMachineTransactions(Long machineId);

    MachineAnalyticsDTO getMachineAnalytics(Long machineId);

    List<MachineActivityDTO> getMachineActivity(Long machineId);

}