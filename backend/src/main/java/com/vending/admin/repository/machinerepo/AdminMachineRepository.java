package com.vending.admin.repository.machinerepo;

import com.vending.entity.VendingMachine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AdminMachineRepository extends JpaRepository<VendingMachine, Integer> {

    @Query(value = """
        SELECT
vm.vm_mch_id,
vm.vm_mch_serial_number,
org.org_name,
loc.vm_location_name,
cl.cl_label,

vm.vm_mch_last_restocked,
vm.vm_mch_last_maintained,

(
 SELECT COUNT(*)
 FROM tb_orders ord
 WHERE ord.ord_vm_mch_id = vm.vm_mch_id
) AS todayTransactions,

(
 SELECT COALESCE(SUM(ord_total_amount),0)
 FROM tb_orders ord
 WHERE ord.ord_vm_mch_id = vm.vm_mch_id
) AS todaySales,

(
 SELECT COUNT(*)
 FROM tb_vm_row_stock s
 JOIN tb_vm_row_item i ON s.vms_vmi_id = i.vmi_id
 JOIN tb_vending_machine_row r ON i.vmi_row_id = r.vm_row_id
 WHERE r.vm_row_vm_mch_id = vm.vm_mch_id
 AND s.vms_quantity = 0
) AS stockOutSlots

FROM tb_vending_machines vm

LEFT JOIN tb_organization org
ON vm.vm_mch_org_id = org.org_id

LEFT JOIN tb_vm_location_mapping map
ON vm.vm_mch_id = map.vm_loc_vm_mch_id

LEFT JOIN tb_vm_location loc
ON map.vm_loc_vm_location_id = loc.vm_location_id

LEFT JOIN tb_code_list cl
ON vm.vm_mch_status = cl.cl_id
AND cl.cl_group = 'MACHINE_STATUS';
        """, nativeQuery = true)
    List<Object[]> fetchMachineOverview();

boolean existsBySerialNumber(String serialNumber);

@Query(value = """
SELECT
    SUM(CASE WHEN vm_mch_status = 1 THEN 1 ELSE 0 END) AS active_count,
    SUM(CASE WHEN vm_mch_status = 3 THEN 1 ELSE 0 END) AS maintenance_count,
    SUM(CASE WHEN vm_mch_status = 2 THEN 1 ELSE 0 END) AS inactive_count,
    COUNT(*) AS total_count
FROM tb_vending_machines
""", nativeQuery = true)
List<Object[]> fetchMachineStatusDistribution();




}