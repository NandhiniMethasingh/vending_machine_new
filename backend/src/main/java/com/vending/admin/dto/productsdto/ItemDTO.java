package com.vending.admin.dto.productsdto;

 

import java.math.BigDecimal;

public class ItemDTO {

    private Integer itemId;
    private String itemName;
    private String itemDescription;
    private String itemImageUrl;
    private Integer itemCategory;
    private BigDecimal itemGstPercentage;
    private String itemHsnCode;
    private BigDecimal itemTaxRate;
    private Integer itemStatus;

    public ItemDTO() {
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

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getItemImageUrl() {
        return itemImageUrl;
    }

    public void setItemImageUrl(String itemImageUrl) {
        this.itemImageUrl = itemImageUrl;
    }

    public Integer getItemCategory() {
        return itemCategory;
    }

    public void setItemCategory(Integer itemCategory) {
        this.itemCategory = itemCategory;
    }

    public BigDecimal getItemGstPercentage() {
        return itemGstPercentage;
    }

    public void setItemGstPercentage(BigDecimal itemGstPercentage) {
        this.itemGstPercentage = itemGstPercentage;
    }

    public String getItemHsnCode() {
        return itemHsnCode;
    }

    public void setItemHsnCode(String itemHsnCode) {
        this.itemHsnCode = itemHsnCode;
    }

    public BigDecimal getItemTaxRate() {
        return itemTaxRate;
    }

    public void setItemTaxRate(BigDecimal itemTaxRate) {
        this.itemTaxRate = itemTaxRate;
    }

    public Integer getItemStatus() {
        return itemStatus;
    }

    public void setItemStatus(Integer itemStatus) {
        this.itemStatus = itemStatus;
    }
}