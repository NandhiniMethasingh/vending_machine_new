package com.vending.service;

import com.vending.dto.VendRequestDto;
import com.vending.websocket.RawVendingWebSocketHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class VendService {

    private final RawVendingWebSocketHandler rawWebSocketHandler;

    @Autowired
    public VendService(RawVendingWebSocketHandler rawWebSocketHandler) {
        this.rawWebSocketHandler = rawWebSocketHandler;
    }

    public boolean sendToPi(String machineId, List<VendRequestDto> items) {
        try {
            System.out.println("=== VEND SERVICE: sendToPi ===");
            System.out.println("Target Machine ID: " + machineId);
            System.out.println("Items to send: " + items);
            
            if (!rawWebSocketHandler.isMachineConnected(machineId)) {
                System.out.println("❌ Machine not connected: " + machineId);
                throw new RuntimeException("Machine not connected: " + machineId);
            }

            System.out.println("✅ Machine is connected, sending vend commands...");
            boolean sent = rawWebSocketHandler.sendVendRequest(machineId, items);
            if (!sent) {
                System.out.println("❌ Failed to send vend command to machine: " + machineId);
                throw new RuntimeException("Failed to send vend command to machine: " + machineId);
            }
            System.out.println("✅ All vend commands sent to machine: " + machineId);
            System.out.println("==============================");
            return true;

        } catch (Exception e) {
            System.out.println("❌ Error in sendToPi: " + e.getMessage());
            throw new RuntimeException("Failed to send vend command to machine " + machineId, e);
        }
    }

    public boolean isMachineConnected(String machineId) {
        return rawWebSocketHandler.isMachineConnected(machineId);
    }

    public Map<String, ?> getConnectedMachines() {
        return rawWebSocketHandler.getConnectedMachines();
    }
}
