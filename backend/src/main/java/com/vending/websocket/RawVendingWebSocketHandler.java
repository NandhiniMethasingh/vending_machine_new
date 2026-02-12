package com.vending.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vending.dto.VendRequestDto;
import com.vending.dto.WebSocketMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RawVendingWebSocketHandler extends TextWebSocketHandler {

    private final ObjectMapper objectMapper;

    // Store sessions by machine ID for multi-machine support
    private final Map<String, WebSocketSession> machineSessions = new ConcurrentHashMap<>();
    private final Map<String, String> sessionToMachineId = new ConcurrentHashMap<>();

    @Autowired
    public RawVendingWebSocketHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        System.out.println("Raw WebSocket connection established: " + session.getId());
        
        // Send test JSON message on new connection
        WebSocketMessage testMessage = new WebSocketMessage(
            WebSocketMessage.MessageType.CONNECT,
            null,
            Map.of(
                "status", "test_connection",
                "message", "WebSocket connection test successful",
                "sessionId", session.getId(),
                "timestamp", System.currentTimeMillis()
            )
        );
        
        sendMessage(session, testMessage);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        System.out.println("Received message from " + session.getId() + ": " + payload);

        try {
            WebSocketMessage wsMessage = objectMapper.readValue(payload, WebSocketMessage.class);
            String machineId = wsMessage.getMachineId();

            switch (wsMessage.getType()) {
                case CONNECT:
                    handleConnect(session, machineId, wsMessage);
                    break;
                case HEARTBEAT:
                    handleHeartbeat(session, machineId, wsMessage);
                    break;
                case VEND_STATUS:
                    handleVendStatus(session, machineId, wsMessage);
                    break;
                case ERROR:
                    handleError(session, machineId, wsMessage);
                    break;
                default:
                    sendError(session, "Unknown message type: " + wsMessage.getType());
            }
        } catch (Exception e) {
            System.err.println("Error processing message: " + e.getMessage());
            sendError(session, "Invalid message format: " + e.getMessage());
        }
    }

    private void handleConnect(WebSocketSession session, String machineId, WebSocketMessage message) {
        System.out.println("=== WEBSOCKET: handleConnect ===");
        System.out.println("Machine ID: " + machineId);
        System.out.println("Session ID: " + session.getId());
        
        if (machineId == null || machineId.isEmpty()) {
            System.out.println("❌ machine_id is required");
            sendError(session, "machine_id is required");
            return;
        }

        // Remove old session if machine reconnects
        WebSocketSession oldSession = machineSessions.get(machineId);
        if (oldSession != null && oldSession.isOpen() && !oldSession.getId().equals(session.getId())) {
            System.out.println("🔄 Removing old session for machine: " + machineId);
            try {
                oldSession.close(CloseStatus.NORMAL.withReason("Reconnected from new session"));
            } catch (IOException e) {
                System.err.println("Error closing old session: " + e.getMessage());
            }
        }

        // Register new session
        machineSessions.put(machineId, session);
        sessionToMachineId.put(session.getId(), machineId);

        System.out.println("✅ Machine connected: " + machineId + " (session: " + session.getId() + ")");
        System.out.println("📋 Total connected machines: " + machineSessions.keySet());
        System.out.println("==============================");

        // Send acknowledgment
        WebSocketMessage response = new WebSocketMessage(
            WebSocketMessage.MessageType.CONNECT,
            machineId,
            Map.of("status", "connected", "message", "Connection established")
        );

        sendMessage(session, response);
    }

    private void handleHeartbeat(WebSocketSession session, String machineId, WebSocketMessage message) {
        if (machineId == null) {
            machineId = sessionToMachineId.get(session.getId());
        }

        if (machineId != null) {
            System.out.println("Heartbeat from machine: " + machineId);

            WebSocketMessage response = new WebSocketMessage(
                WebSocketMessage.MessageType.HEARTBEAT,
                machineId,
                Map.of("status", "alive", "timestamp", System.currentTimeMillis())
            );

            sendMessage(session, response);
        }
    }

    private void handleVendStatus(WebSocketSession session, String machineId, WebSocketMessage message) {
        if (machineId == null) {
            machineId = sessionToMachineId.get(session.getId());
        }

        System.out.println("=== WEBSOCKET: handleVendStatus ===");
        System.out.println("Machine ID: " + machineId);
        System.out.println("Vend Status: " + message.getData());
        System.out.println("==============================");
    }

    private void handleError(WebSocketSession session, String machineId, WebSocketMessage message) {
        if (machineId == null) {
            machineId = sessionToMachineId.get(session.getId());
        }

        System.err.println("Error from machine " + machineId + ": " + message.getData());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String machineId = sessionToMachineId.remove(session.getId());
        if (machineId != null) {
            machineSessions.remove(machineId);
            System.out.println("Machine disconnected: " + machineId + " (reason: " + status.getReason() + ")");
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        System.err.println("Transport error for session " + session.getId() + ": " + exception.getMessage());
        afterConnectionClosed(session, CloseStatus.SERVER_ERROR);
    }

    // Send vend request to a specific machine
    public boolean sendVendRequest(String machineId, List<VendRequestDto> vendRequests) {
        System.out.println("=== WEBSOCKET HANDLER: sendVendRequest ===");
        System.out.println("Target Machine ID: " + machineId);
        System.out.println("Vend Requests: " + vendRequests);
        
        WebSocketSession session = machineSessions.get(machineId);
        if (session == null || !session.isOpen()) {
            System.out.println("❌ Machine not connected: " + machineId);
            System.out.println("Available machines: " + machineSessions.keySet());
            return false;
        }

        System.out.println("✅ Found session for machine: " + machineId);
        System.out.println("Session ID: " + session.getId());
        System.out.println("Session open: " + session.isOpen());
        
        WebSocketMessage message = new WebSocketMessage(
            WebSocketMessage.MessageType.VEND_REQUEST,
            machineId,
            vendRequests
        );
        
        System.out.println("📤 Sending WebSocket message: " + message);
        boolean result = sendMessage(session, message);
        System.out.println("📤 Send result: " + result);
        System.out.println("==============================");
        
        return result;
    }

    // Send message to session
    private boolean sendMessage(WebSocketSession session, WebSocketMessage message) {
        try {
            String json = objectMapper.writeValueAsString(message);
            System.out.println("📨 sendMessage called:");
            System.out.println("  Session ID: " + session.getId());
            System.out.println("  Message JSON: " + json);
            session.sendMessage(new TextMessage(json));
            System.out.println("  ✅ Message sent successfully");
            return true;
        } catch (IOException e) {
            System.err.println("❌ Failed to send message: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private void sendError(WebSocketSession session, String errorMessage) {
        WebSocketMessage error = new WebSocketMessage(
            WebSocketMessage.MessageType.ERROR,
            null,
            Map.of("error", errorMessage)
        );
        sendMessage(session, error);
    }

    // Get connected machines
    public Map<String, WebSocketSession> getConnectedMachines() {
        return new ConcurrentHashMap<>(machineSessions);
    }

    public boolean isMachineConnected(String machineId) {
        WebSocketSession session = machineSessions.get(machineId);
        return session != null && session.isOpen();
    }
}
