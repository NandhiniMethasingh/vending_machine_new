package com.vending.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tb_dispense_logs")
public class DispenseLog {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "dsp_id", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "dsp_order_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID orderId;

    @Column(name = "dsp_slot_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID slotId;

    @Column(name = "dsp_machine_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID machineId;

    @Column(name = "dsp_quantity", nullable = false)
    private Integer quantity;

    @Column(name = "dsp_status", nullable = false)
    private Integer status = 1; // Default to PENDING

    @Column(name = "dsp_timestamp", nullable = false)
    private Instant timestamp = Instant.now();

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dsp_order_id", insertable = false, updatable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dsp_slot_id", insertable = false, updatable = false)
    private MachineSlot slot;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dsp_machine_id", insertable = false, updatable = false)
    private VendingMachine machine;

    // Default constructor for JPA
    public DispenseLog() {
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public void setSlotId(UUID slotId) {
        this.slotId = slotId;
    }

    public UUID getMachineId() {
        return machineId;
    }

    public void setMachineId(UUID machineId) {
        this.machineId = machineId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public MachineSlot getSlot() {
        return slot;
    }

    public void setSlot(MachineSlot slot) {
        this.slot = slot;
    }

    public VendingMachine getMachine() {
        return machine;
    }

    public void setMachine(VendingMachine machine) {
        this.machine = machine;
    }
}
