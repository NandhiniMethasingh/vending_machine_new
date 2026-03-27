package com.vending.admin.dto.machinedto;



import java.util.List;

public class SalesRevenueByModeDTO {

    private List<String> labels;
    private List<Double> upi;
    private List<Double> card;
    private List<Double> wallet;

    public SalesRevenueByModeDTO(List<String> labels,
                                 List<Double> upi,
                                 List<Double> card,
                                 List<Double> wallet) {
        this.labels = labels;
        this.upi = upi;
        this.card = card;
        this.wallet = wallet;
    }

    public List<String> getLabels() { return labels; }
    public List<Double> getUpi() { return upi; }
    public List<Double> getCard() { return card; }
    public List<Double> getWallet() { return wallet; }
}