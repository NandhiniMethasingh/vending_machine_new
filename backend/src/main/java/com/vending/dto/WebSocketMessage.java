package com.vending.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class WebSocketMessage {
    
    public enum MessageType {
        CONNECT,
        DISCONNECT,
        HEARTBEAT,
        VEND_REQUEST,
        VEND_RESPONSE,
        VEND_STATUS,
        ERROR
    }
    
    @JsonProperty("type")
    private MessageType type;
    
    @JsonProperty("machine_id")
    private String machineId;
    
    @JsonProperty("timestamp")
    private long timestamp;
    
    @JsonProperty("data")
    private Object data;
    
    public WebSocketMessage() {}
    
    public WebSocketMessage(MessageType type, String machineId, Object data) {
        this.type = type;
        this.machineId = machineId;
        this.timestamp = System.currentTimeMillis();
        this.data = data;
    }
    
    public MessageType getType() {
        return type;
    }
    
    public void setType(MessageType type) {
        this.type = type;
    }
    
    public String getMachineId() {
        return machineId;
    }
    
    public void setMachineId(String machineId) {
        this.machineId = machineId;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
    
    public Object getData() {
        return data;
    }
    
    public void setData(Object data) {
        this.data = data;
    }
}
