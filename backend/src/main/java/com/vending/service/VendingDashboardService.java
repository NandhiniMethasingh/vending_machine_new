package com.vending.service;

import com.vending.dto.VendingDashboardItemDto;
import com.vending.dto.VendingDashboardResponse;
import com.vending.repository.VendingDashboardRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class VendingDashboardService {
    
    private static final Logger logger = LoggerFactory.getLogger(VendingDashboardService.class);
    
    private final VendingDashboardRepository vendingDashboardRepository;
    
    @Autowired
    public VendingDashboardService(VendingDashboardRepository vendingDashboardRepository) {
        this.vendingDashboardRepository = vendingDashboardRepository;
    }
    
    public VendingDashboardResponse getVendingDashboardItems(Integer machineId) {
        logger.info("Fetching vending dashboard items for machine ID: {}", machineId);
        
        try {
            validateMachineId(machineId);
            
            List<VendingDashboardItemDto> items = vendingDashboardRepository.getVendingDashboardItems(machineId);
            
            VendingDashboardResponse response = new VendingDashboardResponse();
            response.setItems(items);
            response.setMachineId(machineId);
            response.setMessage(items.isEmpty() ? "No items found for this machine" : "Items retrieved successfully");
            
            logger.info("Successfully retrieved {} items for machine ID: {}", items.size(), machineId);
            return response;
            
        } catch (Exception e) {
            logger.error("Error fetching vending dashboard items for machine ID: {}", machineId, e);
            throw new RuntimeException("Failed to fetch vending dashboard items: " + e.getMessage(), e);
        }
    }
    
    private void validateMachineId(Integer machineId) {
        if (machineId == null || machineId <= 0) {
            throw new IllegalArgumentException("Invalid machine ID provided");
        }
    }
}
