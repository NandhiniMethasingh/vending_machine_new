package com.vendingmachine.dto;

public class TempUserResponse {
    private String sessionId;
    private String name;
    private String message;
    private boolean success;
    
    public TempUserResponse() {}
    
    public TempUserResponse(String sessionId, String name, String message, boolean success) {
        this.sessionId = sessionId;
        this.name = name;
        this.message = message;
        this.success = success;
    }
    
    // Getters and Setters
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
}
