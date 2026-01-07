package com.vending.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_items_mtr")
public class Item {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Integer itemId;
    
    @Column(name = "item_name")
    private String itemName;
    
    @Column(name = "item_description", columnDefinition = "TEXT")
    private String itemDescription;
    
    @Column(name = "item_image_url", length = 1024)
    private String itemImageUrl;
    
    @Column(name = "item_category")
    private Integer itemCategory;
    
    @Column(name = "item_gst_percentage", precision = 5, scale = 2)
    private BigDecimal itemGstPercentage;
    
    @Column(name = "item_hsn_code", length = 10)
    private String itemHsnCode;
    
    @Column(name = "item_tax_rate", precision = 5, scale = 2)
    private BigDecimal itemTaxRate;
    
    @Column(name = "item_status")
    private Integer itemStatus;
    
    @Column(name = "item_created_at", updatable = false)
    private LocalDateTime itemCreatedAt;
    
    @Column(name = "item_updated_on")
    private LocalDateTime itemUpdatedOn;
    
    @Column(name = "item_timestamp")
    private LocalDateTime itemTimestamp;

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

    public LocalDateTime getItemCreatedAt() {
        return itemCreatedAt;
    }

    public void setItemCreatedAt(LocalDateTime itemCreatedAt) {
        this.itemCreatedAt = itemCreatedAt;
    }

    public LocalDateTime getItemUpdatedOn() {
        return itemUpdatedOn;
    }

    public void setItemUpdatedOn(LocalDateTime itemUpdatedOn) {
        this.itemUpdatedOn = itemUpdatedOn;
    }

    public LocalDateTime getItemTimestamp() {
        return itemTimestamp;
    }

    public void setItemTimestamp(LocalDateTime itemTimestamp) {
        this.itemTimestamp = itemTimestamp;
    }

    @PrePersist
    protected void onCreate() {
        itemCreatedAt = LocalDateTime.now();
        itemTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        itemUpdatedOn = LocalDateTime.now();
        itemTimestamp = LocalDateTime.now();
    }
}
