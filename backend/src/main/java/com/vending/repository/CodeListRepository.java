package com.vending.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vending.entity.CodeList;




import com.vending.entity.CodeListId;

public interface CodeListRepository extends JpaRepository<CodeList, CodeListId> {





    List<CodeList> findByClGroupAndClStatusOrderByClOrder(
            String clGroup,
            Integer clStatus
    );

    Optional<CodeList> findByClGroupAndClLabelAndClStatus(
            String clGroup,
            String clLabel,
            Integer clStatus
    );

    Optional<CodeList> findByClGroupAndClValueAndClStatus(
            String clGroup,
            Integer clValue,
            Integer clStatus
    );
    
	/*
	 * @Query(""" SELECT c.clValue FROM CodeList c WHERE c.clGroup =
	 * 'GST_CALCULATION_TYPE' AND c.clStatus = 1 """) Integer
	 * getActiveGstCalculationType();
	 */
    
    
    @Query("""
            SELECT c.clValue
            FROM CodeList c
            WHERE c.clGroup = 'GST_CALCULATION_TYPE'
              AND c.clStatus = 1
            ORDER BY c.clOrder
        """)
        List<Integer> findGstCalculationTypes();
}
