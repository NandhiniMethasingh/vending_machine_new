package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_temp_users")
public class TempUser {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "temp_id")
    private Long id;
    
    @Column(name = "temp_session_id", nullable = false, unique = true, length = 64)
    private String sessionId;
    
    @Column(name = "temp_name", nullable = false)
    private String name;
    
    @Column(name = "temp_email")
    private String email;
    
    @Column(name = "temp_mobile", length = 10)
    private String mobile;
    
    @Column(name = "temp_device_id", length = 64)
    private String deviceId;
    
    @Column(name = "temp_created_at", nullable = false)
    private LocalDateTime createdAt;
    
    public TempUser() {}
    
    public TempUser(String sessionId, String name, String email, String mobile, String deviceId) {
        this.sessionId = sessionId;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.deviceId = deviceId;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
