package com.vendingmachine.repository;

import com.vendingmachine.entity.VmInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VmInventoryRepository extends JpaRepository<VmInventory, Integer> {
    
    @Query("SELECT v.slotQuantity FROM VmInventory v WHERE v.slot.id = :slotId")
    Optional<Integer> getCurrentStock(@Param("slotId") Integer slotId);
}
