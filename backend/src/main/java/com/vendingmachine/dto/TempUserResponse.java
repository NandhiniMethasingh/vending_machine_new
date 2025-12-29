package com.vendingmachine.dto;

public class TempUserResponse {
    private String sessionId;
    private String name;
    private String message;
    private boolean requiresMachineAccess;
    
    public TempUserResponse() {}
    
    public TempUserResponse(String sessionId, String name, String message, boolean requiresMachineAccess) {
        this.sessionId = sessionId;
        this.name = name;
        this.message = message;
        this.requiresMachineAccess = requiresMachineAccess;
    }
    
    // Getters and Setters
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public boolean isRequiresMachineAccess() { return requiresMachineAccess; }
    public void setRequiresMachineAccess(boolean requiresMachineAccess) { this.requiresMachineAccess = requiresMachineAccess; }
}
