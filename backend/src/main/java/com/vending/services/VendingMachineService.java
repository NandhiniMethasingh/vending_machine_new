package com.vending.services;

import com.vending.dto.MachineInventoryDTO;
import com.vending.models.MachineSlot;
import com.vending.models.VendingMachine;
import com.vending.repositories.MachineSlotRepository;
import com.vending.repositories.VendingMachineRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VendingMachineService {

    private static final Logger logger = LoggerFactory.getLogger(VendingMachineService.class);

    private final VendingMachineRepository vendingMachineRepository;
    private final MachineSlotRepository machineSlotRepository;

    public VendingMachineService(VendingMachineRepository vendingMachineRepository,
                                MachineSlotRepository machineSlotRepository) {
        this.vendingMachineRepository = vendingMachineRepository;
        this.machineSlotRepository = machineSlotRepository;
    }

    public List<MachineInventoryDTO> getMachineInventory(String machineSecret) {
        logger.info("Getting inventory for machine with secret: {}", machineSecret);
        
        VendingMachine machine = vendingMachineRepository.findBySecretAndActive(machineSecret)
                .orElseThrow(() -> new RuntimeException("Machine not found or inactive"));

        List<MachineSlot> slots = machineSlotRepository.findByMachineIdWithProductAndStock(machine.getId());
        
        return slots.stream()
                .map(this::convertToInventoryDTO)
                .collect(Collectors.toList());
    }

    public VendingMachine getMachineBySecret(String machineSecret) {
        return vendingMachineRepository.findBySecretAndActive(machineSecret)
                .orElseThrow(() -> new RuntimeException("Machine not found or inactive"));
    }

    public VendingMachine getMachineById(UUID machineId) {
        return vendingMachineRepository.findById(machineId)
                .orElseThrow(() -> new RuntimeException("Machine not found"));
    }

    public List<VendingMachine> getAllMachines() {
        return vendingMachineRepository.findAll()
                .stream()
                .collect(Collectors.toList());
    }

    public VendingMachine save(VendingMachine machine) {
        return vendingMachineRepository.save(machine);
    }

    private MachineInventoryDTO convertToInventoryDTO(MachineSlot slot) {
        MachineInventoryDTO dto = new MachineInventoryDTO();
        dto.setSlotId(slot.getId());
        dto.setSlotNumber(slot.getSlotNumber());
        dto.setAvailableQuantity(slot.getQuantity());
        dto.setMaxCapacity(slot.getMaxCapacity());

        if (slot.getProduct() != null) {
            dto.setProductId(slot.getProduct().getId());
            dto.setProductName(slot.getProduct().getName());
            dto.setProductDescription(slot.getProduct().getDescription());
            dto.setProductImageUrl(slot.getProduct().getImageUrl());
            dto.setPrice(slot.getProduct().getPrice());
        }

        return dto;
    }
}
