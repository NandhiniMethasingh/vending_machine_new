package com.vending.repository;

import com.vending.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderItemWriteRepository extends JpaRepository<OrderItem, Integer> {
    
    List<OrderItem> findByOrderId(Integer orderId);
    
    List<OrderItem> findByOrderIdAndItemStatus(Integer orderId, Integer itemStatus);
    
    Optional<OrderItem> findByOrderIdAndItemId(Integer orderId, Integer itemId);
    
    @Modifying
    @Query("DELETE FROM OrderItem oi WHERE oi.orderId = :orderId")
    void deleteByOrderId(@Param("orderId") Integer orderId);
    
    @Modifying
    @Query("UPDATE OrderItem oi SET oi.itemStatus = :status WHERE oi.orderId = :orderId")
    void updateItemStatusByOrderId(@Param("orderId") Integer orderId, @Param("status") Integer status);
}
