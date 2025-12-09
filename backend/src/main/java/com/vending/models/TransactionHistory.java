package com.vending.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tb_transaction_history")
public class TransactionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "th_id", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "th_pay_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID paymentId;

    @Column(name = "th_order_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID orderId;

    @Column(name = "th_user_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID userId;

    @Column(name = "th_time_of_transaction", nullable = false)
    private Instant timeOfTransaction = Instant.now();

    @Column(name = "th_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "th_status", nullable = false)
    private Integer status = 1; // Default to SUCCESS

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "th_pay_id", insertable = false, updatable = false)
    private Payment payment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "th_order_id", insertable = false, updatable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "th_user_id", insertable = false, updatable = false)
    private User user;

    // Default constructor for JPA
    public TransactionHistory() {
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(UUID paymentId) {
        this.paymentId = paymentId;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public Instant getTimeOfTransaction() {
        return timeOfTransaction;
    }

    public void setTimeOfTransaction(Instant timeOfTransaction) {
        this.timeOfTransaction = timeOfTransaction;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
