package com.vending.services;

import com.vending.models.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class DataInitializationService implements CommandLineRunner {

    private final UserService userService;
    private final ProductService productService;
    private final VendingMachineService vendingMachineService;
    private final MachineSlotService machineSlotService;

    public DataInitializationService(UserService userService, ProductService productService, 
                                   VendingMachineService vendingMachineService, MachineSlotService machineSlotService) {
        this.userService = userService;
        this.productService = productService;
        this.vendingMachineService = vendingMachineService;
        this.machineSlotService = machineSlotService;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Only initialize if no data exists
        if (userService.findAll().isEmpty()) {
            initializeTestData();
            System.out.println("Test data initialized successfully!");
        }
    }

    private void initializeTestData() {
        // Create test user
        User testUser = new User();
        testUser.setEmail("test@example.com");
        testUser.setPasswordHash("$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi"); // password123
        testUser.setName("Test User");
        testUser.setPhone("1234567890");
        testUser.setRole("CUSTOMER");
        userService.save(testUser);

        // Create products
        Product coke = createProduct("Coca Cola", "Refreshing cola drink", "https://example.com/coca-cola.jpg", 1, new BigDecimal("1.50"));
        Product pepsi = createProduct("Pepsi", "Classic cola beverage", "https://example.com/pepsi.jpg", 1, new BigDecimal("1.45"));
        Product water = createProduct("Water Bottle", "Mineral water 500ml", "https://example.com/water.jpg", 1, new BigDecimal("1.00"));
        Product chips = createProduct("Chips", "Potato chips 150g", "https://example.com/chips.jpg", 2, new BigDecimal("2.50"));
        Product chocolate = createProduct("Chocolate Bar", "Milk chocolate 100g", "https://example.com/chocolate.jpg", 2, new BigDecimal("3.00"));
        Product soda = createProduct("Soda", "Orange soda 330ml", "https://example.com/soda.jpg", 1, new BigDecimal("1.75"));

        // Create test vending machine
        VendingMachine machine = new VendingMachine();
        machine.setSecret("test-machine-secret-123");
        machine.setLocation("Main Lobby");
        machine.setStatus(1); // ACTIVE
        vendingMachineService.save(machine);

        // Create machine slots with products
        createMachineSlot(machine, coke, 1, 10, 20);
        createMachineSlot(machine, pepsi, 2, 8, 20);
        createMachineSlot(machine, water, 3, 15, 20);
        createMachineSlot(machine, chips, 4, 12, 15);
        createMachineSlot(machine, chocolate, 5, 6, 10);
        createMachineSlot(machine, soda, 6, 9, 20);
    }

    private Product createProduct(String name, String description, String imageUrl, Integer category, BigDecimal price) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setImageUrl(imageUrl);
        product.setCategory(category);
        product.setPrice(price);
        return productService.save(product);
    }

    private void createMachineSlot(VendingMachine machine, Product product, Integer slotNumber, Integer quantity, Integer maxCapacity) {
        MachineSlot slot = new MachineSlot();
        slot.setMachineId(machine.getId());
        slot.setProductId(product.getId());
        slot.setSlotNumber(slotNumber);
        slot.setQuantity(quantity);
        slot.setMaxCapacity(maxCapacity);
        machineSlotService.save(slot);
    }
}
