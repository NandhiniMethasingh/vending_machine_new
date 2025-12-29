package com.vendingmachine.repository;

import com.vendingmachine.entity.MachineSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MachineSlotRepository extends JpaRepository<MachineSlot, Integer> {
    
    List<MachineSlot> findByVendingMachineId(Integer vendingMachineId);
}
