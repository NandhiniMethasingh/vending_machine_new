package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_cart_items")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cit_id")
    private Integer citId;

    @Column(name = "cit_cart_id", nullable = false)
    private Integer citCartId;

    @Column(name = "cit_item_id", nullable = false)
    private Integer citItemId;

    @Column(name = "cit_quantity", nullable = false)
    private Integer citQuantity;

    @Column(name = "cit_unit_price", precision = 10, scale = 2)
    private BigDecimal citUnitPrice;

    @Column(name = "cit_tax_rate", precision = 5, scale = 2)
    private BigDecimal citTaxRate;

    @Column(name = "cit_total_amount", precision = 10, scale = 2)
    private BigDecimal citTotalAmount;

    @Column(name = "cit_created_at")
    private LocalDateTime citCreatedAt;

    @Column(name = "cit_updated_on")
    private LocalDateTime citUpdatedOn;

    @Column(name = "cit_timestamp")
    private LocalDateTime citTimestamp;

    public CartItem() {
        this.citQuantity = 0;
        this.citUnitPrice = BigDecimal.ZERO;
        this.citTaxRate = BigDecimal.ZERO;
        this.citTotalAmount = BigDecimal.ZERO;
        this.citCreatedAt = LocalDateTime.now();
    }

    public CartItem(Integer citCartId, Integer citItemId, Integer citQuantity, BigDecimal citUnitPrice) {
        this();
        this.citCartId = citCartId;
        this.citItemId = citItemId;
        this.citQuantity = citQuantity;
        this.citUnitPrice = citUnitPrice;
        this.citTotalAmount = citUnitPrice.multiply(BigDecimal.valueOf(citQuantity));
    }

    public Integer getCitId() {
        return citId;
    }

    public void setCitId(Integer citId) {
        this.citId = citId;
    }

    public Integer getCitCartId() {
        return citCartId;
    }

    public void setCitCartId(Integer citCartId) {
        this.citCartId = citCartId;
    }

    public Integer getCitItemId() {
        return citItemId;
    }

    public void setCitItemId(Integer citItemId) {
        this.citItemId = citItemId;
    }

    public Integer getCitQuantity() {
        return citQuantity;
    }

    public void setCitQuantity(Integer citQuantity) {
        this.citQuantity = citQuantity;
    }

    public BigDecimal getCitUnitPrice() {
        return citUnitPrice;
    }

    public void setCitUnitPrice(BigDecimal citUnitPrice) {
        this.citUnitPrice = citUnitPrice;
    }

    public BigDecimal getCitTaxRate() {
        return citTaxRate;
    }

    public void setCitTaxRate(BigDecimal citTaxRate) {
        this.citTaxRate = citTaxRate;
    }

    public BigDecimal getCitTotalAmount() {
        return citTotalAmount;
    }

    public void setCitTotalAmount(BigDecimal citTotalAmount) {
        this.citTotalAmount = citTotalAmount;
    }

    public LocalDateTime getCitCreatedAt() {
        return citCreatedAt;
    }

    public void setCitCreatedAt(LocalDateTime citCreatedAt) {
        this.citCreatedAt = citCreatedAt;
    }

    public LocalDateTime getCitUpdatedOn() {
        return citUpdatedOn;
    }

    public void setCitUpdatedOn(LocalDateTime citUpdatedOn) {
        this.citUpdatedOn = citUpdatedOn;
    }

    public LocalDateTime getCitTimestamp() {
        return citTimestamp;
    }

    public void setCitTimestamp(LocalDateTime citTimestamp) {
        this.citTimestamp = citTimestamp;
    }
}
