package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_vending_machines")
public class VendingMachine {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mch_id", columnDefinition = "BIGINT")
    private Long id;
    
    @Column(name = "mch_scrt", nullable = false, unique = true, length = 6)
    private String secretCode;
    
    @Column(name = "mch_location", nullable = false)
    private String location;
    
    @Column(name = "mch_qr_image_url", length = 500)
    private String qrImageUrl;
    
    @Column(name = "mch_status")
    private Integer status;
    
    @Column(name = "mch_last_restocked")
    private LocalDateTime lastRestocked;
    
    @Column(name = "mch_last_maintained")
    private LocalDateTime lastMaintained;
    
    public VendingMachine() {}
    
    public VendingMachine(String secretCode, String location) {
        this.secretCode = secretCode;
        this.location = location;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getSecretCode() {
        return secretCode;
    }
    
    public void setSecretCode(String secretCode) {
        this.secretCode = secretCode;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getQrImageUrl() {
        return qrImageUrl;
    }
    
    public void setQrImageUrl(String qrImageUrl) {
        this.qrImageUrl = qrImageUrl;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public LocalDateTime getLastRestocked() {
        return lastRestocked;
    }
    
    public void setLastRestocked(LocalDateTime lastRestocked) {
        this.lastRestocked = lastRestocked;
    }
    
    public LocalDateTime getLastMaintained() {
        return lastMaintained;
    }
    
    public void setLastMaintained(LocalDateTime lastMaintained) {
        this.lastMaintained = lastMaintained;
    }
}
