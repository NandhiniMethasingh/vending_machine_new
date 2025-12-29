package com.vendingmachine.controller;

import com.vendingmachine.dto.PublicMachineResponse;
import com.vendingmachine.dto.TempUserResponse;
import com.vendingmachine.entity.MachineSlot;
import com.vendingmachine.entity.Product;
import com.vendingmachine.entity.TempUser;
import com.vendingmachine.entity.VendingMachine;
import com.vendingmachine.repository.MachineSlotRepository;
import com.vendingmachine.repository.TempUserRepository;
import com.vendingmachine.repository.VendingMachineRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/machines")
public class PublicMachineController {
    
    private final VendingMachineRepository vendingMachineRepository;
    private final MachineSlotRepository machineSlotRepository;
    private final TempUserRepository tempUserRepository;
    
    public PublicMachineController(VendingMachineRepository vendingMachineRepository, 
                                 MachineSlotRepository machineSlotRepository,
                                 TempUserRepository tempUserRepository) {
        this.vendingMachineRepository = vendingMachineRepository;
        this.machineSlotRepository = machineSlotRepository;
        this.tempUserRepository = tempUserRepository;
    }
    
    @GetMapping("/public/{serialNumber}")
    public ResponseEntity<PublicMachineResponse> getPublicMachine(@PathVariable String serialNumber) {
        return vendingMachineRepository.findBySerialNumber(serialNumber)
                .map(machine -> {
                    List<MachineSlot> availableSlots = machineSlotRepository.findByVendingMachineId(machine.getId());
                    
                    PublicMachineResponse.MachineInfo machineInfo = new PublicMachineResponse.MachineInfo(
                            machine.getSerialNumber(),
                            "Machine Location", // Placeholder since location field was removed
                            machine.getStatus()
                    );
                    
                    List<PublicMachineResponse.ProductInfo> products = availableSlots.stream()
                            .map(slot -> {
                                return new PublicMachineResponse.ProductInfo(
                                    slot.getId(),
                                    null, // No product relationship
                                    "Slot " + slot.getSlotNumber(),
                                    null, // Price moved to separate table
                                    null, // Quantity moved to inventory table
                                    null, // No product image
                                    "Slot capacity: " + slot.getMaxCapacity()
                                );
                            })
                            .collect(Collectors.toList());
                    
                    return ResponseEntity.ok(new PublicMachineResponse(machineInfo, products));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/public/{serialNumber}/with-session/{sessionId}")
    public ResponseEntity<PublicMachineResponse> getPublicMachineWithSession(
            @PathVariable String serialNumber, 
            @PathVariable String sessionId) {
        
        // Validate session (no expiry check)
        TempUser tempUser = tempUserRepository.findBySessionId(sessionId).orElse(null);
        
        if (tempUser == null) {
            return ResponseEntity.badRequest().build();
        }
        
        // No machine binding check - user can access any machine
        
        return vendingMachineRepository.findBySerialNumber(serialNumber)
                .map(machine -> {
                    List<MachineSlot> availableSlots = machineSlotRepository.findByVendingMachineId(machine.getId());
                    
                    PublicMachineResponse.MachineInfo machineInfo = new PublicMachineResponse.MachineInfo(
                            machine.getSerialNumber(),
                            "Machine Location", // Placeholder since location field was removed
                            machine.getStatus()
                    );
                    
                    PublicMachineResponse.UserInfo userInfo = new PublicMachineResponse.UserInfo(
                            tempUser.getSessionId(),
                            tempUser.getName(),
                            tempUser.getEmail(),
                            tempUser.getMobile()
                    );
                    
                    List<PublicMachineResponse.ProductInfo> products = availableSlots.stream()
                            .map(slot -> {
                                return new PublicMachineResponse.ProductInfo(
                                    slot.getId(),
                                    null, // No product relationship
                                    "Slot " + slot.getSlotNumber(),
                                    null, // Price moved to separate table
                                    null, // Quantity moved to inventory table
                                    null, // No product image
                                    "Slot capacity: " + slot.getMaxCapacity()
                                );
                            })
                            .collect(Collectors.toList());
                    
                    return ResponseEntity.ok(new PublicMachineResponse(machineInfo, userInfo, products));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
