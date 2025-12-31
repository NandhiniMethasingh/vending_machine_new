package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_rate_card_master")
public class RateCardMaster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rcm_id")
    private Integer rcmId;

    @Column(name = "rcm_person_id", nullable = false)
    private Integer rcmPersonId;

    @Column(name = "rcm_vending_machine_id", nullable = false)
    private Integer rcmVendingMachineId;

    @Column(name = "rcm_item_id", nullable = false)
    private Integer rcmItemId;

    @Column(name = "rcm_loc_id")
    private Integer rcmLocId;

    @Column(name = "rcm_item_price", precision = 10, scale = 2)
    private BigDecimal rcmItemPrice;

    @Column(name = "rcm_effective_price_from")
    private LocalDate rcmEffectivePriceFrom;

    @Column(name = "rcm_effective_price_to")
    private LocalDate rcmEffectivePriceTo;

    @Column(name = "rcm_created_at")
    private LocalDateTime rcmCreatedAt;

    @Column(name = "rcm_updated_on")
    private LocalDateTime rcmUpdatedOn;

    @Column(name = "rcm_timestamp")
    private LocalDateTime rcmTimestamp;

    public RateCardMaster() {
    }

    public Integer getRcmId() {
        return rcmId;
    }

    public void setRcmId(Integer rcmId) {
        this.rcmId = rcmId;
    }

    public Integer getRcmPersonId() {
        return rcmPersonId;
    }

    public void setRcmPersonId(Integer rcmPersonId) {
        this.rcmPersonId = rcmPersonId;
    }

    public Integer getRcmVendingMachineId() {
        return rcmVendingMachineId;
    }

    public void setRcmVendingMachineId(Integer rcmVendingMachineId) {
        this.rcmVendingMachineId = rcmVendingMachineId;
    }

    public Integer getRcmItemId() {
        return rcmItemId;
    }

    public void setRcmItemId(Integer rcmItemId) {
        this.rcmItemId = rcmItemId;
    }

    public Integer getRcmLocId() {
        return rcmLocId;
    }

    public void setRcmLocId(Integer rcmLocId) {
        this.rcmLocId = rcmLocId;
    }

    public BigDecimal getRcmItemPrice() {
        return rcmItemPrice;
    }

    public void setRcmItemPrice(BigDecimal rcmItemPrice) {
        this.rcmItemPrice = rcmItemPrice;
    }

    public LocalDate getRcmEffectivePriceFrom() {
        return rcmEffectivePriceFrom;
    }

    public void setRcmEffectivePriceFrom(LocalDate rcmEffectivePriceFrom) {
        this.rcmEffectivePriceFrom = rcmEffectivePriceFrom;
    }

    public LocalDate getRcmEffectivePriceTo() {
        return rcmEffectivePriceTo;
    }

    public void setRcmEffectivePriceTo(LocalDate rcmEffectivePriceTo) {
        this.rcmEffectivePriceTo = rcmEffectivePriceTo;
    }

    public LocalDateTime getRcmCreatedAt() {
        return rcmCreatedAt;
    }

    public void setRcmCreatedAt(LocalDateTime rcmCreatedAt) {
        this.rcmCreatedAt = rcmCreatedAt;
    }

    public LocalDateTime getRcmUpdatedOn() {
        return rcmUpdatedOn;
    }

    public void setRcmUpdatedOn(LocalDateTime rcmUpdatedOn) {
        this.rcmUpdatedOn = rcmUpdatedOn;
    }

    public LocalDateTime getRcmTimestamp() {
        return rcmTimestamp;
    }

    public void setRcmTimestamp(LocalDateTime rcmTimestamp) {
        this.rcmTimestamp = rcmTimestamp;
    }
}
