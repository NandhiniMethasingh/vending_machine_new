package com.vending.controllers;

import com.vending.dto.MachineInventoryDTO;
import com.vending.services.VendingMachineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/machines")
public class VendingMachineController {

    private final VendingMachineService vendingMachineService;

    public VendingMachineController(VendingMachineService vendingMachineService) {
        this.vendingMachineService = vendingMachineService;
    }

    @GetMapping("/{machineSecret}/inventory")
    public ResponseEntity<List<MachineInventoryDTO>> getMachineInventory(@PathVariable String machineSecret) {
        List<MachineInventoryDTO> inventory = vendingMachineService.getMachineInventory(machineSecret);
        return ResponseEntity.ok(inventory);
    }

    @GetMapping("/{machineSecret}")
    public ResponseEntity<?> getMachineDetails(@PathVariable String machineSecret) {
        try {
            var machine = vendingMachineService.getMachineBySecret(machineSecret);
            return ResponseEntity.ok(machine);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
