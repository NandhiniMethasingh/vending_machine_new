package com.vendingmachine.repository;

import com.vendingmachine.entity.VMInventoryMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VMInventoryMasterRepository extends JpaRepository<VMInventoryMaster, Integer> {
    
    List<VMInventoryMaster> findByVmiVendingMachineId(Integer vmiVendingMachineId);
    
    Optional<VMInventoryMaster> findByVmiSltId(Integer vmiSltId);
    
    @Query("SELECT vmi FROM VMInventoryMaster vmi WHERE vmi.vmiSltId IN :slotIds")
    List<VMInventoryMaster> findBySlotIds(@Param("slotIds") List<Integer> slotIds);
}
