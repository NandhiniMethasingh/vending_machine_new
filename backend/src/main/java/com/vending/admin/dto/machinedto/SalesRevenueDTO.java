package com.vending.admin.dto.machinedto;



import java.util.List;

public class SalesRevenueDTO {

    private List<String> labels;
    private List<Double> sales;

    public SalesRevenueDTO() {}

    public SalesRevenueDTO(List<String> labels, List<Double> sales) {
        this.labels = labels;
        this.sales = sales;
    }

    public List<String> getLabels() {
        return labels;
    }

    public void setLabels(List<String> labels) {
        this.labels = labels;
    }

    public List<Double> getSales() {
        return sales;
    }

    public void setSales(List<Double> sales) {
        this.sales = sales;
    }
}