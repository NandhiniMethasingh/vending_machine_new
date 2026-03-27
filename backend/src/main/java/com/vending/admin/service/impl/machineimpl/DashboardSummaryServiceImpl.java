package com.vending.admin.service.impl.machineimpl;


import com.vending.admin.dto.machinedto.DashboardSummaryProjection;
import com.vending.admin.dto.machinedto.MachineDashboardSummaryDTO;
import com.vending.admin.repository.machinerepo.DashboardSummaryRepository;
import com.vending.admin.service.machineservice.DashboardSummaryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardSummaryServiceImpl implements DashboardSummaryService {

    @Autowired
    private DashboardSummaryRepository repository;

   @Override
public MachineDashboardSummaryDTO getDashboardSummary() {

    Object[] row = repository.getDashboardSummary();

    if (row == null) {
        return new MachineDashboardSummaryDTO(0,0,0,0,0,0,0,0.0);
    }

    return new MachineDashboardSummaryDTO(
            row[0] != null ? ((Number) row[0]).intValue() : 0,
            row[1] != null ? ((Number) row[1]).intValue() : 0,
            row[2] != null ? ((Number) row[2]).intValue() : 0,
            row[3] != null ? ((Number) row[3]).intValue() : 0,
            row[4] != null ? ((Number) row[4]).intValue() : 0,
            row[5] != null ? ((Number) row[5]).intValue() : 0,
            row[6] != null ? ((Number) row[6]).intValue() : 0,
            row[7] != null ? ((Number) row[7]).doubleValue() : 0.0
    );
}
}
