package com.vending.dto;

public class CheckoutRequest {
    private String sessionId;
    private Integer userId;
    private String paymentMode;

    public CheckoutRequest() {}

    public CheckoutRequest(String sessionId, Integer userId, String paymentMode) {
        this.sessionId = sessionId;
        this.userId = userId;
        this.paymentMode = paymentMode;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}
