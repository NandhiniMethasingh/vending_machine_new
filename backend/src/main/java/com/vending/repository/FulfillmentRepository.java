package com.vending.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vending.entity.Fulfillment;

import java.util.List;
import java.util.Optional;

@Repository
public interface FulfillmentRepository extends JpaRepository<Fulfillment, Integer> {
    
    List<Fulfillment> findByOrderId(Integer orderId);
    
    List<Fulfillment> findByVmMchId(Integer vmMchId);
    
    Optional<Fulfillment> findByOrderIdAndVmMchId(Integer orderId, Integer vmMchId);
    
    @Query("SELECT f FROM Fulfillment f WHERE f.status = :status")
    List<Fulfillment> findByStatus(@Param("status") Integer status);
    
    @Query("SELECT f FROM Fulfillment f WHERE f.orderId IN :orderIds")
    List<Fulfillment> findByOrderIds(@Param("orderIds") List<Integer> orderIds);
}
