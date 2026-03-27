package com.vending.admin.dto.machinedto;



public class TopSellingProductDTO {

    private Integer itemId;
    private String itemName;
    private String category;
    private Double price;
    private Integer unitsSold;
    private Double revenue;
    private Double share;
    private String status;
    private String imageUrl;

    public TopSellingProductDTO(Integer itemId,
                                 String itemName,
                                 String category,
                                 Double price,
                                 Integer unitsSold,
                                 Double revenue,
                                 Double share,
                                 String status,
                                 String imageUrl) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.unitsSold = unitsSold;
        this.revenue = revenue;
        this.share = share;
        this.status = status;
        this.imageUrl = imageUrl;
    }

    public Integer getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public Double getPrice() { return price; }
    public Integer getUnitsSold() { return unitsSold; }
    public Double getRevenue() { return revenue; }
    public Double getShare() { return share; }
    public String getStatus() { return status; }
    public String getImageUrl() { return imageUrl; }
}
