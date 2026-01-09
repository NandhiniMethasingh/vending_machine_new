package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vm_location_mapping")
public class VmLocationMapping {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vm_loc_map_id")
    private Integer vmLocMapId;
    
    @Column(name = "vm_loc_vm_mch_id")
    private Integer vmLocVmMchId;
    
    @Column(name = "vm_loc_vm_location_id")
    private Integer vmLocVmLocationId;
    
    @Column(name = "vm_loc_additional_loc_info", length = 255)
    private String vmLocAdditionalLocInfo;
    
    @Column(name = "vm_date_of_installation")
    private LocalDateTime vmDateOfInstallation;
    
    @Column(name = "vm_date_of_removal")
    private LocalDateTime vmDateOfRemoval;
    
    @Column(name = "vm_loc_created_at", updatable = false)
    private LocalDateTime vmLocCreatedAt;
    
    @Column(name = "vm_loc_updated_on")
    private LocalDateTime vmLocUpdatedOn;
    
    @Column(name = "vm_loc_timestamp")
    private LocalDateTime vmLocTimestamp;

    public Integer getVmLocMapId() {
        return vmLocMapId;
    }

    public void setVmLocMapId(Integer vmLocMapId) {
        this.vmLocMapId = vmLocMapId;
    }

    public Integer getVmLocVmMchId() {
        return vmLocVmMchId;
    }

    public void setVmLocVmMchId(Integer vmLocVmMchId) {
        this.vmLocVmMchId = vmLocVmMchId;
    }

    public Integer getVmLocVmLocationId() {
        return vmLocVmLocationId;
    }

    public void setVmLocVmLocationId(Integer vmLocVmLocationId) {
        this.vmLocVmLocationId = vmLocVmLocationId;
    }

    public String getVmLocAdditionalLocInfo() {
        return vmLocAdditionalLocInfo;
    }

    public void setVmLocAdditionalLocInfo(String vmLocAdditionalLocInfo) {
        this.vmLocAdditionalLocInfo = vmLocAdditionalLocInfo;
    }

    public LocalDateTime getVmDateOfInstallation() {
        return vmDateOfInstallation;
    }

    public void setVmDateOfInstallation(LocalDateTime vmDateOfInstallation) {
        this.vmDateOfInstallation = vmDateOfInstallation;
    }

    public LocalDateTime getVmDateOfRemoval() {
        return vmDateOfRemoval;
    }

    public void setVmDateOfRemoval(LocalDateTime vmDateOfRemoval) {
        this.vmDateOfRemoval = vmDateOfRemoval;
    }

    public LocalDateTime getVmLocCreatedAt() {
        return vmLocCreatedAt;
    }

    public void setVmLocCreatedAt(LocalDateTime vmLocCreatedAt) {
        this.vmLocCreatedAt = vmLocCreatedAt;
    }

    public LocalDateTime getVmLocUpdatedOn() {
        return vmLocUpdatedOn;
    }

    public void setVmLocUpdatedOn(LocalDateTime vmLocUpdatedOn) {
        this.vmLocUpdatedOn = vmLocUpdatedOn;
    }

    public LocalDateTime getVmLocTimestamp() {
        return vmLocTimestamp;
    }

    public void setVmLocTimestamp(LocalDateTime vmLocTimestamp) {
        this.vmLocTimestamp = vmLocTimestamp;
    }

    @PrePersist
    protected void onCreate() {
        vmLocCreatedAt = LocalDateTime.now();
        vmLocTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        vmLocUpdatedOn = LocalDateTime.now();
        vmLocTimestamp = LocalDateTime.now();
    }
}
