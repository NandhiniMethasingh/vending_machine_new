package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vm_inventory_master")
public class VMInventoryMaster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vmi_id")
    private Integer vmiId;

    @Column(name = "vmi_slt_id", nullable = false)
    private Integer vmiSltId;

    @Column(name = "vmi_slt_quantity", nullable = false)
    private Integer vmiSltQuantity;

    @Column(name = "vmi_vending_machine_id", nullable = false)
    private Integer vmiVendingMachineId;

    @Column(name = "vmi_last_vending_date")
    private LocalDateTime vmiLastVendingDate;

    @Column(name = "vmi_last_loading_date")
    private LocalDateTime vmiLastLoadingDate;

    @Column(name = "vmi_last_dispense_date")
    private LocalDateTime vmiLastDispenseDate;

    @Column(name = "vmi_created_at")
    private LocalDateTime vmiCreatedAt;

    @Column(name = "vmi_updated_on")
    private LocalDateTime vmiUpdatedOn;

    @Column(name = "vmi_timestamp")
    private LocalDateTime vmiTimestamp;

    public VMInventoryMaster() {
    }

    public Integer getVmiId() {
        return vmiId;
    }

    public void setVmiId(Integer vmiId) {
        this.vmiId = vmiId;
    }

    public Integer getVmiSltId() {
        return vmiSltId;
    }

    public void setVmiSltId(Integer vmiSltId) {
        this.vmiSltId = vmiSltId;
    }

    public Integer getVmiSltQuantity() {
        return vmiSltQuantity;
    }

    public void setVmiSltQuantity(Integer vmiSltQuantity) {
        this.vmiSltQuantity = vmiSltQuantity;
    }

    public Integer getVmiVendingMachineId() {
        return vmiVendingMachineId;
    }

    public void setVmiVendingMachineId(Integer vmiVendingMachineId) {
        this.vmiVendingMachineId = vmiVendingMachineId;
    }

    public LocalDateTime getVmiLastVendingDate() {
        return vmiLastVendingDate;
    }

    public void setVmiLastVendingDate(LocalDateTime vmiLastVendingDate) {
        this.vmiLastVendingDate = vmiLastVendingDate;
    }

    public LocalDateTime getVmiLastLoadingDate() {
        return vmiLastLoadingDate;
    }

    public void setVmiLastLoadingDate(LocalDateTime vmiLastLoadingDate) {
        this.vmiLastLoadingDate = vmiLastLoadingDate;
    }

    public LocalDateTime getVmiLastDispenseDate() {
        return vmiLastDispenseDate;
    }

    public void setVmiLastDispenseDate(LocalDateTime vmiLastDispenseDate) {
        this.vmiLastDispenseDate = vmiLastDispenseDate;
    }

    public LocalDateTime getVmiCreatedAt() {
        return vmiCreatedAt;
    }

    public void setVmiCreatedAt(LocalDateTime vmiCreatedAt) {
        this.vmiCreatedAt = vmiCreatedAt;
    }

    public LocalDateTime getVmiUpdatedOn() {
        return vmiUpdatedOn;
    }

    public void setVmiUpdatedOn(LocalDateTime vmiUpdatedOn) {
        this.vmiUpdatedOn = vmiUpdatedOn;
    }

    public LocalDateTime getVmiTimestamp() {
        return vmiTimestamp;
    }

    public void setVmiTimestamp(LocalDateTime vmiTimestamp) {
        this.vmiTimestamp = vmiTimestamp;
    }
}
