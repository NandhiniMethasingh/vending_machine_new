package com.vendingmachine.controller;

import com.vendingmachine.dto.PublicMachineResponse;
import com.vendingmachine.dto.SessionCheckResponse;
import com.vendingmachine.dto.TempUserResponse;
import com.vendingmachine.entity.MachineSlot;
import com.vendingmachine.entity.Product;
import com.vendingmachine.entity.TempUser;
import com.vendingmachine.entity.VendingMachine;
import com.vendingmachine.repository.MachineSlotRepository;
import com.vendingmachine.repository.RateCardRepository;
import com.vendingmachine.repository.TempUserRepository;
import com.vendingmachine.repository.VendingMachineRepository;
import com.vendingmachine.repository.VmInventoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/machines")
public class PublicMachineController {
    
    private final VendingMachineRepository vendingMachineRepository;
    private final MachineSlotRepository machineSlotRepository;
    private final TempUserRepository tempUserRepository;
    private final VmInventoryRepository vmInventoryRepository;
    private final RateCardRepository rateCardRepository;
    
    public PublicMachineController(VendingMachineRepository vendingMachineRepository, 
                                 MachineSlotRepository machineSlotRepository,
                                 TempUserRepository tempUserRepository,
                                 VmInventoryRepository vmInventoryRepository,
                                 RateCardRepository rateCardRepository) {
        this.vendingMachineRepository = vendingMachineRepository;
        this.machineSlotRepository = machineSlotRepository;
        this.tempUserRepository = tempUserRepository;
        this.vmInventoryRepository = vmInventoryRepository;
        this.rateCardRepository = rateCardRepository;
    }
    
    @GetMapping("/public/{serialNumber}")
    public ResponseEntity<?> getPublicMachine(@PathVariable String serialNumber,
                                              @RequestParam(required = false) String sessionId) {
        
        // Check if machine exists
        if (!vendingMachineRepository.findBySerialNumber(serialNumber).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        // If sessionId is provided, validate it and redirect to with-session endpoint
        if (sessionId != null && !sessionId.trim().isEmpty()) {
            TempUser tempUser = tempUserRepository.findBySessionId(sessionId).orElse(null);
            if (tempUser != null) {
                // Session is valid, redirect to with-session endpoint
                return ResponseEntity.status(302)
                    .header("Location", "/api/v1/machines/public/" + serialNumber + "/with-session/" + sessionId)
                    .build();
            }
        }
        
        // No valid session provided, return response indicating registration is needed
        SessionCheckResponse response = new SessionCheckResponse(
            true,
            "Session required to access machine inventory",
            "/api/v1/temp-user/register"
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/public/{serialNumber}/with-session/{sessionId}")
    public ResponseEntity<PublicMachineResponse> getPublicMachineWithSession(
            @PathVariable String serialNumber, 
            @PathVariable String sessionId) {
        
        // Validate session
        TempUser tempUser = tempUserRepository.findBySessionId(sessionId).orElse(null);
        
        if (tempUser == null) {
            return ResponseEntity.badRequest().build();
        }
        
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
                                Product product = slot.getItem();
                                Integer currentStock = vmInventoryRepository.getCurrentStock(slot.getId()).orElse(0);
                                
                                // Get actual price from rate card
                                java.math.BigDecimal price = null;
                                if (product != null) {
                                    price = rateCardRepository.getCurrentPrice(machine.getId(), product.getId())
                                            .orElse(java.math.BigDecimal.valueOf(20.00)); // Fallback price
                                }
                                
                                return new PublicMachineResponse.ProductInfo(
                                    slot.getId().toString(),
                                    product != null ? product.getId().toString() : null,
                                    product != null ? product.getName() : "Slot " + slot.getSlotNumber(),
                                    price,
                                    currentStock,
                                    product != null ? product.getImageUrl() : null
                                );
                            })
                            .collect(Collectors.toList());
                    
                    return ResponseEntity.ok(new PublicMachineResponse(machineInfo, userInfo, products));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
