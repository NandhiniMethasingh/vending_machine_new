package com.vending.admin.repository.transactionrepo;



import com.vending.admin.dto.transactiondto.RefundHistoryDTO;
import com.vending.admin.dto.transactiondto.TransactionDashboardDTO;
import com.vending.admin.dto.transactiondto.TransactionDetailsDTO;
import com.vending.admin.dto.transactiondto.TransactionIssueDTO;
import com.vending.admin.dto.transactiondto.TransactionLedgerDTO;
import com.vending.entity.Payment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TransactionRepository extends JpaRepository<Payment, Integer> {

    @Query("""
SELECT new com.vending.admin.dto.transactiondto.TransactionDashboardDTO(
    COUNT(CASE WHEN p.status = 1 OR p.status = 3 THEN 1 END),
    COALESCE(SUM(CASE WHEN p.paymentMode != 1 AND p.status = 1 THEN 1 ELSE 0 END),0),
    COALESCE(SUM(CASE WHEN p.paymentMode = 1 AND p.status = 1 THEN 1 ELSE 0 END),0),
    COALESCE(SUM(CASE WHEN p.status = 3 THEN 1 ELSE 0 END),0)
)
FROM Payment p
""")
    TransactionDashboardDTO getDashboardMetrics();
 

//     @Query("""
// SELECT new com.vending.admin.dto.transactiondto.TransactionLedgerDTO(
//     p.paymentId,
//     vm.serialNumber,
//     pm.clLabel,
//     p.totalAmount,
//     ps.clLabel,
//     p.createdAt
// )
// FROM Payment p
// LEFT JOIN VendingMachine vm ON vm.machineId = p.vmMchId
// LEFT JOIN CodeList pm ON pm.clId = p.paymentMode AND pm.clGroup = 'PAYMENT_MODE'
// LEFT JOIN CodeList ps ON ps.clId = p.status AND ps.clGroup = 'PAYMENT_STATUS'
// WHERE
// (:machine IS NULL OR vm.serialNumber = :machine)
// AND (:payment IS NULL OR pm.clLabel = :payment)
// AND (:status IS NULL OR ps.clLabel = :status)
// ORDER BY p.createdAt DESC
// """)
// List<TransactionLedgerDTO> getLedger(
//         String machine,
//         String payment,
//         String status
// );

@Query(value = """
        SELECT 
            t.id,
            t.machine,
            i.item_name,
            i.item_image_url,
            t.payment_mode,
            t.amount,
            t.payment_status,
            t.initiated_at

        FROM transaction t
        LEFT JOIN item i ON t.item_id = i.item_id

        WHERE (:machine IS NULL OR t.machine = :machine)
        AND (:payment IS NULL OR t.payment_mode = :payment)
        AND (:status IS NULL OR t.payment_status = :status)

        ORDER BY t.initiated_at DESC
    """, nativeQuery = true)
    List<Object[]> getLedger(String machine, String payment, String status);

 @Query("""
    SELECT new com.vending.admin.dto.transactiondto.TransactionDetailsDTO(
        p.paymentId,
        vm.serialNumber,
        p.orderId,
        pm.clLabel,
        ps.clLabel,
        p.totalAmount,
        p.transactionReference,
        p.gatewayPaymentId,
        p.gatewayResponse,
        p.failureReason,
        p.refundAmount,
        p.refundReference,
        p.initiatedAt,
        p.completedAt
    )
    FROM Payment p
    LEFT JOIN VendingMachine vm ON vm.machineId = p.vmMchId
    LEFT JOIN CodeList pm ON pm.clId = p.paymentMode AND pm.clGroup = 'PAYMENT_MODE'
    LEFT JOIN CodeList ps ON ps.clId = p.status AND ps.clGroup = 'PAYMENT_STATUS'
    WHERE p.paymentId = :transactionId
    """)
    TransactionDetailsDTO getTransactionDetails(@Param("transactionId") Integer transactionId);

    @Query("""
    SELECT new com.vending.admin.dto.transactiondto.TransactionIssueDTO(
        p.paymentId,
        vm.serialNumber,
        pm.clLabel,
        p.totalAmount,
        ps.clLabel,
        p.failureReason,
        p.createdAt
    )
    FROM Payment p
    LEFT JOIN VendingMachine vm ON vm.machineId = p.vmMchId
    LEFT JOIN CodeList pm ON pm.clId = p.paymentMode AND pm.clGroup = 'PAYMENT_MODE'
    LEFT JOIN CodeList ps ON ps.clId = p.status AND ps.clGroup = 'PAYMENT_STATUS'
    WHERE ps.clLabel = :status
    ORDER BY p.createdAt DESC
    """)
    List<TransactionIssueDTO> getTransactionIssues(@Param("status") String status);

     @Modifying
    @Query("""
    UPDATE Payment p
    SET p.refundAmount = :refundAmount,
        p.status = 6
    WHERE p.paymentId = :paymentId
    """)
    void processRefund(@Param("paymentId") Integer paymentId,
                       @Param("refundAmount") BigDecimal refundAmount);

    @Query("""
SELECT new com.vending.admin.dto.transactiondto.RefundHistoryDTO(
    p.paymentId,
    vm.serialNumber,
    pm.clLabel,
    p.totalAmount,
    p.refundAmount,
    p.refundReference,
    ps.clLabel,
    p.updatedOn
)
FROM Payment p
LEFT JOIN VendingMachine vm ON vm.machineId = p.vmMchId
LEFT JOIN CodeList pm ON pm.clId = p.paymentMode AND pm.clGroup = 'PAYMENT_MODE'
LEFT JOIN CodeList ps ON ps.clId = p.status AND ps.clGroup = 'PAYMENT_STATUS'
WHERE p.refundAmount > 0
ORDER BY p.updatedOn DESC
""")
List<RefundHistoryDTO> getRefundHistory();

}

