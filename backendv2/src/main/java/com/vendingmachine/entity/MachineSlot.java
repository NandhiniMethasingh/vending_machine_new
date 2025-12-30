package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_machine_slots")
public class MachineSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "slt_id")
    private Integer sltId;

    @Column(name = "slt_vending_machine_id", nullable = false)
    private Integer sltVendingMachineId;

    @Column(name = "slt_slot_number", nullable = false)
    private Integer sltSlotNumber;

    @Column(name = "slt_max_capacity")
    private Integer sltMaxCapacity;

    @Column(name = "slt_rotations")
    private Integer sltRotations;

    @Column(name = "slt_item_id")
    private Integer sltItemId;

    @Column(name = "slt_created_at")
    private LocalDateTime sltCreatedAt;

    @Column(name = "slt_updated_on")
    private LocalDateTime sltUpdatedOn;

    @Column(name = "slt_timestamp")
    private LocalDateTime sltTimestamp;

    public MachineSlot() {
    }

    public Integer getSltId() {
        return sltId;
    }

    public void setSltId(Integer sltId) {
        this.sltId = sltId;
    }

    public Integer getSltVendingMachineId() {
        return sltVendingMachineId;
    }

    public void setSltVendingMachineId(Integer sltVendingMachineId) {
        this.sltVendingMachineId = sltVendingMachineId;
    }

    public Integer getSltSlotNumber() {
        return sltSlotNumber;
    }

    public void setSltSlotNumber(Integer sltSlotNumber) {
        this.sltSlotNumber = sltSlotNumber;
    }

    public Integer getSltMaxCapacity() {
        return sltMaxCapacity;
    }

    public void setSltMaxCapacity(Integer sltMaxCapacity) {
        this.sltMaxCapacity = sltMaxCapacity;
    }

    public Integer getSltRotations() {
        return sltRotations;
    }

    public void setSltRotations(Integer sltRotations) {
        this.sltRotations = sltRotations;
    }

    public Integer getSltItemId() {
        return sltItemId;
    }

    public void setSltItemId(Integer sltItemId) {
        this.sltItemId = sltItemId;
    }

    public LocalDateTime getSltCreatedAt() {
        return sltCreatedAt;
    }

    public void setSltCreatedAt(LocalDateTime sltCreatedAt) {
        this.sltCreatedAt = sltCreatedAt;
    }

    public LocalDateTime getSltUpdatedOn() {
        return sltUpdatedOn;
    }

    public void setSltUpdatedOn(LocalDateTime sltUpdatedOn) {
        this.sltUpdatedOn = sltUpdatedOn;
    }

    public LocalDateTime getSltTimestamp() {
        return sltTimestamp;
    }

    public void setSltTimestamp(LocalDateTime sltTimestamp) {
        this.sltTimestamp = sltTimestamp;
    }
}
