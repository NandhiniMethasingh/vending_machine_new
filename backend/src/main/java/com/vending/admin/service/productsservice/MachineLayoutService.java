package com.vending.admin.service.productsservice;



import com.vending.admin.dto.productsdto.AssignItemDTO;
import com.vending.admin.dto.productsdto.MachineLayoutDTO;


public interface MachineLayoutService {

    MachineLayoutDTO getMachineLayout(Integer machineId);
    void assignItemToRow(Integer machineId, Integer rowId, AssignItemDTO dto);


}