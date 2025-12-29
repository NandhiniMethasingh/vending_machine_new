package com.vendingmachine.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PaymentException extends RuntimeException {
    
    private final String errorCode;
    private final String paymentId;
    
    public PaymentException(String message) {
        this(message, null, null, null);
    }
    
    public PaymentException(String message, String errorCode) {
        this(message, errorCode, null, null);
    }
    
    public PaymentException(String message, String errorCode, String paymentId) {
        this(message, errorCode, paymentId, null);
    }
    
    public PaymentException(String message, String errorCode, String paymentId, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode != null ? errorCode : "PAYMENT_ERROR";
        this.paymentId = paymentId;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
    
    public String getPaymentId() {
        return paymentId;
    }
}
