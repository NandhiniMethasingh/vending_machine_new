package com.vending.websocket;

import com.vending.dto.VendRequestDto;
import com.vending.dto.WebSocketMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Controller
public class VendingWebSocketController {
    
    private final SimpMessagingTemplate messagingTemplate;
    private final Map<String, String> connectedMachines = new ConcurrentHashMap<>();
    
    @Autowired
    public VendingWebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }
    
    @MessageMapping("/ws/connect")
    public void handleConnect(@Payload WebSocketMessage message) {
        String machineId = message.getMachineId();
        connectedMachines.put(machineId, "connected");
        
        System.out.println("Vending machine connected: " + machineId);
        
        // Send acknowledgment
        WebSocketMessage response = new WebSocketMessage(
            WebSocketMessage.MessageType.CONNECT,
            machineId,
            Map.of("status", "connected", "message", "Connection established")
        );
        
        messagingTemplate.convertAndSend("/topic/machine/" + machineId, response);
    }
    
    @MessageMapping("/ws/disconnect")
    public void handleDisconnect(@Payload WebSocketMessage message) {
        String machineId = message.getMachineId();
        connectedMachines.remove(machineId);
        
        System.out.println("Vending machine disconnected: " + machineId);
    }
    
    @MessageMapping("/ws/heartbeat")
    public void handleHeartbeat(@Payload WebSocketMessage message) {
        String machineId = message.getMachineId();
        
        // Update last seen
        connectedMachines.put(machineId, "active");
        
        // Send heartbeat response
        WebSocketMessage response = new WebSocketMessage(
            WebSocketMessage.MessageType.HEARTBEAT,
            machineId,
            Map.of("status", "alive", "timestamp", System.currentTimeMillis())
        );
        
        messagingTemplate.convertAndSend("/topic/machine/" + machineId, response);
    }
    
    @MessageMapping("/ws/vend")
    public void handleVendRequest(@Payload WebSocketMessage message) {
        String machineId = message.getMachineId();
        
        try {
            // Process vend request
            VendRequestDto vendRequest = (VendRequestDto) message.getData();
            
            System.out.println("Vend request from machine " + machineId + 
                             ": slot " + vendRequest.getSlotId() + 
                             ", qty " + vendRequest.getQuantity());
            
            // Send vend command to specific machine
            WebSocketMessage vendCommand = new WebSocketMessage(
                WebSocketMessage.MessageType.VEND_REQUEST,
                machineId,
                vendRequest
            );
            
            messagingTemplate.convertAndSend("/queue/machine/" + machineId + "/vend", vendCommand);
            
        } catch (Exception e) {
            WebSocketMessage error = new WebSocketMessage(
                WebSocketMessage.MessageType.ERROR,
                machineId,
                Map.of("error", "Failed to process vend request: " + e.getMessage())
            );
            
            messagingTemplate.convertAndSend("/topic/machine/" + machineId, error);
        }
    }
    
    @MessageMapping("/ws/vend/status")
    public void handleVendStatus(@Payload WebSocketMessage message) {
        String machineId = message.getMachineId();
        
        // Forward vend status to any interested parties
        messagingTemplate.convertAndSend("/topic/machine/" + machineId + "/status", message);
    }
    
    public void sendVendCommand(String machineId, VendRequestDto vendRequest) {
        WebSocketMessage vendCommand = new WebSocketMessage(
            WebSocketMessage.MessageType.VEND_REQUEST,
            machineId,
            vendRequest
        );
        
        messagingTemplate.convertAndSend("/queue/machine/" + machineId + "/vend", vendCommand);
    }
    
    public void sendVendStatusToSubscribers(String machineId, WebSocketMessage message) {
        // Forward vend status to STOMP subscribers
        messagingTemplate.convertAndSend("/topic/machine/" + machineId + "/status", message);
    }
    
    public Map<String, String> getConnectedMachines() {
        return new HashMap<>(connectedMachines);
    }
}
