package com.vendingmachine.repository;

import com.vendingmachine.entity.InventoryReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryReservationRepository extends JpaRepository<InventoryReservation, String> {

    Optional<InventoryReservation> findById(String id);

    List<InventoryReservation> findBySlotIdAndStatus(Long slotId, String status);

    List<InventoryReservation> findByOrderId(String orderId);

    @Query("SELECT ir FROM InventoryReservation ir WHERE ir.status = :status AND ir.expiresAt <= :now")
    List<InventoryReservation> findExpiredReservations(@Param("status") String status, @Param("now") LocalDateTime now);
}
