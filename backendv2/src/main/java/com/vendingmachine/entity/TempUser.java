package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_temp_users")
public class TempUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "temp_id")
    private Long tempId;

    @Column(name = "temp_session_id", nullable = false, unique = true, length = 64)
    private String tempSessionId;

    @Column(name = "temp_name", nullable = false, length = 100)
    private String tempName;

    @Column(name = "temp_email", length = 255)
    private String tempEmail;

    @Column(name = "temp_mobile", length = 10)
    private String tempMobile;

    @Column(name = "temp_device_id", length = 64)
    private String tempDeviceId;

    @Column(name = "temp_created_at", nullable = false)
    private LocalDateTime tempCreatedAt;

    public TempUser() {
        this.tempCreatedAt = LocalDateTime.now();
    }

    public TempUser(String tempSessionId, String tempName, String tempEmail, String tempMobile, String tempDeviceId) {
        this();
        this.tempSessionId = tempSessionId;
        this.tempName = tempName;
        this.tempEmail = tempEmail;
        this.tempMobile = tempMobile;
        this.tempDeviceId = tempDeviceId;
    }

    public Long getTempId() {
        return tempId;
    }

    public void setTempId(Long tempId) {
        this.tempId = tempId;
    }

    public String getTempSessionId() {
        return tempSessionId;
    }

    public void setTempSessionId(String tempSessionId) {
        this.tempSessionId = tempSessionId;
    }

    public String getTempName() {
        return tempName;
    }

    public void setTempName(String tempName) {
        this.tempName = tempName;
    }

    public String getTempEmail() {
        return tempEmail;
    }

    public void setTempEmail(String tempEmail) {
        this.tempEmail = tempEmail;
    }

    public String getTempMobile() {
        return tempMobile;
    }

    public void setTempMobile(String tempMobile) {
        this.tempMobile = tempMobile;
    }

    public String getTempDeviceId() {
        return tempDeviceId;
    }

    public void setTempDeviceId(String tempDeviceId) {
        this.tempDeviceId = tempDeviceId;
    }

    public LocalDateTime getTempCreatedAt() {
        return tempCreatedAt;
    }

    public void setTempCreatedAt(LocalDateTime tempCreatedAt) {
        this.tempCreatedAt = tempCreatedAt;
    }
}
