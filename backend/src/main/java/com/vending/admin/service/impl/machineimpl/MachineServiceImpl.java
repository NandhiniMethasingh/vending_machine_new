package com.vending.admin.service.impl.machineimpl;

import com.vending.admin.dto.machinedto.MachineStockDTO;
import com.vending.admin.repository.machinerepo.*;
import com.vending.admin.service.machineservice.*;
import com.vending.entity.VendingMachine;

import java.sql.Timestamp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vending.admin.dto.machinedto.MachineActivityDTO;
import com.vending.admin.dto.machinedto.MachineAlertDTO;
import com.vending.admin.dto.machinedto.MachineAnalyticsDTO;
import com.vending.admin.dto.machinedto.MachineDetailsDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



import com.vending.admin.dto.machinedto.MachineSummaryDTO;
import com.vending.admin.dto.machinedto.MachineTransactionDTO;




@Service
public class MachineServiceImpl implements MachineService {

    @Autowired
    private MachineRepository machineRepository;

    @Override
    public List<MachineStockDTO> getMachineStock(Long machineId) {
        return machineRepository.getMachineStock(machineId);
    }

    @Override
public List<MachineAlertDTO> getMachineAlerts(Long machineId) {
    return machineRepository.getMachineAlerts(machineId);
}

@Override
public MachineSummaryDTO getMachineSummary(Long machineId) {
    return machineRepository.getMachineSummary(machineId);
}

@Override
public List<MachineTransactionDTO> getMachineTransactions(Long machineId) {
    return machineRepository.getMachineTransactions(machineId);
}

@Override
public MachineAnalyticsDTO getMachineAnalytics(Long machineId) {

    LocalDateTime todayStart = LocalDate.now().atStartOfDay();
    LocalDateTime weekStart = LocalDate.now().minusDays(7).atStartOfDay();

    return machineRepository.getMachineAnalytics(machineId, todayStart, weekStart);
}

@Override
public List<MachineActivityDTO> getMachineActivity(Long machineId) {

    List<Object[]> rows = machineRepository.getMachineActivity(machineId);
    List<MachineActivityDTO> list = new ArrayList<>();

    for (Object[] row : rows) {

        MachineActivityDTO dto = new MachineActivityDTO();

        Timestamp ts = (Timestamp) row[0];
        dto.setTimestamp(ts.toLocalDateTime());

        dto.setActivityType((String) row[1]);
        dto.setProductName((String) row[2]);
        dto.setAmount((BigDecimal) row[3]);
        dto.setStatus(String.valueOf(row[4]));

        list.add(dto);
    }

    return list;
}
}