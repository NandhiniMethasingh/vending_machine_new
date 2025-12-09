package com.vending.repositories;

import com.vending.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    
    List<Order> findByUserId(UUID userId);
    
    List<Order> findByMachineId(UUID machineId);
    
    @Query("SELECT o FROM Order o WHERE o.userId = :userId AND o.machineId = :machineId ORDER BY o.createdAt DESC")
    List<Order> findByUserIdAndMachineId(@Param("userId") UUID userId, @Param("machineId") UUID machineId);
    
    @Query("SELECT o FROM Order o WHERE o.paymentReference = :paymentReference")
    Optional<Order> findByPaymentReference(@Param("paymentReference") String paymentReference);
}
