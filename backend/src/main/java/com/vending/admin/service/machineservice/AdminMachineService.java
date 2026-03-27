package com.vending.admin.service.machineservice;

import java.util.List;

import com.vending.admin.dto.machinedto.CreateMachineDTO;
import com.vending.admin.dto.machinedto.MachineDetailsDTO;
import com.vending.admin.dto.machinedto.MachineOverviewDTO;
import com.vending.admin.dto.machinedto.MachineStatusDistributionDTO;
import com.vending.entity.VendingMachine;

public interface AdminMachineService {

    List<MachineOverviewDTO> getMachineOverview();

    VendingMachine createMachine(CreateMachineDTO dto);

    MachineDetailsDTO getMachineDetails(Integer machineId);

    MachineStatusDistributionDTO getMachineStatusDistribution();

}