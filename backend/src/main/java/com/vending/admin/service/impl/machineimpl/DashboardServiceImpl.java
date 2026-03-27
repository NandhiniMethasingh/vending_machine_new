package com.vending.admin.service.impl.machineimpl;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vending.admin.dto.machinedto.SalesRevenueDTO;
import com.vending.admin.repository.machinerepo.DashboardRepository;
import com.vending.admin.service.machineservice.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private DashboardRepository repository;

    @Override
    public Object getMachinesDashboard() {

        Object result = repository.getMachinesDashboard();

        return result;
    }

    @Override
    public SalesRevenueDTO getSalesRevenue() {

        List<Object[]> rows = repository.getSalesRevenue();

        List<String> labels = new ArrayList<>();
        List<Double> sales = new ArrayList<>();

        for (Object[] row : rows) {

            labels.add(row[0].toString());

            sales.add(
                row[1] != null
                ? ((Number) row[1]).doubleValue()
                : 0.0
            );
        }

        return new SalesRevenueDTO(labels, sales);
    }
}