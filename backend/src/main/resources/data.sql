--This is not updated Data file


-- Sample Data for Vending Machine System
-- Run this script to populate the database with test data

-- Insert Sample Products
INSERT INTO tb_products (prd_id, prd_name, prd_description, prd_image_url, prd_category, prd_price, created_at) VALUES
(UNHEX(REPLACE(UUID(),'-','')), 'Coca Cola', 'Refreshing cola drink', 'https://example.com/coca-cola.jpg', 1, 1.50, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), 'Pepsi', 'Classic cola beverage', 'https://example.com/pepsi.jpg', 1, 1.45, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), 'Water Bottle', 'Mineral water 500ml', 'https://example.com/water.jpg', 1, 1.00, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), 'Chips', 'Potato chips 150g', 'https://example.com/chips.jpg', 2, 2.50, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), 'Chocolate Bar', 'Milk chocolate 100g', 'https://example.com/chocolate.jpg', 2, 3.00, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), 'Soda', 'Orange soda 330ml', 'https://example.com/soda.jpg', 1, 1.75, NOW());

-- Clean existing sample data
DELETE FROM tb_machine_slots;
DELETE FROM tb_vending_machines WHERE mch_secret='test-machine-secret-123';

-- Insert Sample Vending Machine
INSERT IGNORE INTO tb_vending_machines (mch_id, mch_secret, mch_location, mch_status, mch_last_restocked, created_at) VALUES
(UNHEX(REPLACE(UUID(),'-','')), 'test-machine-secret-123', 'Main Lobby', 1, NOW(), NOW());

-- Get the machine ID and product IDs for slot creation
SET @machine_id = (SELECT mch_id FROM tb_vending_machines WHERE mch_secret = 'test-machine-secret-123' LIMIT 1);

-- Insert Machine Slots with products
INSERT INTO tb_machine_slots (slt_id, slt_machine_id, slt_product_id, slt_slot_number, slt_quantity, slt_max_capacity, created_at) VALUES
(UNHEX(REPLACE(UUID(),'-','')), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Coca Cola' LIMIT 1), 1, 10, 20, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Pepsi' LIMIT 1), 2, 8, 20, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Water Bottle' LIMIT 1), 3, 15, 20, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Chips' LIMIT 1), 4, 12, 15, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Chocolate Bar' LIMIT 1), 5, 6, 10, NOW()),
(UNHEX(REPLACE(UUID(),'-','')), @machine_id, (SELECT prd_id FROM tb_products WHERE prd_name = 'Soda' LIMIT 1), 6, 9, 20, NOW());

-- Insert Sample User (for testing)
-- Insert Sample User (password = 'password123')
INSERT IGNORE INTO users_tb (user_id_usr, email_usr, password_hash_usr, full_name_usr, phone_usr, role_usr, created_at_usr) VALUES
(UNHEX(REPLACE(UUID(),'-','')), 'test@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Test User', '1234567890', 'CUSTOMER', NOW());

-- Code list table does not exist in JPA model; skipping

-- Display summary
SELECT 'Sample data insertion completed!' as status;
SELECT COUNT(*) as product_count FROM tb_products;
SELECT COUNT(*) as machine_count FROM tb_vending_machines;
SELECT COUNT(*) as slot_count FROM tb_machine_slots;
SELECT COUNT(*) as user_count FROM users_tb;

-- End of sample data
