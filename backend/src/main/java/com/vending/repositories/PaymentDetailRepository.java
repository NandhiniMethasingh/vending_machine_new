package com.vending.repositories;

import com.vending.models.PaymentDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PaymentDetailRepository extends JpaRepository<PaymentDetail, UUID> {
    
    List<PaymentDetail> findByPaymentId(UUID paymentId);
}
