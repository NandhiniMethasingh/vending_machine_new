package com.vending.admin.service.impl.machineimpl;



import com.vending.admin.dto.machinedto.SalesRevenueByModeDTO;
import com.vending.admin.repository.machinerepo.SalesRevenueRepository;
import com.vending.admin.service.machineservice.SalesRevenueByModeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalesRevenueByModeServiceImpl implements SalesRevenueByModeService {

    @Autowired
    private SalesRevenueRepository repository;

    @Override
    public SalesRevenueByModeDTO getSalesRevenueByMode() {

        List<Object[]> rows = repository.getSalesRevenueByMode();

        List<String> labels = new ArrayList<>();
        List<Double> upi = new ArrayList<>();
        List<Double> card = new ArrayList<>();
        List<Double> wallet = new ArrayList<>();

        for (Object[] row : rows) {

            labels.add(row[0].toString());

            upi.add(row[1] != null ? ((Number) row[1]).doubleValue() : 0.0);
            card.add(row[2] != null ? ((Number) row[2]).doubleValue() : 0.0);
            wallet.add(row[3] != null ? ((Number) row[3]).doubleValue() : 0.0);
        }

        return new SalesRevenueByModeDTO(labels, upi, card, wallet);
    }
}
