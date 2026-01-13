package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_customer_mtr")
public class CustomerMtr {
    
    @Id
    @Column(name = "cus_id")
    private String cusId;
    
    @Column(name = "cus_name")
    private String cusName;
    
    @Column(name = "cus_person_id")
    private Integer cusPersonId;
    
    @Column(name = "cus_email_id")
    private String cusEmailId;
    
    @Column(name = "cus_phone")
    private String cusPhone;
    
    @Column(name = "cus_password")
    private String cusPassword;
    
    @Column(name = "cus_status")
    private Integer cusStatus;
    
    @Column(name = "cus_created_at", updatable = false)
    private LocalDateTime cusCreatedAt;
    
    @Column(name = "cus_updated_on")
    private LocalDateTime cusUpdatedOn;
    
    @Column(name = "cus_timestamp")
    private LocalDateTime cusTimestamp;

    // Getters and Setters
    public String getCusId() { return cusId; }
    public void setCusId(String cusId) { this.cusId = cusId; }
    
    public String getCusName() { return cusName; }
    public void setCusName(String cusName) { this.cusName = cusName; }
    
    public Integer getCusPersonId() { return cusPersonId; }
    public void setCusPersonId(Integer cusPersonId) { this.cusPersonId = cusPersonId; }
    
    public String getCusEmailId() { return cusEmailId; }
    public void setCusEmailId(String cusEmailId) { this.cusEmailId = cusEmailId; }
    
    public String getCusPhone() { return cusPhone; }
    public void setCusPhone(String cusPhone) { this.cusPhone = cusPhone; }
    
    public String getCusPassword() { return cusPassword; }
    public void setCusPassword(String cusPassword) { this.cusPassword = cusPassword; }
    
    public Integer getCusStatus() { return cusStatus; }
    public void setCusStatus(Integer cusStatus) { this.cusStatus = cusStatus; }
    
    public LocalDateTime getCusCreatedAt() { return cusCreatedAt; }
    public void setCusCreatedAt(LocalDateTime cusCreatedAt) { this.cusCreatedAt = cusCreatedAt; }
    
    public LocalDateTime getCusUpdatedOn() { return cusUpdatedOn; }
    public void setCusUpdatedOn(LocalDateTime cusUpdatedOn) { this.cusUpdatedOn = cusUpdatedOn; }
    
    public LocalDateTime getCusTimestamp() { return cusTimestamp; }
    public void setCusTimestamp(LocalDateTime cusTimestamp) { this.cusTimestamp = cusTimestamp; }
}
