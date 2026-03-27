package com.vending.admin.dto.transactiondto;

// import java.math.BigDecimal;
// import java.time.LocalDateTime;

// public class TransactionLedgerDTO {

//     private Integer id;
//     private String machine;
//     private String payment;
//     private BigDecimal amount;
//     private String status;
//     private LocalDateTime time;

//     public TransactionLedgerDTO(Integer id,
//                                 String machine,
//                                 String payment,
//                                 BigDecimal amount,
//                                 String status,
//                                 LocalDateTime time) {
//         this.id = id;
//         this.machine = machine;
//         this.payment = payment;
//         this.amount = amount;
//         this.status = status;
//         this.time = time;
//     }

//     public Integer getId() { return id; }
//     public String getMachine() { return machine; }
//     public String getPayment() { return payment; }
//     public BigDecimal getAmount() { return amount; }
//     public String getStatus() { return status; }
//     public LocalDateTime getTime() { return time; }
// }



import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionLedgerDTO {

    private Integer id;
    private String machine;
    private String productName;
    private String imageUrl;
    private String payment;
    private BigDecimal amount;
    private String status;
    private LocalDateTime time;

    public TransactionLedgerDTO(Integer id,
                                String machine,
                                String productName,
                                String imageUrl,
                                String payment,
                                BigDecimal amount,
                                String status,
                                LocalDateTime time) {
        this.id = id;
        this.machine = machine;
        this.productName = productName;
        this.imageUrl = imageUrl;
        this.payment = payment;
        this.amount = amount;
        this.status = status;
        this.time = time;
    }

    public Integer getId() { return id; }
    public String getMachine() { return machine; }
    public String getProductName() { return productName; }
    public String getImageUrl() { return imageUrl; }
    public String getPayment() { return payment; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public LocalDateTime getTime() { return time; }
}