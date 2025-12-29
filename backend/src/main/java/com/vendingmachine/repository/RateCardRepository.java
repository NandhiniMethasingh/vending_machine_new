package com.vendingmachine.repository;

import com.vendingmachine.entity.RateCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface RateCardRepository extends JpaRepository<RateCard, Integer> {
    
    @Query("SELECT r.itemPrice FROM RateCard r WHERE r.vendingMachineId = :machineId " +
           "AND r.itemId = :itemId AND r.effectivePriceFrom <= CURRENT_DATE " +
           "AND (r.effectivePriceTo IS NULL OR r.effectivePriceTo >= CURRENT_DATE)")
    Optional<BigDecimal> getCurrentPrice(@Param("machineId") Integer machineId, @Param("itemId") Integer itemId);
}
