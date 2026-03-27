package com.vending.admin.repository.machinerepo;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vending.entity.VendingMachine;

public interface DashboardSummaryRepository extends JpaRepository<VendingMachine, Integer> {

    @Query(value = """
        SELECT 
            COUNT(*) AS totalMachines,
            SUM(CASE WHEN vm_mch_status = 1 THEN 1 ELSE 0 END) AS onlineMachines,
            SUM(CASE WHEN vm_mch_status = 2 THEN 1 ELSE 0 END) AS offlineMachines,
            0 AS lowStockItems,
            0 AS newMachines,
            0 AS maintenanceRequired,
            0 AS itemsRestocked,
            0 AS uptime
        FROM tb_vending_machines
    """, nativeQuery = true)
    Object[] getDashboardSummary();   // ✅ FIXED
}