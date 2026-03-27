package com.vending.admin.repository.machinerepo;





import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.vending.entity.VendingMachine;

import java.util.List;

public interface MachineListRepository extends JpaRepository<VendingMachine, Integer> {

    @Query(value = """
        SELECT 
            vm.vm_mch_id,
            vm.vm_mch_serial_number,
            vm.vm_mch_serial_number,
            loc.vm_location_name,
            cl.cl_label,
            vm.vm_mch_last_seen

        FROM tb_vending_machines vm

        LEFT JOIN tb_vm_location_mapping map 
            ON map.vm_loc_vm_mch_id = vm.vm_mch_id

        LEFT JOIN tb_vm_location loc 
            ON loc.vm_location_id = map.vm_loc_vm_location_id

        LEFT JOIN tb_code_list cl 
            ON cl.cl_id = vm.vm_mch_status
            AND cl.cl_group = 'MACHINE_STATUS'

        ORDER BY vm.vm_mch_id DESC
    """, nativeQuery = true)
    List<Object[]> getMachineList();
}