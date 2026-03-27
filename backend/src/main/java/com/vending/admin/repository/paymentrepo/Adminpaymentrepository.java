package com.vending.admin.repository.paymentrepo;



import com.vending.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("adminPaymentRepository")  // ✅ ADD NAME
public interface Adminpaymentrepository extends JpaRepository<Payment, Integer> {

    @Query(value = """
        SELECT 
            CONCAT('PO-', LPAD(p.pay_id, 5, '0')),
            CONCAT(DATE_FORMAT(p.pay_created_at, '%Y-%m'), ' (W', WEEK(p.pay_created_at), ')'),
            p.pay_total_amount,
            ROUND(p.pay_total_amount * 0.04, 2),
            ROUND(p.pay_total_amount * 0.96, 2),
            cl.cl_label
        FROM tb_payments p
        LEFT JOIN tb_code_list cl ON cl.cl_id = p.pay_status
        ORDER BY p.pay_created_at DESC
    """, nativeQuery = true)
    List<Object[]> fetchPaymentList();
}
