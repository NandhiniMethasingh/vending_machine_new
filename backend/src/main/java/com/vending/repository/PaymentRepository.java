package com.vending.repository;

import com.vending.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {
    Optional<Payment> findByOrderIdAndTransactionReference(Integer orderId, String transactionReference);
    Optional<Payment> findByOrderId(Integer orderId);
    @Query(value = "SELECT 1", nativeQuery = true)
    List<Object[]> getPaymentList();}
