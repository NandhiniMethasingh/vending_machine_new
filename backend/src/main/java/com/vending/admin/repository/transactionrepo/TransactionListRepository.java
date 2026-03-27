package com.vending.admin.repository.transactionrepo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import com.vending.entity.Payment;   // ✅ IMPORTANT

public interface TransactionListRepository extends PagingAndSortingRepository<Payment, Integer> {

    @Query(value = """
        SELECT 
            CONCAT('TXN-', p.pay_id),
            vm.vm_mch_serial_number,
            loc.vm_location_name,
            cl_payment.cl_label,
            p.pay_total_amount,
            cl_status.cl_label,
            p.pay_initiated_at,
            p.pay_id

        FROM tb_payments p

        LEFT JOIN tb_orders o ON p.pay_order_id = o.ord_id
        LEFT JOIN tb_vending_machines vm ON p.pay_vm_mch_id = vm.vm_mch_id

        LEFT JOIN tb_vm_location_mapping map ON map.vm_loc_vm_mch_id = vm.vm_mch_id
        LEFT JOIN tb_vm_location loc ON loc.vm_location_id = map.vm_loc_vm_location_id

        LEFT JOIN tb_code_list cl_payment ON cl_payment.cl_id = p.pay_payment_mode
        LEFT JOIN tb_code_list cl_status ON cl_status.cl_id = p.pay_status

        WHERE (:status IS NULL OR cl_status.cl_label = :status)
        AND (:method IS NULL OR cl_payment.cl_label = :method)
        AND (:fromDate IS NULL OR DATE(p.pay_initiated_at) >= :fromDate)
        AND (:toDate IS NULL OR DATE(p.pay_initiated_at) <= :toDate)

        ORDER BY p.pay_initiated_at DESC
        """,
        countQuery = """
        SELECT COUNT(*)
        FROM tb_payments p
        LEFT JOIN tb_code_list cl_payment ON cl_payment.cl_id = p.pay_payment_mode
        LEFT JOIN tb_code_list cl_status ON cl_status.cl_id = p.pay_status

        WHERE (:status IS NULL OR cl_status.cl_label = :status)
        AND (:method IS NULL OR cl_payment.cl_label = :method)
        AND (:fromDate IS NULL OR DATE(p.pay_initiated_at) >= :fromDate)
        AND (:toDate IS NULL OR DATE(p.pay_initiated_at) <= :toDate)
        """,
        nativeQuery = true)
    Page<Object[]> getTransactions(
            @Param("status") String status,
            @Param("method") String method,
            @Param("fromDate") String fromDate,
            @Param("toDate") String toDate,
            Pageable pageable
    );
}