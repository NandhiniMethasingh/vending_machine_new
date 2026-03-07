package com.vending.admin.controller.machinecontroller;

import com.vending.admin.dto.machinedto.CreateMachineDTO;
import com.vending.admin.dto.machinedto.MachineDetailsDTO;
import com.vending.admin.dto.machinedto.MachineOverviewDTO;
import com.vending.admin.service.machineservice.AdminMachineService;
import com.vending.entity.VendingMachine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/dashboard")
public class AdminMachineController {

    @Autowired
    private AdminMachineService service;

    @GetMapping("/machines")
    public List<MachineOverviewDTO> getMachineOverview(){
        return service.getMachineOverview();
    }

    @PostMapping("/machines")
    public ResponseEntity<VendingMachine> createMachine(@RequestBody CreateMachineDTO dto) {

        VendingMachine machine = service.createMachine(dto);

        return ResponseEntity.ok(machine);
    }


    @GetMapping("/machines/{machineId}")
    public MachineDetailsDTO getMachineDetails(@PathVariable Integer machineId) {
        return service.getMachineDetails(machineId);
    }
}
