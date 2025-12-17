package com.vendingmachine.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tb_machine_slots")
public class MachineSlot {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "slt_id", columnDefinition = "BIGINT")
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slt_machine_id", nullable = false)
    private VendingMachine machine;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slt_product_id")
    private Product product;
    
    @Column(name = "slt_slot_number", nullable = false)
    private Integer slotNumber;
    
    @Column(name = "slt_quantity")
    private Integer quantity = 0;
    
    @Column(name = "slt_max_capacity", nullable = false)
    private Integer maxCapacity;
    
    @Column(name = "slt_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    public MachineSlot() {}
    
    public MachineSlot(VendingMachine machine, Product product, Integer slotNumber, Integer maxCapacity, BigDecimal price) {
        this.machine = machine;
        this.product = product;
        this.slotNumber = slotNumber;
        this.maxCapacity = maxCapacity;
        this.price = price;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
