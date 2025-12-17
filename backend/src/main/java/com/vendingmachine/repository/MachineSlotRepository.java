package com.vendingmachine.repository;

import com.vendingmachine.entity.MachineSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MachineSlotRepository extends JpaRepository<MachineSlot, Integer> {
    
    @Query("SELECT ms FROM MachineSlot ms " +
           "JOIN ms.product p " +
           "JOIN ms.machine m " +
           "WHERE m.secretCode = :secretCode " +
           "AND ms.quantity > 0 " +
           "AND ms.product IS NOT NULL")
    List<MachineSlot> findAvailableSlotsByMachineSecretCode(@Param("secretCode") String secretCode);
}
