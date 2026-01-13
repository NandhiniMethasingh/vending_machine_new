package com.vending.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_person_mtr")
public class PersonMtr {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer personId;
    
    @Column(name = "person_type")
    private Integer personType;
    
    @Column(name = "person_title")
    private Integer personTitle;
    
    @Column(name = "person_fname")
    private String personFname;
    
    @Column(name = "person_mname")
    private String personMname;
    
    @Column(name = "person_lname")
    private String personLname;
    
    @Column(name = "person_uid")
    private String personUid;
    
    @Column(name = "person_status")
    private Integer personStatus;
    
    @Column(name = "person_location")
    private Integer personLocation;
    
    @Column(name = "person_company")
    private Integer personCompany;
    
    @Column(name = "person_org_id")
    private Integer personOrgId;
    
    @Column(name = "person_department_id")
    private Integer personDepartmentId;
    
    @Column(name = "person_created_at", updatable = false)
    private LocalDateTime personCreatedAt;
    
    @Column(name = "person_updated_on")
    private LocalDateTime personUpdatedOn;
    
    @Column(name = "person_timestamp")
    private LocalDateTime personTimestamp;

    // Getters and Setters
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }
    
    public Integer getPersonType() { return personType; }
    public void setPersonType(Integer personType) { this.personType = personType; }
    
    public Integer getPersonTitle() { return personTitle; }
    public void setPersonTitle(Integer personTitle) { this.personTitle = personTitle; }
    
    public String getPersonFname() { return personFname; }
    public void setPersonFname(String personFname) { this.personFname = personFname; }
    
    public String getPersonMname() { return personMname; }
    public void setPersonMname(String personMname) { this.personMname = personMname; }
    
    public String getPersonLname() { return personLname; }
    public void setPersonLname(String personLname) { this.personLname = personLname; }
    
    public String getPersonUid() { return personUid; }
    public void setPersonUid(String personUid) { this.personUid = personUid; }
    
    public Integer getPersonStatus() { return personStatus; }
    public void setPersonStatus(Integer personStatus) { this.personStatus = personStatus; }
    
    public Integer getPersonLocation() { return personLocation; }
    public void setPersonLocation(Integer personLocation) { this.personLocation = personLocation; }
    
    public Integer getPersonCompany() { return personCompany; }
    public void setPersonCompany(Integer personCompany) { this.personCompany = personCompany; }
    
    public Integer getPersonOrgId() { return personOrgId; }
    public void setPersonOrgId(Integer personOrgId) { this.personOrgId = personOrgId; }
    
    public Integer getPersonDepartmentId() { return personDepartmentId; }
    public void setPersonDepartmentId(Integer personDepartmentId) { this.personDepartmentId = personDepartmentId; }
    
    public LocalDateTime getPersonCreatedAt() { return personCreatedAt; }
    public void setPersonCreatedAt(LocalDateTime personCreatedAt) { this.personCreatedAt = personCreatedAt; }
    
    public LocalDateTime getPersonUpdatedOn() { return personUpdatedOn; }
    public void setPersonUpdatedOn(LocalDateTime personUpdatedOn) { this.personUpdatedOn = personUpdatedOn; }
    
    public LocalDateTime getPersonTimestamp() { return personTimestamp; }
    public void setPersonTimestamp(LocalDateTime personTimestamp) { this.personTimestamp = personTimestamp; }
}
