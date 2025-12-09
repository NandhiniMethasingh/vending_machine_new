package com.vending.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tb_machine_slots")
public class MachineSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "slt_id", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "slt_machine_id", nullable = false, columnDefinition = "BINARY(16)")
    private UUID machineId;

    @Column(name = "slt_product_id", columnDefinition = "BINARY(16)")
    private UUID productId;

    @Column(name = "slt_slot_number", nullable = false)
    private Integer slotNumber;

    @Column(name = "slt_quantity", nullable = false)
    private Integer quantity = 0;

    @Column(name = "slt_max_capacity", nullable = false)
    private Integer maxCapacity = 10;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at")
    private Instant updatedAt;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slt_machine_id", insertable = false, updatable = false)
    private VendingMachine machine;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slt_product_id", insertable = false, updatable = false)
    private Product product;

    // Default constructor for JPA
    public MachineSlot() {
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getMachineId() {
        return machineId;
    }

    public void setMachineId(UUID machineId) {
        this.machineId = machineId;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public Integer getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(Integer slotNumber) {
        this.slotNumber = slotNumber;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(Integer maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public VendingMachine getMachine() {
        return machine;
    }

    public void setMachine(VendingMachine machine) {
        this.machine = machine;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
