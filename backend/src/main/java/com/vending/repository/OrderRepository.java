package com.vending.repository;

import com.vending.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    Optional<Order> findBySessionId(String sessionId);
    Optional<Order> findByOrderIdAndSessionIdAndVmMchId(Integer orderId, String sessionId, Integer vmMchId);
}
