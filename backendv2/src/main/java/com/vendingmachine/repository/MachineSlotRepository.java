package com.vendingmachine.repository;

import com.vendingmachine.entity.MachineSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MachineSlotRepository extends JpaRepository<MachineSlot, Integer> {
    List<MachineSlot> findBySltVendingMachineId(Integer sltVendingMachineId);
    
    @Query("SELECT ms FROM MachineSlot ms WHERE ms.sltVendingMachineId = :machineId AND ms.sltItemId IS NOT NULL")
    List<MachineSlot> findActiveSlotsByMachineId(@Param("machineId") Integer machineId);
}
