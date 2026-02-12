package com.vending.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.vending.entity.RateCard;

public interface RateCardRepository extends JpaRepository<RateCard, Integer> {

    @Query("""
        SELECT r.rcmItemPrice
        FROM RateCard r
        WHERE r.rcmItemId = :itemId
          AND r.rcmStatus = 1
          AND r.rcmEffectiveDateFrom <= CURRENT_DATE
          AND (r.rcmEffectiveDateTo IS NULL OR r.rcmEffectiveDateTo >= CURRENT_DATE)
        ORDER BY r.rcmEffectiveDateFrom DESC
    """)
    List<BigDecimal> findActivePriceByItemId(
        @Param("itemId") Integer itemId
    );
    
    Optional<RateCard> findByRcmVmLocationIdAndRcmItemIdAndRcmStatus(Integer vmLocationId, Integer itemId, Integer status);
}
