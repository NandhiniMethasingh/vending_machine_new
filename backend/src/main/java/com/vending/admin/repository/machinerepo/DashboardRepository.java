package com.vending.admin.repository.machinerepo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.vending.entity.VendingMachine;

@Repository
public interface DashboardRepository extends JpaRepository<VendingMachine, Integer> {

    @Query(value = """
    SELECT 
COUNT(*) AS totalMachines,
SUM(CASE WHEN vm_mch_status = 1 THEN 1 ELSE 0 END) AS onlineMachines,
SUM(CASE WHEN vm_mch_status = 0 THEN 1 ELSE 0 END) AS offlineMachines
FROM tb_vending_machines
    """, nativeQuery = true)
    Object getMachinesDashboard();

   @Query(value = """
    SELECT 
    DATE_FORMAT(pay_created_at,'%b') AS month,
    SUM(pay_total_amount) AS revenue
    FROM tb_payments
    GROUP BY DATE_FORMAT(pay_created_at,'%b')
    ORDER BY MIN(pay_created_at)
    """, nativeQuery = true)
    List<Object[]> getSalesRevenue();

}

