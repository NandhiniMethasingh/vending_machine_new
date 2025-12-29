package com.vendingmachine.dto;

public class SessionCheckResponse {
    private boolean requiresSession;
    private String message;
    private String tempUserRegisterUrl;
    
    public SessionCheckResponse() {}
    
    public SessionCheckResponse(boolean requiresSession, String message, String tempUserRegisterUrl) {
        this.requiresSession = requiresSession;
        this.message = message;
        this.tempUserRegisterUrl = tempUserRegisterUrl;
    }
    
    public boolean isRequiresSession() {
        return requiresSession;
    }
    
    public void setRequiresSession(boolean requiresSession) {
        this.requiresSession = requiresSession;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getTempUserRegisterUrl() {
        return tempUserRegisterUrl;
    }
    
    public void setTempUserRegisterUrl(String tempUserRegisterUrl) {
        this.tempUserRegisterUrl = tempUserRegisterUrl;
    }
}
