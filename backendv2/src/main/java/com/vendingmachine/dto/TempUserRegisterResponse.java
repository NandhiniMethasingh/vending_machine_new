package com.vendingmachine.dto;

public class TempUserRegisterResponse {
    private String sessionId;
    private String userType;
    private Integer machineId;
    private String redirect;

    public TempUserRegisterResponse() {
    }

    public TempUserRegisterResponse(String sessionId, String userType, Integer machineId, String redirect) {
        this.sessionId = sessionId;
        this.userType = userType;
        this.machineId = machineId;
        this.redirect = redirect;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public Integer getMachineId() {
        return machineId;
    }

    public void setMachineId(Integer machineId) {
        this.machineId = machineId;
    }

    public String getRedirect() {
        return redirect;
    }

    public void setRedirect(String redirect) {
        this.redirect = redirect;
    }
}
