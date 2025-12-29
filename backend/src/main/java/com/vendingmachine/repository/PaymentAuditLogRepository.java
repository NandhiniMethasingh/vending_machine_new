package com.vendingmachine.repository;

import com.vendingmachine.entity.PaymentAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentAuditLogRepository extends JpaRepository<PaymentAuditLog, Long> {
    
    // Find audit logs by payment ID
    List<PaymentAuditLog> findByPaymentIdOrderByCreatedAtDesc(String paymentId);
    
    // Find audit logs by action
    List<PaymentAuditLog> findByActionOrderByCreatedAtDesc(String action);
    
    // Find audit logs by date range
    @Query("SELECT pal FROM PaymentAuditLog pal WHERE pal.createdAt BETWEEN :startDate AND :endDate ORDER BY pal.createdAt DESC")
    List<PaymentAuditLog> findByDateRange(@Param("startDate") LocalDateTime startDate, 
                                          @Param("endDate") LocalDateTime endDate);
    
    // Find audit logs for specific status changes
    @Query("SELECT pal FROM PaymentAuditLog pal WHERE pal.status = :status ORDER BY pal.createdAt DESC")
    List<PaymentAuditLog> findByStatus(@Param("status") String status);
    
    // Payment failure analysis
    @Query("SELECT pal.action, COUNT(pal) FROM PaymentAuditLog pal WHERE pal.createdAt BETWEEN :startDate AND :endDate " +
           "GROUP BY pal.action ORDER BY COUNT(pal) DESC")
    List<Object[]> getActionAnalytics(@Param("startDate") LocalDateTime startDate, 
                                     @Param("endDate") LocalDateTime endDate);
    
    // Find recent audit logs for monitoring
    @Query("SELECT pal FROM PaymentAuditLog pal WHERE pal.createdAt >= :since ORDER BY pal.createdAt DESC")
    List<PaymentAuditLog> findRecentAuditLogs(@Param("since") LocalDateTime since);
}
