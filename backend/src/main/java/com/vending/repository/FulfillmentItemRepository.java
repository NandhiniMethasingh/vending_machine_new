package com.vending.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vending.entity.FulfillmentItem;

import java.util.List;
import java.util.Optional;

@Repository
public interface FulfillmentItemRepository extends JpaRepository<FulfillmentItem, Integer> {
    
    List<FulfillmentItem> findByFflId(Integer fflId);
    
    List<FulfillmentItem> findByVmMchId(Integer vmMchId);
    
    List<FulfillmentItem> findByFflIdAndVmMchId(Integer fflId, Integer vmMchId);
    
    Optional<FulfillmentItem> findByFflIdAndItemId(Integer fflId, Integer itemId);
    
    @Query("SELECT fi FROM FulfillmentItem fi WHERE fi.fflId IN :fflIds")
    List<FulfillmentItem> findByFflIds(@Param("fflIds") List<Integer> fflIds);
    
    @Query("SELECT fi FROM FulfillmentItem fi WHERE fi.vmMchId = :vmMchId AND fi.deliveredQty < fi.requestedQty")
    List<FulfillmentItem> findPendingItemsByMachine(@Param("vmMchId") Integer vmMchId);
}
