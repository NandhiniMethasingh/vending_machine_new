package com.vending.services;

import com.vending.models.MachineSlot;
import com.vending.repositories.MachineSlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MachineSlotService {

    private final MachineSlotRepository machineSlotRepository;

    public MachineSlotService(MachineSlotRepository machineSlotRepository) {
        this.machineSlotRepository = machineSlotRepository;
    }

    public List<MachineSlot> findAll() {
        return machineSlotRepository.findAll();
    }

    public MachineSlot save(MachineSlot slot) {
        return machineSlotRepository.save(slot);
    }

    public MachineSlot findById(UUID id) {
        return machineSlotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Machine slot not found"));
    }
}
