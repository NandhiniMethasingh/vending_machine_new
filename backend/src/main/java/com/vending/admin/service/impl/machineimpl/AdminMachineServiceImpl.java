package com.vending.admin.service.impl.machineimpl;

import com.vending.admin.dto.machinedto.CreateMachineDTO;
import com.vending.admin.dto.machinedto.MachineDetailsDTO;
import com.vending.admin.dto.machinedto.MachineOverviewDTO;
import com.vending.admin.dto.machinedto.MachineStatusDistributionDTO;
import com.vending.admin.repository.machinerepo.AdminMachineRepository;
import com.vending.admin.service.machineservice.AdminMachineService;
import com.vending.entity.VendingMachine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.vending.admin.dto.machinedto.CreateMachineDTO;
import com.vending.entity.VendingMachine;

@Service
public class AdminMachineServiceImpl implements AdminMachineService {

    @Autowired
    private AdminMachineRepository repository;

    @Override
public List<MachineOverviewDTO> getMachineOverview() {

    List<Object[]> rows = repository.fetchMachineOverview();
    List<MachineOverviewDTO> result = new ArrayList<>();

    for (Object[] r : rows) {

        MachineOverviewDTO dto = new MachineOverviewDTO();

        dto.setMachineId(((Number) r[0]).longValue());
        dto.setSerialNumber((String) r[1]);
        dto.setOrganization((String) r[2]);
        dto.setLocation((String) r[3]);
        dto.setStatus((String) r[4]);

        dto.setLastRestocked(
    r[5] instanceof Timestamp ? ((Timestamp) r[5]).toLocalDateTime() : null
);

dto.setLastMaintained(
    r[6] instanceof Timestamp ? ((Timestamp) r[6]).toLocalDateTime() : null
);

        dto.setTodayTransactions(((Number) r[7]).intValue());
        dto.setTodaySales((BigDecimal) r[8]);
        dto.setStockOutSlots(((Number) r[9]).intValue());

        result.add(dto);
    }

    return result;
}

@Override
public VendingMachine createMachine(CreateMachineDTO dto) {

    if (repository.existsBySerialNumber(dto.getSerialNumber())) {
        throw new RuntimeException("Machine with this serial number already exists");
    }

    VendingMachine machine = new VendingMachine();

    machine.setSerialNumber(dto.getSerialNumber());
    machine.setOrgId(dto.getOrgId());
    machine.setStatus(dto.getStatus());

    return repository.save(machine);
}

 @Override
public MachineDetailsDTO getMachineDetails(Integer machineId) {

    VendingMachine machine = repository.findById(machineId)
            .orElseThrow(() -> new RuntimeException("Machine not found"));

    MachineDetailsDTO dto = new MachineDetailsDTO();

    dto.setMachineId(machine.getMachineId());
    dto.setSerialNumber(machine.getSerialNumber());
    dto.setOrgId(machine.getOrgId());
    dto.setStatus(machine.getStatus());
    dto.setLastRestocked(machine.getLastRestocked());
    dto.setLastMaintained(machine.getLastMaintained());
    dto.setCreatedAt(machine.getCreatedAt());

    return dto;
}

@Override
public MachineStatusDistributionDTO getMachineStatusDistribution() {

    List<Object[]> rows = repository.fetchMachineStatusDistribution();

    if (rows == null || rows.isEmpty()) {
        return new MachineStatusDistributionDTO(0.0, 0.0, 0.0);
    }

    Object[] row = rows.get(0);

    double active = row[0] != null ? ((Number) row[0]).doubleValue() : 0;
    double maintenance = row[1] != null ? ((Number) row[1]).doubleValue() : 0;
    double inactive = row[2] != null ? ((Number) row[2]).doubleValue() : 0;
    double total = row[3] != null ? ((Number) row[3]).doubleValue() : 0;

    if (total == 0) {
        return new MachineStatusDistributionDTO(0.0, 0.0, 0.0);
    }

    return new MachineStatusDistributionDTO(
            active,
            maintenance,
            inactive
    );
}
}