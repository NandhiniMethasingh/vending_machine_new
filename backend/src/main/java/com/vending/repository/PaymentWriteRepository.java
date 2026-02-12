package com.vending.repository;

import com.vending.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentWriteRepository extends JpaRepository<Payment, Integer> {
    
    List<Payment> findBySessionId(String sessionId);
    
    Optional<Payment> findBySessionIdAndVmMchIdAndStatus(String sessionId, Integer vmMchId, Integer status);
    
    List<Payment> findByVmMchId(Integer vmMchId);
    
    List<Payment> findByOrderId(Integer orderId);
    
    Optional<Payment> findByAttemptKey(String attemptKey);
    
    Optional<Payment> findByGatewayPaymentId(String gatewayPaymentId);
    
    List<Payment> findByStatusAndNextRetryAtBefore(Integer status, LocalDateTime dateTime);
    
    boolean existsByAttemptKey(String attemptKey);
    
    boolean existsBySessionId(String sessionId);
    
    @Query("SELECT p FROM Payment p WHERE p.sessionId = :sessionId AND p.vmMchId = :vmMchId AND p.status = :status ORDER BY p.createdAt DESC")
    List<Payment> findPaymentsBySessionAndMachine(@Param("sessionId") String sessionId, @Param("vmMchId") Integer vmMchId, @Param("status") Integer status);
    
    @Query("SELECT p FROM Payment p WHERE p.status = :status AND p.retryCount < :maxRetries AND (p.nextRetryAt IS NULL OR p.nextRetryAt <= :now)")
    List<Payment> findRetryablePayments(@Param("status") Integer status, @Param("maxRetries") Integer maxRetries, @Param("now") LocalDateTime now);
    
    boolean existsByGatewayPaymentId(String gatewayPaymentId);
}
