package com.vending.admin.repository.machinerepo;

import com.vending.admin.dto.machinedto.MachineStockDTO;
import com.vending.admin.dto.machinedto.MachineAlertDTO;
import com.vending.admin.dto.machinedto.MachineAnalyticsDTO;
import com.vending.entity.VmRowStock;


import com.vending.entity.VmRowItem;
import com.vending.entity.VendingMachineRow;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.vending.admin.dto.machinedto.MachineSummaryDTO;
import com.vending.admin.dto.machinedto.MachineTransactionDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface MachineRepository extends JpaRepository<VmRowStock, Integer> {

    // ---------------- MACHINE STOCK API ----------------
    @Query("""
       SELECT new com.vending.admin.dto.machinedto.MachineStockDTO(
            r.vmRowId,
            r.vmRowNumber,
            i.vmiItemId,
            s.vmsQuantity,
            r.vmRowMaxCapacity,
            CASE
                WHEN s.vmsQuantity = 0 THEN 'OUT_OF_STOCK'
                WHEN s.vmsQuantity < 3 THEN 'LOW_STOCK'
                ELSE 'AVAILABLE'
            END
       )
       FROM VmRowStock s
       JOIN VmRowItem i ON s.vmsVmiId = i.vmiId
       JOIN VendingMachineRow r ON i.vmiRowId = r.vmRowId
       WHERE r.vmRowVmMchId = :machineId
    """)
    List<MachineStockDTO> getMachineStock(@Param("machineId") Long machineId);


    // ---------------- MACHINE ALERTS API ----------------
    @Query("""
       SELECT new com.vending.admin.dto.machinedto.MachineAlertDTO(
            r.vmRowNumber,
            i.vmiItemId,
            s.vmsQuantity,
            r.vmRowMaxCapacity,
            CASE
                WHEN s.vmsQuantity = 0 THEN 'OUT_OF_STOCK'
                WHEN s.vmsQuantity < 3 THEN 'LOW_STOCK'
            END
       )
       FROM VmRowStock s
       JOIN VmRowItem i ON s.vmsVmiId = i.vmiId
       JOIN VendingMachineRow r ON i.vmiRowId = r.vmRowId
       WHERE r.vmRowVmMchId = :machineId
       AND (s.vmsQuantity = 0 OR s.vmsQuantity < 3)
    """)
    List<MachineAlertDTO> getMachineAlerts(@Param("machineId") Long machineId);


    @Query("""
SELECT new com.vending.admin.dto.machinedto.MachineSummaryDTO(
    (r.vmRowVmMchId * 1L),
    COUNT(r.vmRowId),
    SUM(CASE WHEN s.vmsQuantity < 3 AND s.vmsQuantity > 0 THEN 1 ELSE 0 END),
    SUM(CASE WHEN s.vmsQuantity = 0 THEN 1 ELSE 0 END),
    SUM(s.vmsQuantity * 1L),
    SUM(r.vmRowMaxCapacity * 1L)
)
FROM VmRowStock s
JOIN VmRowItem i ON s.vmsVmiId = i.vmiId
JOIN VendingMachineRow r ON i.vmiRowId = r.vmRowId
WHERE r.vmRowVmMchId = :machineId
GROUP BY r.vmRowVmMchId
""")
MachineSummaryDTO getMachineSummary(@Param("machineId") Long machineId);


@Query("""
SELECT new com.vending.admin.dto.machinedto.MachineTransactionDTO(
    p.paymentId,
    p.orderId,
    p.totalAmount,
    p.paymentMode,
    p.status,
    p.createdAt
)
FROM Payment p
WHERE p.vmMchId = :machineId
ORDER BY p.createdAt DESC
""")
List<MachineTransactionDTO> getMachineTransactions(@Param("machineId") Long machineId);


@Query("""
SELECT new com.vending.admin.dto.machinedto.MachineAnalyticsDTO(
    p.vmMchId * 1L,
    SUM(CASE WHEN p.createdAt >= :todayStart THEN p.totalAmount ELSE 0 END),
    SUM(CASE WHEN p.createdAt >= :todayStart THEN 1 ELSE 0 END),
    SUM(CASE WHEN p.createdAt >= :weekStart THEN p.totalAmount ELSE 0 END),
    AVG(p.totalAmount)
)
FROM Payment p
WHERE p.vmMchId = :machineId
AND p.status = 4
GROUP BY p.vmMchId
""")
MachineAnalyticsDTO getMachineAnalytics(
        @Param("machineId") Long machineId,
        @Param("todayStart") LocalDateTime todayStart,
        @Param("weekStart") LocalDateTime weekStart
);

@Query(value = """
SELECT 
    o.ord_created_at AS timestamp,
    'VEND' AS activityType,
    GROUP_CONCAT(DISTINCT i.item_name) AS productName,
    o.ord_total_amount AS amount,
    o.ord_status AS status
FROM tb_orders o
JOIN tb_order_items oi 
    ON o.ord_id = oi.oit_order_id
JOIN tb_items_mtr i 
    ON oi.oit_item_id = i.item_id
WHERE o.ord_vm_mch_id = :machineId
AND o.ord_paid_status = 1
AND o.ord_total_amount > 0
AND o.ord_status = 1
GROUP BY o.ord_id
ORDER BY o.ord_created_at DESC;
""", nativeQuery = true)
List<Object[]> getMachineActivity(@Param("machineId") Long machineId);}

