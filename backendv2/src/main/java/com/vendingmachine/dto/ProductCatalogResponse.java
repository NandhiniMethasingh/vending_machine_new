package com.vendingmachine.dto;

import java.math.BigDecimal;
import java.util.List;

public class ProductCatalogResponse {
    private List<ProductItem> products;

    public ProductCatalogResponse() {
    }

    public ProductCatalogResponse(List<ProductItem> products) {
        this.products = products;
    }

    public List<ProductItem> getProducts() {
        return products;
    }

    public void setProducts(List<ProductItem> products) {
        this.products = products;
    }

    public static class ProductItem {
        private Integer slotId;
        private Integer itemId;
        private String itemName;
        private String itemDescription;
        private String itemImageUrl;
        private BigDecimal price;
        private Integer availableQty;

        public ProductItem() {
        }

        public ProductItem(Integer slotId, Integer itemId, String itemName, String itemDescription, String itemImageUrl, BigDecimal price, Integer availableQty) {
            this.slotId = slotId;
            this.itemId = itemId;
            this.itemName = itemName;
            this.itemDescription = itemDescription;
            this.itemImageUrl = itemImageUrl;
            this.price = price;
            this.availableQty = availableQty;
        }

        public Integer getSlotId() {
            return slotId;
        }

        public void setSlotId(Integer slotId) {
            this.slotId = slotId;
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

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public Integer getAvailableQty() {
            return availableQty;
        }

        public void setAvailableQty(Integer availableQty) {
            this.availableQty = availableQty;
        }
    }
}
