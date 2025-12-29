package com.vendingmachine.dto;

import java.util.List;

public class PublicMachineResponse {
    private MachineInfo machine;
    private UserInfo user;
    private List<ProductInfo> products;
    
    public PublicMachineResponse() {}
    
    // Original constructor for backward compatibility
    public PublicMachineResponse(MachineInfo machine, List<ProductInfo> products) {
        this.machine = machine;
        this.products = products;
    }
    
    // New constructor with user info
    public PublicMachineResponse(MachineInfo machine, UserInfo user, List<ProductInfo> products) {
        this.machine = machine;
        this.user = user;
        this.products = products;
    }
    
    // Getters and Setters
    public MachineInfo getMachine() {
        return machine;
    }
    
    public void setMachine(MachineInfo machine) {
        this.machine = machine;
    }
    
    public UserInfo getUser() {
        return user;
    }
    
    public void setUser(UserInfo user) {
        this.user = user;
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
    
    public static class UserInfo {
        private String sessionId;
        private String name;
        private String email;
        private String mobile;
        
        public UserInfo() {}
        
        public UserInfo(String sessionId, String name, String email, String mobile) {
            this.sessionId = sessionId;
            this.name = name;
            this.email = email;
            this.mobile = mobile;
        }
        
        // Getters and Setters
        public String getSessionId() {
            return sessionId;
        }
        
        public void setSessionId(String sessionId) {
            this.sessionId = sessionId;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getMobile() {
            return mobile;
        }
        
        public void setMobile(String mobile) {
            this.mobile = mobile;
        }
    }
    
    public static class ProductInfo {
        private String slotId;
        private String productId;
        private String name;
        private java.math.BigDecimal price;
        private Integer stock;
        private String image;
        
        public ProductInfo() {}
        
        public ProductInfo(String slotId, String productId, String name, java.math.BigDecimal price, Integer stock, String image) {
            this.slotId = slotId;
            this.productId = productId;
            this.name = name;
            this.price = price;
            this.stock = stock;
            this.image = image;
        }
        
        public String getSlotId() {
            return slotId;
        }
        
        public void setSlotId(String slotId) {
            this.slotId = slotId;
        }
        
        public String getProductId() {
            return productId;
        }
        
        public void setProductId(String productId) {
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
    }
}
