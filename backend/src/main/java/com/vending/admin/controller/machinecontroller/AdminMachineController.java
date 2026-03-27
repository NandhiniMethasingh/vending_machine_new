package com.vending.admin.controller.machinecontroller;

import com.vending.admin.dto.machinedto.CreateMachineDTO;
import com.vending.admin.dto.machinedto.MachineDashboardSummaryDTO;
import com.vending.admin.dto.machinedto.MachineDetailsDTO;
import com.vending.admin.dto.machinedto.MachineOverviewDTO;
import com.vending.admin.dto.machinedto.MachineStatusDistributionDTO;
import com.vending.admin.dto.machinedto.SalesRevenueByModeDTO;
import com.vending.admin.dto.machinedto.SalesRevenueDTO;
import com.vending.admin.dto.machinedto.TopSellingResponseDTO;
import com.vending.admin.service.machineservice.AdminMachineService;
import com.vending.admin.service.machineservice.DashboardService;
import com.vending.admin.service.machineservice.DashboardSummaryService;
import com.vending.admin.service.machineservice.SalesRevenueByModeService;
import com.vending.admin.service.machineservice.TopSellingService;
import com.vending.entity.VendingMachine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/dashboard")
public class AdminMachineController {

    @Autowired
    private AdminMachineService service;

    @Autowired
private DashboardService dashboardService;

@Autowired
private DashboardSummaryService dashboardSummaryService;

    @GetMapping("/machines")
    public List<MachineOverviewDTO> getMachineOverview(){
        return service.getMachineOverview();
    }

    @PostMapping("/machines")
    public ResponseEntity<VendingMachine> createMachine(@RequestBody CreateMachineDTO dto) {

        VendingMachine machine = service.createMachine(dto);

        return ResponseEntity.ok(machine);
    }

    @GetMapping("/machines-dashboard")
public Object getMachinesDashboard() {
    return dashboardService.getMachinesDashboard();
}


    @GetMapping("/machines/{machineId}")
    public MachineDetailsDTO getMachineDetails(@PathVariable Integer machineId) {
        return service.getMachineDetails(machineId);
    }

    @GetMapping("/machine-status-distribution")
public MachineStatusDistributionDTO getMachineStatusDistribution() {
    return service.getMachineStatusDistribution();
}
@GetMapping("/sales-revenue")
public SalesRevenueDTO getSalesRevenue(){
    return dashboardService.getSalesRevenue();
}

@GetMapping("/summary")
public MachineDashboardSummaryDTO getDashboardSummary() {
    return dashboardSummaryService.getDashboardSummary();
}

@Autowired
private SalesRevenueByModeService salesRevenueByModeService;

@GetMapping("/sales-revenue-by-mode")
public SalesRevenueByModeDTO getSalesRevenueByMode() {
    return salesRevenueByModeService.getSalesRevenueByMode();
}

@Autowired
private TopSellingService topSellingService;

@GetMapping("/top-selling-products")
public TopSellingResponseDTO getTopSellingProducts() {
    return topSellingService.getTopSellingProducts();
}
}
