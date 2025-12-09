package com.vending.controllers;

import com.vending.dto.DispenseInstructionDTO;
import com.vending.dto.DispenseStatusUpdateDTO;
import com.vending.services.DispenseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/dispense")
public class DispenseController {

    private final DispenseService dispenseService;

    public DispenseController(DispenseService dispenseService) {
        this.dispenseService = dispenseService;
    }

    @GetMapping("/machine/{machineId}/pending")
    public ResponseEntity<List<DispenseInstructionDTO>> getPendingDispenseInstructions(@PathVariable UUID machineId) {
        List<DispenseInstructionDTO> instructions = dispenseService.getPendingDispenseInstructions(machineId);
        return ResponseEntity.ok(instructions);
    }

    @PostMapping("/status")
    public ResponseEntity<Void> updateDispenseStatus(@Valid @RequestBody DispenseStatusUpdateDTO update) {
        dispenseService.updateDispenseStatus(update);
        return ResponseEntity.ok().build();
    }
}
