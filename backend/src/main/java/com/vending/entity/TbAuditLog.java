package com.vending.entity;



import jakarta.persistence.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_audit_log")
public class TbAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "audit_id")
    private Integer auditId;

    @Column(name = "audit_activity", nullable = false)
    private Integer auditActivity;

    @Column(name = "audit_status", nullable = false)
    private Integer auditStatus; // FK → tb_code_list.cl_id (SUCCESS / FAILURE)

    @Column(name = "audit_customer_id")
    private String auditCustomerId;

    @Column(name = "audit_user_id")
    private Integer auditUserId;

    @Column(name = "audit_cookie_id")
    private Long auditCookieId;

    @Column(name = "audit_session_id")
    private Integer auditSessionId;

    @Column(name = "audit_org_id", nullable = false)
    private Integer auditOrgId;

    @Column(name = "audit_information")
    private String auditInformation;

    @Column(name = "audit_created_at", insertable = false, updatable = false)
    private Timestamp auditCreatedAt;

    /* =====================
       Getters and Setters
       ===================== */

    public Integer getAuditId() {
        return auditId;
    }

    public void setAuditId(Integer auditId) {
        this.auditId = auditId;
    }

    public Integer getAuditActivity() {
        return auditActivity;
    }

    public void setAuditActivity(Integer auditActivity) {
        this.auditActivity = auditActivity;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getAuditCustomerId() {
        return auditCustomerId;
    }

    public void setAuditCustomerId(String auditCustomerId) {
        this.auditCustomerId = auditCustomerId;
    }

    public Integer getAuditUserId() {
        return auditUserId;
    }

    public void setAuditUserId(Integer auditUserId) {
        this.auditUserId = auditUserId;
    }

    public Long getAuditCookieId() {
        return auditCookieId;
    }

    public void setAuditCookieId(Long auditCookieId) {
        this.auditCookieId = auditCookieId;
    }

    public Integer getAuditSessionId() {
        return auditSessionId;
    }

    public void setAuditSessionId(Integer auditSessionId) {
        this.auditSessionId = auditSessionId;
    }

    public Integer getAuditOrgId() {
        return auditOrgId;
    }

    public void setAuditOrgId(Integer auditOrgId) {
        this.auditOrgId = auditOrgId;
    }

    public String getAuditInformation() {
        return auditInformation;
    }

    public void setAuditInformation(String auditInformation) {
        this.auditInformation = auditInformation;
    }

    public Timestamp getAuditCreatedAt() {
        return auditCreatedAt;
    }

    public Timestamp setAuditCreatedAt(LocalDateTime auditCreatedAt) {
        
        return this.auditCreatedAt;
    }


}
