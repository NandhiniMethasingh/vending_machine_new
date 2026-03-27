package com.vending.admin.repository.machinerepo;





import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vending.entity.VendingMachine;

import java.util.List;

public interface SalesRevenueRepository extends JpaRepository<VendingMachine, Integer> {

    @Query(value = """
        SELECT 
            DATE(t.initiated_at) AS label,

            SUM(CASE WHEN t.payment_mode = 'UPI' THEN t.amount ELSE 0 END) AS upi,
            SUM(CASE WHEN t.payment_mode = 'CARD' THEN t.amount ELSE 0 END) AS card,
            SUM(CASE WHEN t.payment_mode = 'WALLET' THEN t.amount ELSE 0 END) AS wallet

        FROM transaction t
        WHERE t.payment_status = 'SUCCESS'
        GROUP BY DATE(t.initiated_at)
        ORDER BY DATE(t.initiated_at)
    """, nativeQuery = true)
    List<Object[]> getSalesRevenueByMode();
}