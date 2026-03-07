package com.vending.service;

import com.vending.dto.VendRequestDto;
import com.vending.entity.VmRowItem;
import com.vending.entity.VmRowStock;
import com.vending.repository.OrderWriteRepository;
import com.vending.repository.VmRowItemRepository;
import com.vending.repository.VmRowStockRepository;
import com.vending.websocket.RawVendingWebSocketHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import com.vending.entity.Order;


@Service
@Transactional
public class VendService {

    private final RawVendingWebSocketHandler rawWebSocketHandler;
    private final VmRowItemRepository vmRowItemRepository;
    private final VmRowStockRepository vmRowStockRepository;

    private final FulfillmentService fulfillmentService;
private final OrderWriteRepository orderWriteRepository;


    @Autowired
public VendService(RawVendingWebSocketHandler rawWebSocketHandler,
                   VmRowItemRepository vmRowItemRepository,
                   VmRowStockRepository vmRowStockRepository,
                   FulfillmentService fulfillmentService,
                   OrderWriteRepository orderWriteRepository) {

    this.rawWebSocketHandler = rawWebSocketHandler;
    this.vmRowItemRepository = vmRowItemRepository;
    this.vmRowStockRepository = vmRowStockRepository;
    this.fulfillmentService = fulfillmentService;
    this.orderWriteRepository = orderWriteRepository;
}

    public boolean sendToPi(String machineId,Integer orderId, List<VendRequestDto> items) {

        Integer mchId = Integer.parseInt(machineId);

        // 🔹 For now bypass WebSocket
        boolean sent = true;

        if (!sent) {
            throw new RuntimeException("Vend command failed");
        }

        // 🔹 Reduce stock
        for (VendRequestDto item : items) {

            // 1️⃣ Find row
            VmRowItem rowItem = vmRowItemRepository
                    .findByVmiVmMchIdAndVmiRowId(mchId, item.getSlotId())
                    .orElseThrow(() ->
                            new RuntimeException("Row not found for slot "
                                    + item.getSlotId())
                    );

            // 2️⃣ Find stock
            VmRowStock stock = vmRowStockRepository
                    .findByVmsVmiId(rowItem.getVmiId())
                    .orElseThrow(() ->
                            new RuntimeException("Stock not found for VMI ID "
                                    + rowItem.getVmiId())
                    );

            // 3️⃣ Calculate new quantity
            int newQty = stock.getVmsQuantity() - item.getQuantity();

            if (newQty < 0) {
                throw new RuntimeException("Insufficient stock in slot "
                        + item.getSlotId());
            }

            // 4️⃣ Update stock
            stock.setVmsQuantity(newQty);
            stock.setVmsLastVendingDate(LocalDateTime.now());

            vmRowStockRepository.save(stock);

            System.out.println("✅ Stock updated for slot "
                    + item.getSlotId() + " → new qty = " + newQty);

        }
    
                    // 🔥 CREATE FULFILLMENT AFTER SUCCESSFUL VEND

                 Order order = orderWriteRepository.findById(orderId)
                      .orElseThrow(() -> new RuntimeException("Order not found"));
                
                System.out.println("CALLING FULFILLMENT SERVICE NOW for order: " + orderId);

                 fulfillmentService.createFulfillmentForOrder(order);
        

        return true;
    }

    public boolean isMachineConnected(String machineId) {
        return rawWebSocketHandler.isMachineConnected(machineId);
        //return true;
    }

    public Map<String, ?> getConnectedMachines() {
        return rawWebSocketHandler.getConnectedMachines();
    }
}