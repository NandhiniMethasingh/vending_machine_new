package com.vending.admin.controller.machinecontroller;

import com.vending.admin.dto.machinedto.*;
import com.vending.admin.service.machineservice.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;





@RestController
@RequestMapping("/api/v1/admin/machines")
public class MachineController {

    @Autowired
    private MachineService machineService;

    @Autowired
    private MachineListService machineListService;

    @GetMapping("/{machineId}/stock")
    public List<MachineStockDTO> getMachineStock(@PathVariable Long machineId) {
        return machineService.getMachineStock(machineId);
    }

    @GetMapping("/{machineId}/alerts")
    public List<MachineAlertDTO> getMachineAlerts(@PathVariable Long machineId) {
        return machineService.getMachineAlerts(machineId);
    }

    @GetMapping("/{machineId}/summary")
    public MachineSummaryDTO getMachineSummary(@PathVariable Long machineId) {
        return machineService.getMachineSummary(machineId);
    }

    @GetMapping("/{machineId}/transactions")
    public List<MachineTransactionDTO> getMachineTransactions(@PathVariable Long machineId) {
        return machineService.getMachineTransactions(machineId);
    }

    @GetMapping("/{machineId}/analytics")
    public MachineAnalyticsDTO getMachineAnalytics(@PathVariable Long machineId) {
        return machineService.getMachineAnalytics(machineId);
    }

    @GetMapping("/{machineId}/activity")
public List<MachineActivityDTO> getMachineActivity(@PathVariable Long machineId) {
    return machineService.getMachineActivity(machineId);
}

@GetMapping
public List<MachineListDTO> getMachines() {
    return machineListService.getMachineList();
}


}