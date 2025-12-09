-- Sample Data for Vending Machine System
-- Run this script to populate the database with test data

-- Insert Sample Products
INSERT INTO tb_products (prd_id, prd_name, prd_description, prd_image_url, prd_category, prd_price, created_at) VALUES
(UUID(), 'Coca Cola', 'Refreshing cola drink', 'https://example.com/coca-cola.jpg', 1, 1.50, NOW()),
(UUID(), 'Pepsi', 'Classic cola beverage', 'https://example.com/pepsi.jpg', 1, 1.45, NOW()),
(UUID(), 'Water Bottle', 'Mineral water 500ml', 'https://example.com/water.jpg', 1, 1.00, NOW()),
(UUID(), 'Chips', 'Potato chips 150g', 'https://example.com/chips.jpg', 2, 2.50, NOW()),
(UUID(), 'Chocolate Bar', 'Milk chocolate 100g', 'https://example.com/chocolate.jpg', 2, 3.00, NOW()),
(UUID(), 'Soda', 'Orange soda 330ml', 'https://example.com/soda.jpg', 1, 1.75, NOW());

-- Insert Sample Vending Machine
INSERT INTO tb_vending_machines (mch_id, mch_secret, mch_location, mch_status, mch_last_restocked, created_at) VALUES
(UUID(), 'test-machine-secret-123', 'Main Lobby', 1, NOW(), NOW());

-- Get the machine ID and product IDs for slot creation
SET @machine_id = (SELECT mch_id FROM tb_vending_machines WHERE mch_secret = 'test-machine-secret-123' LIMIT 1);

-- Insert Machine Slots with products
INSERT INTO tb_machine_slots (slt_id, slt_machine_id, slt_product_id, slt_slot_number, slt_quantity, slt_max_capacity, created_at) VALUES
(UUID(), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Coca Cola' LIMIT 1), 1, 10, 20, NOW()),
(UUID(), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Pepsi' LIMIT 1), 2, 8, 20, NOW()),
(UUID(), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Water Bottle' LIMIT 1), 3, 15, 20, NOW()),
(UUID(), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Chips' LIMIT 1), 4, 12, 15, NOW()),
(UUID(), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Chocolate Bar' LIMIT 1), 5, 6, 10, NOW()),
(UUID(), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Soda' LIMIT 1), 6, 9, 20, NOW());

-- Insert Sample User (for testing)
-- Note: Password is 'password123' hashed with BCrypt
INSERT INTO users_tb (user_id_usr, email_usr, password_hash_usr, full_name_usr, phone_usr, role_usr, created_at) VALUES
(UUID(), 'test@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Test User', '1234567890', 'CUSTOMER', NOW());

-- Insert Code List for statuses
INSERT INTO code_list (cl_id, cl_group, cl_label, cl_status) VALUES
(1, 'MACHINE_STATUS', 'ACTIVE', 'active'),
(2, 'MACHINE_STATUS', 'OFFLINE', 'inactive'),
(3, 'MACHINE_STATUS', 'MAINTENANCE', 'maintenance'),
(1, 'ORDER_STATUS', 'PENDING', 'pending'),
(2, 'ORDER_STATUS', 'COMPLETED', 'completed'),
(3, 'ORDER_STATUS', 'CANCELLED', 'cancelled'),
(1, 'PAYMENT_STATUS', 'PENDING', 'pending'),
(2, 'PAYMENT_STATUS', 'COMPLETED', 'completed'),
(3, 'PAYMENT_STATUS', 'FAILED', 'failed'),
(1, 'DISPENSE_STATUS', 'PENDING', 'pending'),
(2, 'DISPENSE_STATUS', 'SUCCESS', 'success'),
(3, 'DISPENSE_STATUS', 'FAILED', 'failed'),
(1, 'PRODUCT_CATEGORY', 'BEVERAGES', 'beverages'),
(2, 'PRODUCT_CATEGORY', 'SNACKS', 'snacks'),
(3, 'PRODUCT_CATEGORY', 'CANDY', 'candy');

-- Display summary
SELECT 'Sample data insertion completed!' as status;
SELECT COUNT(*) as product_count FROM tb_products;
SELECT COUNT(*) as machine_count FROM tb_vending_machines;
SELECT COUNT(*) as slot_count FROM tb_machine_slots;
SELECT COUNT(*) as user_count FROM users_tb;
