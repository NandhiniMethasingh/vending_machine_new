package com.vending.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "tb_audit_log")
public class TbAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "audit_id")
    private Integer auditId;

    @Column(name = "audit_login_id")
    private Long auditLoginId;

    @Column(name = "audit_activity")
    private Integer auditActivity;

    @Column(name = "audit_operation")
    private Integer auditOperation;

    @Column(name = "audit_customer_id")
    private String auditCustomerId;

    @Column(name = "audit_person_id")
    private Integer auditPersonId;

    @Column(name = "login_audit_id")
    private Integer loginAuditId;

    @Column(name = "audit_session_id")
    private Integer auditSessionId;

    @Column(name = "audit_org_id")
    private Integer auditOrgId;

    @Column(name = "audit_information")
    private String auditInformation;

    @Column(name = "audit_created_at")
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

    public Long getAuditLoginId() {
        return auditLoginId;
    }

    public void setAuditLoginId(Long auditLoginId) {
        this.auditLoginId = auditLoginId;
    }

    public Integer getAuditActivity() {
        return auditActivity;
    }

    public void setAuditActivity(Integer auditActivity) {
        this.auditActivity = auditActivity;
    }

    public Integer getAuditOperation() {
        return auditOperation;
    }

    public void setAuditOperation(Integer auditOperation) {
        this.auditOperation = auditOperation;
    }

    public String getAuditCustomerId() {
        return auditCustomerId;
    }

    public void setAuditCustomerId(String auditCustomerId) {
        this.auditCustomerId = auditCustomerId;
    }

    public Integer getAuditPersonId() {
        return auditPersonId;
    }

    public void setAuditPersonId(Integer auditPersonId) {
        this.auditPersonId = auditPersonId;
    }

    public Integer getLoginAuditId() {
        return loginAuditId;
    }

    public void setLoginAuditId(Integer loginAuditId) {
        this.loginAuditId = loginAuditId;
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

    public void setAuditCreatedAt(Timestamp auditCreatedAt) {
        this.auditCreatedAt = auditCreatedAt;
    }
}
