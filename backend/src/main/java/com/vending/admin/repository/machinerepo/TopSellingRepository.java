package com.vending.admin.repository.machinerepo;





import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vending.entity.VendingMachine;

import java.util.List;

public interface TopSellingRepository extends JpaRepository<VendingMachine, Integer> {

    @Query(value = """
        SELECT 
            i.item_id,
            i.item_name,
            i.item_category,
            i.item_price,

            COUNT(t.id) AS units_sold,
            SUM(t.amount) AS revenue,

            CASE 
                WHEN i.item_status = 1 THEN 'In Stock'
                ELSE 'Out of Stock'
            END AS status,

            i.item_image_url

        FROM `transaction` t
        JOIN item i ON t.item_id = i.item_id

        WHERE t.payment_status = 'SUCCESS'

        GROUP BY i.item_id, i.item_name, i.item_category, i.item_price, i.item_status, i.item_image_url
        ORDER BY revenue DESC
    """, nativeQuery = true)
    List<Object[]> getTopSellingProducts();
}