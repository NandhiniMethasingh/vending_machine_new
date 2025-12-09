package com.vending.services;

import com.vending.dto.DispenseInstructionDTO;
import com.vending.dto.DispenseStatusUpdateDTO;
import com.vending.models.*;
import com.vending.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DispenseService {

    private static final Logger logger = LoggerFactory.getLogger(DispenseService.class);

    private final DispenseLogRepository dispenseLogRepository;
    private final VendingMachineService vendingMachineService;
    private final PaymentDetailRepository paymentDetailRepository;
    private final OrderRepository orderRepository;
    private final MachineSlotRepository machineSlotRepository;

    public DispenseService(DispenseLogRepository dispenseLogRepository,
                          VendingMachineService vendingMachineService,
                          PaymentDetailRepository paymentDetailRepository,
                          OrderRepository orderRepository,
                          MachineSlotRepository machineSlotRepository) {
        this.dispenseLogRepository = dispenseLogRepository;
        this.vendingMachineService = vendingMachineService;
        this.paymentDetailRepository = paymentDetailRepository;
        this.orderRepository = orderRepository;
        this.machineSlotRepository = machineSlotRepository;
    }

    public List<DispenseInstructionDTO> getPendingDispenseInstructions(UUID machineId) {
        logger.info("Getting pending dispense instructions for machine {}", machineId);

        VendingMachine machine = vendingMachineService.getMachineById(machineId);
        
        List<DispenseLog> pendingLogs = dispenseLogRepository.findPendingDispenseLogsByMachineId(machineId);
        
        return pendingLogs.stream()
                .map(this::convertToDispenseInstructionDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void updateDispenseStatus(DispenseStatusUpdateDTO update) {
        logger.info("Updating dispense status for dispense ID: {}, status: {}", 
                   update.getDispenseId(), update.getStatus());

        DispenseLog dispenseLog = dispenseLogRepository.findById(update.getDispenseId())
                .orElseThrow(() -> new RuntimeException("Dispense log not found"));

        dispenseLog.setStatus(update.getStatus());
        dispenseLogRepository.save(dispenseLog);

        if (update.getStatus() == 1) { // SUCCESS
            handleSuccessfulDispense(dispenseLog);
        } else if (update.getStatus() == 2) { // FAILED
            handleFailedDispense(dispenseLog, update.getErrorMessage());
        }

        checkAndUpdateOrderCompletion(dispenseLog.getOrderId());
    }

    private void handleSuccessfulDispense(DispenseLog dispenseLog) {
        logger.info("Handling successful dispense for order {}", dispenseLog.getOrderId());

        List<PaymentDetail> paymentDetails = paymentDetailRepository.findByPaymentId(
                getPaymentIdForOrder(dispenseLog.getOrderId()));

        MachineSlot slot = machineSlotRepository.findById(dispenseLog.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        for (PaymentDetail detail : paymentDetails) {
            if (detail.getProductId().equals(slot.getProductId())) {
                detail.setDispenseStatus(1); // SUCCESS
                detail.setDispensedAt(Instant.now());
                paymentDetailRepository.save(detail);
                break;
            }
        }
    }

    private void handleFailedDispense(DispenseLog dispenseLog, String errorMessage) {
        logger.error("Handling failed dispense for order {}: {}", dispenseLog.getOrderId(), errorMessage);

        List<PaymentDetail> paymentDetails = paymentDetailRepository.findByPaymentId(
                getPaymentIdForOrder(dispenseLog.getOrderId()));

        MachineSlot slot = machineSlotRepository.findById(dispenseLog.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        for (PaymentDetail detail : paymentDetails) {
            if (detail.getProductId().equals(slot.getProductId())) {
                detail.setDispenseStatus(2); // FAILED
                paymentDetailRepository.save(detail);
                break;
            }
        }
    }

    private void checkAndUpdateOrderCompletion(UUID orderId) {
        List<DispenseLog> incompleteLogs = dispenseLogRepository.findIncompleteDispenseLogsByOrderId(orderId);
        
        if (incompleteLogs.isEmpty()) {
            logger.info("All dispense operations completed for order {}", orderId);
            Order order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));
            order.setStatus(2); // COMPLETED
            orderRepository.save(order);
        }
    }

    private UUID getPaymentIdForOrder(UUID orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        return UUID.randomUUID(); // This should be properly implemented to get actual payment ID
    }

    private DispenseInstructionDTO convertToDispenseInstructionDTO(DispenseLog dispenseLog) {
        DispenseInstructionDTO dto = new DispenseInstructionDTO();
        dto.setDispenseId(dispenseLog.getId());
        dto.setSlotId(dispenseLog.getSlotId());
        dto.setQuantity(dispenseLog.getQuantity());

        MachineSlot slot = machineSlotRepository.findById(dispenseLog.getSlotId())
                .orElse(null);

        if (slot != null) {
            dto.setSlotNumber(slot.getSlotNumber());
            if (slot.getProduct() != null) {
                dto.setProductName(slot.getProduct().getName());
            }
        }

        return dto;
    }
}
