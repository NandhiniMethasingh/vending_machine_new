package com.vending.admin.dto.productsdto;



public class RowLayoutDTO {

    private Integer rowId;
    private Integer rowNumber;
    private Integer capacity;

    private Integer itemId;
    private String itemName;

    private Integer stock;   // ← THIS FIELD MUST EXIST

    public RowLayoutDTO() {
    }

    public Integer getRowId() {
        return rowId;
    }

    public void setRowId(Integer rowId) {
        this.rowId = rowId;
    }

    public Integer getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(Integer rowNumber) {
        this.rowNumber = rowNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {   // ← THIS METHOD FIXES YOUR ERROR
        this.stock = stock;
    }
}