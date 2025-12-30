package com.vendingmachine.repository;

import com.vendingmachine.entity.RateCardMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface RateCardMasterRepository extends JpaRepository<RateCardMaster, Integer> {
    
    @Query("SELECT rcm FROM RateCardMaster rcm WHERE rcm.rcmVendingMachineId = :machineId AND rcm.rcmItemId = :itemId AND " +
           "(rcm.rcmEffectivePriceFrom IS NULL OR rcm.rcmEffectivePriceFrom <= :currentDate) AND " +
           "(rcm.rcmEffectivePriceTo IS NULL OR rcm.rcmEffectivePriceTo >= :currentDate)")
    RateCardMaster findCurrentRate(@Param("machineId") Integer machineId, 
                                   @Param("itemId") Integer itemId, 
                                   @Param("currentDate") LocalDate currentDate);
}
