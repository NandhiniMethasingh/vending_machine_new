package com.vending.admin.repository.transactionrepo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vending.entity.Payment;

import java.util.List;

public interface TransactionExportRepository extends JpaRepository<Payment, Integer> {

    @Query(value = """
        SELECT 
            p.pay_id,
            vm.vm_mch_serial_number,
            loc.vm_location_name,
            cl_payment.cl_label,
            p.pay_total_amount,
            cl_status.cl_label,
            p.pay_initiated_at
        FROM tb_payments p

        LEFT JOIN tb_vending_machines vm ON p.pay_vm_mch_id = vm.vm_mch_id
        LEFT JOIN tb_vm_location_mapping map ON map.vm_loc_vm_mch_id = vm.vm_mch_id
        LEFT JOIN tb_vm_location loc ON loc.vm_location_id = map.vm_loc_vm_location_id

        LEFT JOIN tb_code_list cl_payment ON cl_payment.cl_id = p.pay_payment_mode
        LEFT JOIN tb_code_list cl_status ON cl_status.cl_id = p.pay_status

        ORDER BY p.pay_initiated_at DESC
    """, nativeQuery = true)
    List<Object[]> exportTransactions();
}