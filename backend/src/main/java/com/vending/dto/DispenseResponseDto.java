package com.vending.dto;

import java.time.LocalDateTime;
import java.util.List;

public class DispenseResponseDto {
    
    private Integer orderId;
    private String sessionId;
    private Integer vmMchId;
    private String paymentReference;
    private String status;
    private String message;
    private List<DispenseItemDto> items;
    private LocalDateTime processedAt;
    
    public static class DispenseItemDto {
        private Integer itemId;
        private Integer rowId;
        private Integer slotNumber;
        private Integer quantity;
        private Boolean stockAvailable;
        private String status;
        
        public Integer getItemId() {
            return itemId;
        }
        
        public void setItemId(Integer itemId) {
            this.itemId = itemId;
        }
        
        public Integer getRowId() {
            return rowId;
        }
        
        public void setRowId(Integer rowId) {
            this.rowId = rowId;
        }
        
        public Integer getSlotNumber() {
            return slotNumber;
        }
        
        public void setSlotNumber(Integer slotNumber) {
            this.slotNumber = slotNumber;
        }
        
        public Integer getQuantity() {
            return quantity;
        }
        
        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }
        
        public Boolean getStockAvailable() {
            return stockAvailable;
        }
        
        public void setStockAvailable(Boolean stockAvailable) {
            this.stockAvailable = stockAvailable;
        }
        
        public String getStatus() {
            return status;
        }
        
        public void setStatus(String status) {
            this.status = status;
        }
    }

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

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<DispenseItemDto> getItems() {
        return items;
    }

    public void setItems(List<DispenseItemDto> items) {
        this.items = items;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(LocalDateTime processedAt) {
        this.processedAt = processedAt;
    }
}
