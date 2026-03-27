package com.vending.admin.dto.productsdto;



import java.math.BigDecimal;

public class ProductListDTO {

    private Integer id;
    private String name;
    private String category;
    private BigDecimal price;
    private String status;

    public ProductListDTO(Integer id, String name, String category,
                          BigDecimal price, String status) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.status = status;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public String getStatus() { return status; }
}
