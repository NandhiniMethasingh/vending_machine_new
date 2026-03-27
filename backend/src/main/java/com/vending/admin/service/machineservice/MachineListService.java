package com.vending.admin.service.machineservice;



import com.vending.admin.dto.machinedto.MachineListDTO;
import java.util.List;

public interface MachineListService {

    List<MachineListDTO> getMachineList();
}
