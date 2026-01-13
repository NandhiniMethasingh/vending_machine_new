package com.vending.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponseDto {
    
    @NotNull(message = "Order ID is required")
    private Integer orderId;
    
    @NotNull(message = "Session ID is required")
    private String sessionId;
    
    @NotNull(message = "Vending machine ID is required")
    private Integer vmMchId;
    
    private Integer cartId;
    
    private Integer userId;
    
    private Boolean isGuest;
    
    @NotNull(message = "Paid status is required")
    private Integer paidStatus;
    
    @NotNull(message = "Total quantity is required")
    private Integer totalQuantity;
    
    @NotNull(message = "Total amount is required")
    private BigDecimal totalAmount;
    
    @NotNull(message = "Status is required")
    private Integer status;
    
    private String paymentReference;
    
    private List<OrderItemDto> items;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedOn;
    
    private String message;

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getVmMchId() {
        return vmMchId;
    }

    public void setVmMchId(Integer vmMchId) {
        this.vmMchId = vmMchId;
    }

    public Integer getCartId() {
        return cartId;
    }

    public void setCartId(Integer cartId) {
        this.cartId = cartId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Boolean getIsGuest() {
        return isGuest;
    }

    public void setIsGuest(Boolean isGuest) {
        this.isGuest = isGuest;
    }

    public Integer getPaidStatus() {
        return paidStatus;
    }

    public void setPaidStatus(Integer paidStatus) {
        this.paidStatus = paidStatus;
    }

    public Integer getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Integer totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public List<OrderItemDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDto> items) {
        this.items = items;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    // Default constructor
    public OrderResponseDto() {}
    
    // Full constructor
    public OrderResponseDto(Integer orderId, String sessionId, Integer vmMchId, Integer cartId,
                           Integer paidStatus, Integer totalQuantity, BigDecimal totalAmount,
                           Integer status, String paymentReference, List<OrderItemDto> items,
                           LocalDateTime createdAt, LocalDateTime updatedOn, String message) {
        this.orderId = orderId;
        this.sessionId = sessionId;
        this.vmMchId = vmMchId;
        this.cartId = cartId;
        this.paidStatus = paidStatus;
        this.totalQuantity = totalQuantity;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentReference = paymentReference;
        this.items = items;
        this.createdAt = createdAt;
        this.updatedOn = updatedOn;
        this.message = message;
    }
}
