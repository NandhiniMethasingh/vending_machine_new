package com.vending.repositories;

import com.vending.models.DispenseLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DispenseLogRepository extends JpaRepository<DispenseLog, UUID> {
    
    List<DispenseLog> findByMachineId(UUID machineId);
    
    @Query("SELECT dl FROM DispenseLog dl WHERE dl.machineId = :machineId AND dl.status = 1 ORDER BY dl.timestamp ASC")
    List<DispenseLog> findPendingDispenseLogsByMachineId(@Param("machineId") UUID machineId);
    
    List<DispenseLog> findByOrderId(UUID orderId);
    
    @Query("SELECT dl FROM DispenseLog dl WHERE dl.orderId = :orderId AND dl.status != 2")
    List<DispenseLog> findIncompleteDispenseLogsByOrderId(@Param("orderId") UUID orderId);
}
