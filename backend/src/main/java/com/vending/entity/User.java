package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_user")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;
    
    @Column(name = "user_person_id")
    private Integer userPersonId;
    
    @Column(name = "user_org_id")
    private Integer userOrgId;
    
    @Column(name = "user_name")
    private String userName;
    
    @Column(name = "user_email_id")
    private String userEmailId;
    
    @Column(name = "user_password")
    private String userPassword;
    
    @Column(name = "user_mobile")
    private String userMobile;
    
    @Column(name = "user_status")
    private Integer userStatus;
    
    @Column(name = "user_created_at", updatable = false)
    private LocalDateTime userCreatedAt;
    
    @Column(name = "user_updated_on")
    private LocalDateTime userUpdatedOn;
    
    @Column(name = "user_timestamp")
    private LocalDateTime userTimestamp;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getUserPersonId() {
        return userPersonId;
    }

    public void setUserPersonId(Integer userPersonId) {
        this.userPersonId = userPersonId;
    }

    public Integer getUserOrgId() {
        return userOrgId;
    }

    public void setUserOrgId(Integer userOrgId) {
        this.userOrgId = userOrgId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmailId() {
        return userEmailId;
    }

    public void setUserEmailId(String userEmailId) {
        this.userEmailId = userEmailId;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserMobile() {
        return userMobile;
    }

    public void setUserMobile(String userMobile) {
        this.userMobile = userMobile;
    }

    public Integer getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(Integer userStatus) {
        this.userStatus = userStatus;
    }

    public LocalDateTime getUserCreatedAt() {
        return userCreatedAt;
    }

    public void setUserCreatedAt(LocalDateTime userCreatedAt) {
        this.userCreatedAt = userCreatedAt;
    }

    public LocalDateTime getUserUpdatedOn() {
        return userUpdatedOn;
    }

    public void setUserUpdatedOn(LocalDateTime userUpdatedOn) {
        this.userUpdatedOn = userUpdatedOn;
    }

    public LocalDateTime getUserTimestamp() {
        return userTimestamp;
    }

    public void setUserTimestamp(LocalDateTime userTimestamp) {
        this.userTimestamp = userTimestamp;
    }
    
    // Alias method for consistency with other entities
    public LocalDateTime getCreatedAt() {
        return userCreatedAt;
    }

    @PrePersist
    protected void onCreate() {
        userCreatedAt = LocalDateTime.now();
        userTimestamp = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        userUpdatedOn = LocalDateTime.now();
        userTimestamp = LocalDateTime.now();
    }
}
