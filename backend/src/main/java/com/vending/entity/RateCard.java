package com.vending.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_rate_card_mtr")
public class RateCard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rcm_id")
    private Integer rcmId;
    
    @Column(name = "rcm_person_id")
    private Integer rcmPersonId;
    
    @Column(name = "rcm_item_id")
    private Integer rcmItemId;
    
    @Column(name = "rcm_vm_location_id")
    private Integer rcmVmLocationId;
    
    @Column(name = "rcm_item_price", precision = 10, scale = 2)
    private BigDecimal rcmItemPrice;
    
    @Column(name = "rcm_effective_date_from")
    private LocalDate rcmEffectiveDateFrom;
    
    @Column(name = "rcm_effective_date_to")
    private LocalDate rcmEffectiveDateTo;
    
    @Column(name = "rcm_status")
    private Integer rcmStatus;
    
    @Column(name = "rcm_created_at", updatable = false)
    private LocalDateTime rcmCreatedAt;
    
    @Column(name = "rcm_updated_on")
    private LocalDateTime rcmUpdatedOn;
    
    @Column(name = "rcm_timestamp")
    private LocalDateTime rcmTimestamp;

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

    public Integer getRcmItemId() {
        return rcmItemId;
    }

    public void setRcmItemId(Integer rcmItemId) {
        this.rcmItemId = rcmItemId;
    }

    public Integer getRcmVmLocationId() {
        return rcmVmLocationId;
    }

    public void setRcmVmLocationId(Integer rcmVmLocationId) {
        this.rcmVmLocationId = rcmVmLocationId;
    }

    public BigDecimal getRcmItemPrice() {
        return rcmItemPrice;
    }

    public void setRcmItemPrice(BigDecimal rcmItemPrice) {
        this.rcmItemPrice = rcmItemPrice;
    }

    public LocalDate getRcmEffectiveDateFrom() {
        return rcmEffectiveDateFrom;
    }

    public void setRcmEffectiveDateFrom(LocalDate rcmEffectiveDateFrom) {
        this.rcmEffectiveDateFrom = rcmEffectiveDateFrom;
    }

    public LocalDate getRcmEffectiveDateTo() {
        return rcmEffectiveDateTo;
    }

    public void setRcmEffectiveDateTo(LocalDate rcmEffectiveDateTo) {
        this.rcmEffectiveDateTo = rcmEffectiveDateTo;
    }

    public Integer getRcmStatus() {
        return rcmStatus;
    }

    public void setRcmStatus(Integer rcmStatus) {
        this.rcmStatus = rcmStatus;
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

    @PrePersist
    protected void onCreate() {
        rcmCreatedAt = LocalDateTime.now();
        rcmTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        rcmUpdatedOn = LocalDateTime.now();
        rcmTimestamp = LocalDateTime.now();
    }
}
