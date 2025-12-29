package com.vendingmachine.repository;

import com.vendingmachine.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    
    // Idempotency support
    Optional<Payment> findByIdempotencyKey(String idempotencyKey);
    
    // Gateway payment ID lookup
    Optional<Payment> findByGatewayPaymentId(String gatewayPaymentId);

    // Payment status queries
    List<Payment> findByStatus(Integer status);

    // User payment history
    List<Payment> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Order payment lookup
    Optional<Payment> findByOrderId(Integer orderId);

    // Machine payment statistics
    @Query("SELECT COUNT(p), SUM(p.totalAmount) FROM Payment p WHERE p.machineId = :machineId " +
           "AND p.status = :status AND p.createdAt BETWEEN :startDate AND :endDate")
    Object[] getMachinePaymentStats(@Param("machineId") Long machineId,
                                   @Param("status") Integer status,
                                   @Param("startDate") LocalDateTime startDate,
                                   @Param("endDate") LocalDateTime endDate);

    // Payment analytics
    @Query("SELECT p.status, COUNT(p), SUM(p.totalAmount) FROM Payment p " +
           "WHERE p.createdAt BETWEEN :startDate AND :endDate " +
           "GROUP BY p.status")
    List<Object[]> getPaymentAnalytics(@Param("startDate") LocalDateTime startDate,
                                     @Param("endDate") LocalDateTime endDate);
}
