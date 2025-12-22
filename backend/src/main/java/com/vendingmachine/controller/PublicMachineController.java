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
    
    @GetMapping("/public/{secretCode}")
    public ResponseEntity<PublicMachineResponse> getPublicMachine(@PathVariable String secretCode) {
        return vendingMachineRepository.findBySecretCode(secretCode)
                .map(machine -> {
                    List<MachineSlot> availableSlots = machineSlotRepository.findAvailableSlotsByMachineSecretCode(secretCode);
                    
                    PublicMachineResponse.MachineInfo machineInfo = new PublicMachineResponse.MachineInfo(
                            machine.getSecretCode(),
                            machine.getLocation(),
                            machine.getStatus()
                    );
                    
                    List<PublicMachineResponse.ProductInfo> products = availableSlots.stream()
                            .map(slot -> {
                                Product product = slot.getProduct();
                                return new PublicMachineResponse.ProductInfo(
                                    slot.getId() != null ? slot.getId().intValue() : null,
                                    product != null ? product.getId() : null,
                                    product != null ? product.getName() : "Unknown Product",
                                    slot.getPrice(),
                                    slot.getQuantity(),
                                    product != null ? product.getImageUrl() : null,
                                    product != null ? product.getDescription() : null
                                );
                            })
                            .collect(Collectors.toList());
                    
                    return ResponseEntity.ok(new PublicMachineResponse(machineInfo, products));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/public/{secretCode}/with-session/{sessionId}")
    public ResponseEntity<PublicMachineResponse> getPublicMachineWithSession(
            @PathVariable String secretCode, 
            @PathVariable String sessionId) {
        
        // Validate session (no expiry check)
        TempUser tempUser = tempUserRepository.findBySessionId(sessionId).orElse(null);
        
        if (tempUser == null) {
            return ResponseEntity.badRequest().build();
        }
        
        // No machine binding check - user can access any machine
        
        return vendingMachineRepository.findBySecretCode(secretCode)
                .map(machine -> {
                    List<MachineSlot> availableSlots = machineSlotRepository.findAvailableSlotsByMachineSecretCode(secretCode);
                    
                    PublicMachineResponse.MachineInfo machineInfo = new PublicMachineResponse.MachineInfo(
                            machine.getSecretCode(),
                            machine.getLocation(),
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
                                Product product = slot.getProduct();
                                return new PublicMachineResponse.ProductInfo(
                                    slot.getId() != null ? slot.getId().intValue() : null,
                                    product != null ? product.getId() : null,
                                    product != null ? product.getName() : "Unknown Product",
                                    slot.getPrice(),
                                    slot.getQuantity(),
                                    product != null ? product.getImageUrl() : null,
                                    product != null ? product.getDescription() : null
                                );
                            })
                            .collect(Collectors.toList());
                    
                    return ResponseEntity.ok(new PublicMachineResponse(machineInfo, userInfo, products));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
