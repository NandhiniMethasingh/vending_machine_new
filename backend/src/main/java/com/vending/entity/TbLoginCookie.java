package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_login_cookie")
public class TbLoginCookie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "login_id")
    private Long loginId;

    @Column(name = "login_customer_id")
    private String loginCustomerId;

    @Column(name = "login_audit_id")
    private Integer loginAuditId;

    @Column(name = "login_attempt_count")
    private Integer loginAttemptCount;

    @Column(name = "login_last_login_status")
    private Integer loginLastLoginStatus;

    @Column(name = "login_last_login_at")
    private LocalDateTime loginLastLoginAt;

    @Column(name = "login_org_id")
    private Integer loginOrgId;

    @Column(name = "login_cookie_created_at")
    private LocalDateTime loginCookieCreatedAt;

    @Column(name = "login_cookie_updated_at")
    private LocalDateTime loginCookieUpdatedAt;

    /* =====================
       Getters and Setters
       ===================== */

    public Long getLoginId() {
        return loginId;
    }

    public void setLoginId(Long loginId) {
        this.loginId = loginId;
    }

    public String getLoginCustomerId() {
        return loginCustomerId;
    }

    public void setLoginCustomerId(String loginCustomerId) {
        this.loginCustomerId = loginCustomerId;
    }

    public Integer getLoginAuditId() {
        return loginAuditId;
    }

    public void setLoginAuditId(Integer loginAuditId) {
        this.loginAuditId = loginAuditId;
    }

    public Integer getLoginAttemptCount() {
        return loginAttemptCount;
    }

    public void setLoginAttemptCount(Integer loginAttemptCount) {
        this.loginAttemptCount = loginAttemptCount;
    }

    public Integer getLoginLastLoginStatus() {
        return loginLastLoginStatus;
    }

    public void setLoginLastLoginStatus(Integer loginLastLoginStatus) {
        this.loginLastLoginStatus = loginLastLoginStatus;
    }

    public LocalDateTime getLoginLastLoginAt() {
        return loginLastLoginAt;
    }

    public void setLoginLastLoginAt(LocalDateTime loginLastLoginAt) {
        this.loginLastLoginAt = loginLastLoginAt;
    }

    public Integer getLoginOrgId() {
        return loginOrgId;
    }

    public void setLoginOrgId(Integer loginOrgId) {
        this.loginOrgId = loginOrgId;
    }

    public LocalDateTime getLoginCookieCreatedAt() {
        return loginCookieCreatedAt;
    }

    public void setLoginCookieCreatedAt(LocalDateTime loginCookieCreatedAt) {
        this.loginCookieCreatedAt = loginCookieCreatedAt;
    }

    public LocalDateTime getLoginCookieUpdatedAt() {
        return loginCookieUpdatedAt;
    }

    public void setLoginCookieUpdatedAt(LocalDateTime loginCookieUpdatedAt) {
        this.loginCookieUpdatedAt = loginCookieUpdatedAt;
    }
}
