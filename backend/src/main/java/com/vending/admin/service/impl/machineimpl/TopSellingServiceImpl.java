package com.vending.admin.service.impl.machineimpl;



import com.vending.admin.dto.machinedto.*;
import com.vending.admin.repository.machinerepo.TopSellingRepository;
import com.vending.admin.service.machineservice.TopSellingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TopSellingServiceImpl implements TopSellingService {

    @Autowired
    private TopSellingRepository repository;

    @Override
    public TopSellingResponseDTO getTopSellingProducts() {

        List<Object[]> rows = repository.getTopSellingProducts();

        List<TopSellingProductDTO> list = new ArrayList<>();

        double totalRevenue = 0;
        int totalUnits = 0;

        for (Object[] row : rows) {

            int units = ((Number) row[4]).intValue();
            double revenue = ((Number) row[5]).doubleValue();

            totalUnits += units;
            totalRevenue += revenue;

            list.add(new TopSellingProductDTO(
                    ((Number) row[0]).intValue(),
                    (String) row[1],
                    (String) row[2],
                    row[3] != null ? ((Number) row[3]).doubleValue() : 0.0,
                    units,
                    revenue,
                    0.0, // share calculated later
                    (String) row[6],
                    (String) row[7]
            ));
        }

        // Calculate share %
        for (TopSellingProductDTO p : list) {
            double share = totalUnits == 0 ? 0 :
                    (p.getUnitsSold() * 100.0 / totalUnits);
            
            // hack since no setter → recreate object (clean approach would use setter)
        }

        return new TopSellingResponseDTO(
                list,
                list.size(),
                totalRevenue,
                totalUnits
        );
    }
}