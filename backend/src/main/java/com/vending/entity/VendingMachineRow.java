package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vending_machine_row")
public class VendingMachineRow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vm_row_id")
    private Integer vmRowId;

    @Column(name = "vm_row_vm_mch_id")
    private Integer vmRowVmMchId;

    @Column(name = "vm_row_number")
    private Integer vmRowNumber;

   
    @Column(name = "vm_row_max_capacity")
    private Integer vmRowMaxCapacity;

    @Column(name = "vm_row_status")
    private Integer vmRowStatus;

    @Column(name = "vm_row_created_at", updatable = false)
    private LocalDateTime vmRowCreatedAt;

    @Column(name = "vm_row_updated_on")
    private LocalDateTime vmRowUpdatedOn;

    @Column(name = "vm_row_timestamp")
    private LocalDateTime vmRowTimestamp;

    public Integer getVmRowId() {
        return vmRowId;
    }

    public void setVmRowId(Integer vmRowId) {
        this.vmRowId = vmRowId;
    }

    public Integer getVmRowVmMchId() {
        return vmRowVmMchId;
    }

    public void setVmRowVmMchId(Integer vmRowVmMchId) {
        this.vmRowVmMchId = vmRowVmMchId;
    }

    public Integer getVmRowNumber() {
        return vmRowNumber;
    }

    public void setVmRowNumber(Integer vmRowNumber) {
        this.vmRowNumber = vmRowNumber;
    }

    public Integer getVmRowMaxCapacity() {
        return vmRowMaxCapacity;
    }

    public void setVmRowMaxCapacity(Integer vmRowMaxCapacity) {
        this.vmRowMaxCapacity = vmRowMaxCapacity;
    }

    public Integer getVmRowStatus() {
        return vmRowStatus;
    }

    public void setVmRowStatus(Integer vmRowStatus) {
        this.vmRowStatus = vmRowStatus;
    }

    public LocalDateTime getVmRowCreatedAt() {
        return vmRowCreatedAt;
    }

    public void setVmRowCreatedAt(LocalDateTime vmRowCreatedAt) {
        this.vmRowCreatedAt = vmRowCreatedAt;
    }

    public LocalDateTime getVmRowUpdatedOn() {
        return vmRowUpdatedOn;
    }

    public void setVmRowUpdatedOn(LocalDateTime vmRowUpdatedOn) {
        this.vmRowUpdatedOn = vmRowUpdatedOn;
    }

    public LocalDateTime getVmRowTimestamp() {
        return vmRowTimestamp;
    }

    public void setVmRowTimestamp(LocalDateTime vmRowTimestamp) {
        this.vmRowTimestamp = vmRowTimestamp;
    }

    @PrePersist
    protected void onCreate() {
        vmRowCreatedAt = LocalDateTime.now();
        vmRowTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        vmRowUpdatedOn = LocalDateTime.now();
        vmRowTimestamp = LocalDateTime.now();
    }
}