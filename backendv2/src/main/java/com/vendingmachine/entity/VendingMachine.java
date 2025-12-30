package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vending_machines")
public class VendingMachine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mch_id")
    private Integer mchId;

    @Column(name = "mch_serial_number", nullable = false, unique = true, length = 128)
    private String mchSerialNumber;

    @Column(name = "mch_org_id", nullable = false)
    private Integer mchOrgId;

    @Column(name = "mch_status")
    private Integer mchStatus;

    @Column(name = "mch_last_restocked")
    private LocalDateTime mchLastRestocked;

    @Column(name = "mch_last_maintained")
    private LocalDateTime mchLastMaintained;

    @Column(name = "mch_created_at")
    private LocalDateTime mchCreatedAt;

    @Column(name = "mch_updated_on")
    private LocalDateTime mchUpdatedOn;

    @Column(name = "mch_timestamp")
    private LocalDateTime mchTimestamp;

    public VendingMachine() {
    }

    public VendingMachine(String mchSerialNumber, Integer mchOrgId) {
        this.mchSerialNumber = mchSerialNumber;
        this.mchOrgId = mchOrgId;
    }

    public Integer getMchId() {
        return mchId;
    }

    public void setMchId(Integer mchId) {
        this.mchId = mchId;
    }

    public String getMchSerialNumber() {
        return mchSerialNumber;
    }

    public void setMchSerialNumber(String mchSerialNumber) {
        this.mchSerialNumber = mchSerialNumber;
    }

    public Integer getMchOrgId() {
        return mchOrgId;
    }

    public void setMchOrgId(Integer mchOrgId) {
        this.mchOrgId = mchOrgId;
    }

    public Integer getMchStatus() {
        return mchStatus;
    }

    public void setMchStatus(Integer mchStatus) {
        this.mchStatus = mchStatus;
    }

    public LocalDateTime getMchLastRestocked() {
        return mchLastRestocked;
    }

    public void setMchLastRestocked(LocalDateTime mchLastRestocked) {
        this.mchLastRestocked = mchLastRestocked;
    }

    public LocalDateTime getMchLastMaintained() {
        return mchLastMaintained;
    }

    public void setMchLastMaintained(LocalDateTime mchLastMaintained) {
        this.mchLastMaintained = mchLastMaintained;
    }

    public LocalDateTime getMchCreatedAt() {
        return mchCreatedAt;
    }

    public void setMchCreatedAt(LocalDateTime mchCreatedAt) {
        this.mchCreatedAt = mchCreatedAt;
    }

    public LocalDateTime getMchUpdatedOn() {
        return mchUpdatedOn;
    }

    public void setMchUpdatedOn(LocalDateTime mchUpdatedOn) {
        this.mchUpdatedOn = mchUpdatedOn;
    }

    public LocalDateTime getMchTimestamp() {
        return mchTimestamp;
    }

    public void setMchTimestamp(LocalDateTime mchTimestamp) {
        this.mchTimestamp = mchTimestamp;
    }
}
