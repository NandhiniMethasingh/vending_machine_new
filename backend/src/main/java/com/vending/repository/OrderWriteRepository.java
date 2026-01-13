package com.vending.repository;

import com.vending.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderWriteRepository extends JpaRepository<Order, Integer> {
    
    List<Order> findBySessionId(String sessionId);
    
    Optional<Order> findBySessionIdAndStatus(String sessionId, Integer status);
    
    List<Order> findByVmMchIdAndStatus(Integer vmMchId, Integer status);
    
    @Query("SELECT o FROM Order o WHERE o.sessionId = :sessionId AND o.vmMchId = :vmMchId AND o.status = 1")
    Optional<Order> findActiveOrderBySessionAndMachine(@Param("sessionId") String sessionId, @Param("vmMchId") Integer vmMchId);
    
    @Query("SELECT o FROM Order o WHERE o.paymentReference = :paymentReference")
    Optional<Order> findByPaymentReference(@Param("paymentReference") String paymentReference);
    
    boolean existsBySessionIdAndVmMchIdAndStatus(String sessionId, Integer vmMchId, Integer status);
}
