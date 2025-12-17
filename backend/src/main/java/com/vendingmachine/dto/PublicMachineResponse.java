package com.vendingmachine.dto;

import java.util.List;

public class PublicMachineResponse {
    private MachineInfo machine;
    private List<ProductInfo> products;
    
    public PublicMachineResponse() {}
    
    public PublicMachineResponse(MachineInfo machine, List<ProductInfo> products) {
        this.machine = machine;
        this.products = products;
    }
    
    public MachineInfo getMachine() {
        return machine;
    }
    
    public void setMachine(MachineInfo machine) {
        this.machine = machine;
    }
    
    public List<ProductInfo> getProducts() {
        return products;
    }
    
    public void setProducts(List<ProductInfo> products) {
        this.products = products;
    }
    
    public static class MachineInfo {
        private String id;
        private String location;
        private Integer status;
        
        public MachineInfo() {}
        
        public MachineInfo(String id, String location, Integer status) {
            this.id = id;
            this.location = location;
            this.status = status;
        }
        
        public String getId() {
            return id;
        }
        
        public void setId(String id) {
            this.id = id;
        }
        
        public String getLocation() {
            return location;
        }
        
        public void setLocation(String location) {
            this.location = location;
        }
        
        public Integer getStatus() {
            return status;
        }
        
        public void setStatus(Integer status) {
            this.status = status;
        }
    }
    
    public static class ProductInfo {
        private Integer slot;
        private Long productId;
        private String name;
        private java.math.BigDecimal price;
        private Integer stock;
        private String image;
        private String description;
        
        public ProductInfo() {}
        
        public ProductInfo(Integer slot, Long productId, String name, java.math.BigDecimal price, Integer stock, String image, String description) {
            this.slot = slot;
            this.productId = productId;
            this.name = name;
            this.price = price;
            this.stock = stock;
            this.image = image;
            this.description = description;
        }
        
        public Integer getSlot() {
            return slot;
        }
        
        public void setSlot(Integer slot) {
            this.slot = slot;
        }
        
        public Long getProductId() {
            return productId;
        }
        
        public void setProductId(Long productId) {
            this.productId = productId;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public java.math.BigDecimal getPrice() {
            return price;
        }
        
        public void setPrice(java.math.BigDecimal price) {
            this.price = price;
        }
        
        public Integer getStock() {
            return stock;
        }
        
        public void setStock(Integer stock) {
            this.stock = stock;
        }
        
        public String getImage() {
            return image;
        }
        
        public void setImage(String image) {
            this.image = image;
        }
        
        public String getDescription() {
            return description;
        }
        
        public void setDescription(String description) {
            this.description = description;
        }
    }
}
