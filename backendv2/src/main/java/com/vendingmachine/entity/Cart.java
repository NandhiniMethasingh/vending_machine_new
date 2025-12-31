package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_cart")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "crt_id")
    private Integer crtId;

    @Column(name = "crt_session_id", nullable = false, length = 64)
    private String crtSessionId;

    @Column(name = "crt_user_id")
    @Basic(fetch = FetchType.LAZY)
    private Integer crtUserId = 0;

    @Column(name = "crt_machine_id", nullable = false)
    private Integer crtMachineId;

    @Column(name = "crt_total_pieces")
    private Integer crtTotalPieces;

    @Column(name = "crt_total_amount", precision = 10, scale = 2)
    private BigDecimal crtTotalAmount;

    @Column(name = "crt_status")
    private Integer crtStatus;

    @Column(name = "crt_created_at")
    private LocalDateTime crtCreatedAt;

    @Column(name = "crt_updated_on")
    private LocalDateTime crtUpdatedOn;

    @Column(name = "crt_timestamp")
    private LocalDateTime crtTimestamp;

    public Cart() {
        this.crtTotalPieces = 0;
        this.crtTotalAmount = BigDecimal.ZERO;
        this.crtUserId = 0; // Set default value
        this.crtCreatedAt = LocalDateTime.now();
    }

    public Cart(String crtSessionId, Integer crtMachineId) {
        this();
        this.crtSessionId = crtSessionId;
        this.crtMachineId = crtMachineId;
    }

    public Integer getCrtId() {
        return crtId;
    }

    public void setCrtId(Integer crtId) {
        this.crtId = crtId;
    }

    public String getCrtSessionId() {
        return crtSessionId;
    }

    public void setCrtSessionId(String crtSessionId) {
        this.crtSessionId = crtSessionId;
    }

    public Integer getCrtUserId() {
        return crtUserId;
    }

    public void setCrtUserId(Integer crtUserId) {
        this.crtUserId = crtUserId;
    }

    public Integer getCrtMachineId() {
        return crtMachineId;
    }

    public void setCrtMachineId(Integer crtMachineId) {
        this.crtMachineId = crtMachineId;
    }

    public Integer getCrtTotalPieces() {
        return crtTotalPieces;
    }

    public void setCrtTotalPieces(Integer crtTotalPieces) {
        this.crtTotalPieces = crtTotalPieces;
    }

    public BigDecimal getCrtTotalAmount() {
        return crtTotalAmount;
    }

    public void setCrtTotalAmount(BigDecimal crtTotalAmount) {
        this.crtTotalAmount = crtTotalAmount;
    }

    public Integer getCrtStatus() {
        return crtStatus;
    }

    public void setCrtStatus(Integer crtStatus) {
        this.crtStatus = crtStatus;
    }

    public LocalDateTime getCrtCreatedAt() {
        return crtCreatedAt;
    }

    public void setCrtCreatedAt(LocalDateTime crtCreatedAt) {
        this.crtCreatedAt = crtCreatedAt;
    }

    public LocalDateTime getCrtUpdatedOn() {
        return crtUpdatedOn;
    }

    public void setCrtUpdatedOn(LocalDateTime crtUpdatedOn) {
        this.crtUpdatedOn = crtUpdatedOn;
    }

    public LocalDateTime getCrtTimestamp() {
        return crtTimestamp;
    }

    public void setCrtTimestamp(LocalDateTime crtTimestamp) {
        this.crtTimestamp = crtTimestamp;
    }
}
