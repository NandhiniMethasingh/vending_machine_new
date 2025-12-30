package com.vendingmachine.dto;

public class TempUserValidateResponse {
    private boolean valid;
    private String name;
    private String sessionId;

    public TempUserValidateResponse() {
    }

    public TempUserValidateResponse(boolean valid, String name, String sessionId) {
        this.valid = valid;
        this.name = name;
        this.sessionId = sessionId;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
