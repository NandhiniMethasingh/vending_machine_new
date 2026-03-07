package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vm_row_item")
public class VmRowItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vmi_id")
    private Integer vmiId;
    
    @Column(name = "vmi_vm_mch_id")
    private Integer vmiVmMchId;
    
    @Column(name = "vmi_row_id")
    private Integer vmiRowId;
    
    @Column(name = "vmi_item_id")
    private Integer vmiItemId;
    
    @Column(name = "vmi_status")
    private Integer vmiStatus;
    
    @Column(name = "vmi_created_at", updatable = false)
    private LocalDateTime vmiCreatedAt;
    
    @Column(name = "vmi_updated_on")
    private LocalDateTime vmiUpdatedOn;
    
    @Column(name = "vmi_timestamp")
    private LocalDateTime vmiTimestamp;

    public Integer getVmiId() {
        return vmiId;
    }

    public void setVmiId(Integer vmiId) {
        this.vmiId = vmiId;
    }

    public Integer getVmiVmMchId() {
        return vmiVmMchId;
    }

    public void setVmiVmMchId(Integer vmiVmMchId) {
        this.vmiVmMchId = vmiVmMchId;
    }

    public Integer getVmiRowId() {
        return vmiRowId;
    }

    public void setVmiRowId(Integer vmiRowId) {
        this.vmiRowId = vmiRowId;
    }

    public Integer getVmiItemId() {
        return vmiItemId;
    }

    public void setVmiItemId(Integer vmiItemId) {
        this.vmiItemId = vmiItemId;
    }

    public Integer getVmiStatus() {
        return vmiStatus;
    }

    public void setVmiStatus(Integer vmiStatus) {
        this.vmiStatus = vmiStatus;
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

    @PrePersist
    protected void onCreate() {
        vmiCreatedAt = LocalDateTime.now();
        vmiTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        vmiUpdatedOn = LocalDateTime.now();
        vmiTimestamp = LocalDateTime.now();
    }

    // public int getQuantity() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'getQuantity'");
    // }

    // public void setQuantity(int newQty) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'setQuantity'");
    // }
}
