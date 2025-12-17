package com.vendingmachine.controller;

import com.vendingmachine.dto.PublicMachineResponse;
import com.vendingmachine.entity.MachineSlot;
import com.vendingmachine.entity.Product;
import com.vendingmachine.entity.VendingMachine;
import com.vendingmachine.repository.MachineSlotRepository;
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
    
    public PublicMachineController(VendingMachineRepository vendingMachineRepository, 
                                 MachineSlotRepository machineSlotRepository) {
        this.vendingMachineRepository = vendingMachineRepository;
        this.machineSlotRepository = machineSlotRepository;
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
}
