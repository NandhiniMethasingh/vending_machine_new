package com.vending.repository;

import com.vending.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface ItemRepository extends JpaRepository<Item, Integer> {

    @Query("""
        SELECT i.itemTaxRate
        FROM Item i
        WHERE i.itemId = :itemId
          AND i.itemStatus = 1
    """)
    BigDecimal findTaxRateByItemId(@Param("itemId") Integer itemId);
}
