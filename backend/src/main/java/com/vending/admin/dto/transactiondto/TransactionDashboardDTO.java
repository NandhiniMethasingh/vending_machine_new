package com.vending.admin.dto.transactiondto;



public class TransactionDashboardDTO {

    private Long totalTransactions;
    private Long cashlessTransactions;
    private Long cashTransactions;
    private Long refundTransactions;

    public TransactionDashboardDTO() {
    }

    public TransactionDashboardDTO(Long totalTransactions,
                                   Long cashlessTransactions,
                                   Long cashTransactions,
                                   Long refundTransactions) {
        this.totalTransactions = totalTransactions;
        this.cashlessTransactions = cashlessTransactions;
        this.cashTransactions = cashTransactions;
        this.refundTransactions = refundTransactions;
    }

    public Long getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(Long totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public Long getCashlessTransactions() {
        return cashlessTransactions;
    }

    public void setCashlessTransactions(Long cashlessTransactions) {
        this.cashlessTransactions = cashlessTransactions;
    }

    public Long getCashTransactions() {
        return cashTransactions;
    }

    public void setCashTransactions(Long cashTransactions) {
        this.cashTransactions = cashTransactions;
    }

    public Long getRefundTransactions() {
        return refundTransactions;
    }

    public void setRefundTransactions(Long refundTransactions) {
        this.refundTransactions = refundTransactions;
    }
}