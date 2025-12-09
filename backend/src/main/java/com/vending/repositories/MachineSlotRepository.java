package com.vending.repositories;

import com.vending.models.MachineSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MachineSlotRepository extends JpaRepository<MachineSlot, UUID> {
    
    List<MachineSlot> findByMachineId(UUID machineId);
    
    @Query("SELECT ms FROM MachineSlot ms JOIN FETCH ms.product WHERE ms.machineId = :machineId AND ms.quantity > 0")
    List<MachineSlot> findByMachineIdWithProductAndStock(@Param("machineId") UUID machineId);
    
    Optional<MachineSlot> findByMachineIdAndSlotNumber(UUID machineId, Integer slotNumber);
    
    @Query("SELECT ms FROM MachineSlot ms WHERE ms.machineId = :machineId AND ms.productId = :productId")
    Optional<MachineSlot> findByMachineIdAndProductId(@Param("machineId") UUID machineId, @Param("productId") UUID productId);
}
