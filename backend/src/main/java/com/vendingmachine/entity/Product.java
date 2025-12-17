package com.vendingmachine.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_products")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prd_id", columnDefinition = "BIGINT")
    private Long id;
    
    @Column(name = "prd_name", nullable = false)
    private String name;
    
    @Column(name = "prd_description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "prd_image_url", length = 500)
    private String imageUrl;
    
    @Column(name = "prd_category")
    private Integer category;
    
    public Product() {}
    
    public Product(String name, String description, String imageUrl) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Integer getCategory() {
        return category;
    }
    
    public void setCategory(Integer category) {
        this.category = category;
    }
}
