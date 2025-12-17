package com.vendingmachine.config;

import com.vendingmachine.entity.Product;
import com.vendingmachine.entity.VendingMachine;
import com.vendingmachine.entity.MachineSlot;
import com.vendingmachine.repository.VendingMachineRepository;
import com.vendingmachine.repository.MachineSlotRepository;
import com.vendingmachine.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Component
public class DataInitializer {

    private final VendingMachineRepository vendingMachineRepository;
    private final ProductRepository productRepository;
    private final MachineSlotRepository machineSlotRepository;

    public DataInitializer(VendingMachineRepository vendingMachineRepository,
                          ProductRepository productRepository,
                          MachineSlotRepository machineSlotRepository) {
        this.vendingMachineRepository = vendingMachineRepository;
        this.productRepository = productRepository;
        this.machineSlotRepository = machineSlotRepository;
    }

    // @PostConstruct - Temporarily disabled to avoid foreign key constraint issues
    @Transactional
    public void init() {
        // Only initialize if no machines exist
        if (vendingMachineRepository.count() == 0) {
            // Create a vending machine
            VendingMachine machine = new VendingMachine();
            machine.setSecretCode("ABC123");
            machine.setLocation("Lobby - First Floor");
            machine.setStatus(1); // Assuming 1 means active
            vendingMachineRepository.save(machine);

            // Create some products
            Product product1 = new Product("Soda", "Refreshing carbonated drink", "/images/soda.jpg");
            Product product2 = new Product("Chips", "Crunchy potato chips", "/images/chips.jpg");
            Product product3 = new Product("Chocolate Bar", "Milk chocolate bar", "/images/chocolate.jpg");
            
            productRepository.save(product1);
            productRepository.save(product2);
            productRepository.save(product3);

            // Create machine slots
            createMachineSlot(machine, product1, 1, 10, new BigDecimal("1.50"));
            createMachineSlot(machine, product2, 2, 15, new BigDecimal("1.00"));
            createMachineSlot(machine, product3, 3, 20, new BigDecimal("1.25"));
        }
    }

    private void createMachineSlot(VendingMachine machine, Product product, int slotNumber, int quantity, BigDecimal price) {
        MachineSlot slot = new MachineSlot();
        slot.setMachine(machine);
        slot.setProduct(product);
        slot.setSlotNumber(slotNumber);
        slot.setQuantity(quantity);
        slot.setMaxCapacity(20);
        slot.setPrice(price);
        machineSlotRepository.save(slot);
    }
}
