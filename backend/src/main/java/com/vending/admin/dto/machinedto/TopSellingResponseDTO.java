package com.vending.admin.dto.machinedto;



import java.util.List;

public class TopSellingResponseDTO {

    private List<TopSellingProductDTO> products;
    private int totalProducts;
    private Double totalRevenue;
    private int totalUnitsSold;

    public TopSellingResponseDTO(List<TopSellingProductDTO> products,
                                 int totalProducts,
                                 Double totalRevenue,
                                 int totalUnitsSold) {
        this.products = products;
        this.totalProducts = totalProducts;
        this.totalRevenue = totalRevenue;
        this.totalUnitsSold = totalUnitsSold;
    }

    public List<TopSellingProductDTO> getProducts() { return products; }
    public int getTotalProducts() { return totalProducts; }
    public Double getTotalRevenue() { return totalRevenue; }
    public int getTotalUnitsSold() { return totalUnitsSold; }
}