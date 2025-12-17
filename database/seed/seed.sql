-- Sample Data Seed for Vending Machine Database
USE vending_machine;

-- Clean up existing data (disable foreign key checks temporarily)
SET FOREIGN_KEY_CHECKS = 0;

-- Delete data in reverse order of dependencies
DELETE FROM tb_payment_details;
DELETE FROM tb_payments;
DELETE FROM tb_transaction_history;
DELETE FROM tb_dispense_logs;
DELETE FROM tb_maintenance_logs;
DELETE FROM tb_order_items;
DELETE FROM tb_orders;
DELETE FROM tb_cart_items;
DELETE FROM tb_cart;
DELETE FROM tb_machine_slots;
DELETE FROM tb_vending_machines;
DELETE FROM tb_products;
DELETE FROM tb_user;
DELETE FROM contact_details;
DELETE FROM staff_master;
DELETE FROM customer_master;
DELETE FROM person_master;
DELETE FROM organization;
DELETE FROM code_list;

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;

-- Insert code_list data (reference data)
INSERT INTO code_list (cl_group, cl_label, cl_status) VALUES
-- Person types
('PERSON_TYPE', 'Customer', 1),
('PERSON_TYPE', 'Staff', 1),
('PERSON_TYPE', 'Admin', 1),
-- Person statuses
('PERSON_STATUS', 'Active', 1),
('PERSON_STATUS', 'Inactive', 1),
('PERSON_STATUS', 'Suspended', 1),
-- Gender
('GENDER', 'Male', 1),
('GENDER', 'Female', 1),
('GENDER', 'Other', 1),
-- Staff roles
('STAFF_ROLE', 'Manager', 1),
('STAFF_ROLE', 'Technician', 1),
('STAFF_ROLE', 'Operator', 1),
-- Machine statuses
('MACHINE_STATUS', 'Active', 1),
('MACHINE_STATUS', 'Maintenance', 1),
('MACHINE_STATUS', 'Offline', 1),
-- Order statuses
('ORDER_STATUS', 'Pending', 1),
('ORDER_STATUS', 'Completed', 1),
('ORDER_STATUS', 'Cancelled', 1),
-- Payment statuses
('PAYMENT_STATUS', 'Pending', 1),
('PAYMENT_STATUS', 'Completed', 1),
('PAYMENT_STATUS', 'Failed', 1),
-- Dispense statuses
('DISPENSE_STATUS', 'Success', 1),
('DISPENSE_STATUS', 'Failed', 1),
('DISPENSE_STATUS', 'Pending', 1),
-- Maintenance statuses
('MAINTENANCE_STATUS', 'Open', 1),
('MAINTENANCE_STATUS', 'In Progress', 1),
('MAINTENANCE_STATUS', 'Resolved', 1),
-- Product categories
('PRODUCT_CATEGORY', 'Beverages', 1),
('PRODUCT_CATEGORY', 'Snacks', 1),
('PRODUCT_CATEGORY', 'Candy', 1),
('PRODUCT_CATEGORY', 'Healthy', 1),
-- Locations
('LOCATION', 'Office Building A', 1),
('LOCATION', 'Shopping Mall B', 1),
('LOCATION', 'Airport Terminal 1', 1),
('LOCATION', 'University Campus', 1);

-- Set variables for code IDs to avoid subquery issues
SET @customer_type = (SELECT cl_id FROM code_list WHERE cl_label = 'Customer' AND cl_group = 'PERSON_TYPE' LIMIT 1);
SET @staff_type = (SELECT cl_id FROM code_list WHERE cl_label = 'Staff' AND cl_group = 'PERSON_TYPE' LIMIT 1);
SET @active_status = (SELECT cl_id FROM code_list WHERE cl_label = 'Active' AND cl_group = 'PERSON_STATUS' LIMIT 1);
SET @male_gender = (SELECT cl_id FROM code_list WHERE cl_label = 'Male' AND cl_group = 'GENDER' LIMIT 1);
SET @female_gender = (SELECT cl_id FROM code_list WHERE cl_label = 'Female' AND cl_group = 'GENDER' LIMIT 1);
SET @manager_role = (SELECT cl_id FROM code_list WHERE cl_label = 'Manager' AND cl_group = 'STAFF_ROLE' LIMIT 1);
SET @technician_role = (SELECT cl_id FROM code_list WHERE cl_label = 'Technician' AND cl_group = 'STAFF_ROLE' LIMIT 1);
SET @operator_role = (SELECT cl_id FROM code_list WHERE cl_label = 'Operator' AND cl_group = 'STAFF_ROLE' LIMIT 1);
SET @machine_active = (SELECT cl_id FROM code_list WHERE cl_label = 'Active' AND cl_group = 'MACHINE_STATUS' LIMIT 1);
SET @machine_maintenance = (SELECT cl_id FROM code_list WHERE cl_label = 'Maintenance' AND cl_group = 'MACHINE_STATUS' LIMIT 1);
SET @order_completed = (SELECT cl_id FROM code_list WHERE cl_label = 'Completed' AND cl_group = 'ORDER_STATUS' LIMIT 1);
SET @order_pending = (SELECT cl_id FROM code_list WHERE cl_label = 'Pending' AND cl_group = 'ORDER_STATUS' LIMIT 1);
SET @payment_completed = (SELECT cl_id FROM code_list WHERE cl_label = 'Completed' AND cl_group = 'PAYMENT_STATUS' LIMIT 1);
SET @payment_pending = (SELECT cl_id FROM code_list WHERE cl_label = 'Pending' AND cl_group = 'PAYMENT_STATUS' LIMIT 1);
SET @dispense_success = (SELECT cl_id FROM code_list WHERE cl_label = 'Success' AND cl_group = 'DISPENSE_STATUS' LIMIT 1);
SET @maintenance_in_progress = (SELECT cl_id FROM code_list WHERE cl_label = 'In Progress' AND cl_group = 'MAINTENANCE_STATUS' LIMIT 1);
SET @maintenance_resolved = (SELECT cl_id FROM code_list WHERE cl_label = 'Resolved' AND cl_group = 'MAINTENANCE_STATUS' LIMIT 1);
SET @beverages_category = (SELECT cl_id FROM code_list WHERE cl_label = 'Beverages' AND cl_group = 'PRODUCT_CATEGORY' LIMIT 1);
SET @snacks_category = (SELECT cl_id FROM code_list WHERE cl_label = 'Snacks' AND cl_group = 'PRODUCT_CATEGORY' LIMIT 1);
SET @candy_category = (SELECT cl_id FROM code_list WHERE cl_label = 'Candy' AND cl_group = 'PRODUCT_CATEGORY' LIMIT 1);
SET @healthy_category = (SELECT cl_id FROM code_list WHERE cl_label = 'Healthy' AND cl_group = 'PRODUCT_CATEGORY' LIMIT 1);
SET @office_location = (SELECT cl_id FROM code_list WHERE cl_label = 'Office Building A' AND cl_group = 'LOCATION' LIMIT 1);
SET @mall_location = (SELECT cl_id FROM code_list WHERE cl_label = 'Shopping Mall B' AND cl_group = 'LOCATION' LIMIT 1);

-- Insert organizations
INSERT INTO organization (org_name, org_place_id) VALUES
('Vending Co. Ltd.', @office_location),
('Refreshment Services Inc.', @mall_location);

-- Get the actual organization IDs that were just created
SET @org1_id = LAST_INSERT_ID();
SET @org2_id = @org1_id + 1;

-- Insert person_master data
INSERT INTO person_master (person_name, person_type, person_status, person_gender, person_dob, person_organization_id) VALUES
-- Customers
('John Doe', @customer_type, @active_status, @male_gender, '1990-05-15', @org1_id),
('Jane Smith', @customer_type, @active_status, @female_gender, '1985-08-22', @org1_id),
('Mike Johnson', @customer_type, @active_status, @male_gender, '1992-03-10', @org2_id),
-- Staff
('Robert Wilson', @staff_type, @active_status, @male_gender, '1980-12-05', @org1_id),
('Sarah Brown', @staff_type, @active_status, @female_gender, '1988-07-18', @org1_id),
('Tom Davis', @staff_type, @active_status, @male_gender, '1975-09-30', @org2_id);

-- Insert customer_master (references person_master)
INSERT INTO customer_master (cus_id) 
SELECT person_id FROM person_master WHERE person_name IN ('John Doe', 'Jane Smith', 'Mike Johnson');

-- Insert staff_master
INSERT INTO staff_master (stf_id, stf_role, stf_org_id) 
SELECT person_id, stf_role, stf_org_id FROM (
    SELECT 4 as stf_id, @manager_role as stf_role, @org1_id as stf_org_id, 'Robert Wilson' as person_name UNION ALL
    SELECT 5, @technician_role, @org1_id, 'Sarah Brown' UNION ALL
    SELECT 6, @operator_role, @org2_id, 'Tom Davis'
) as staff_data
JOIN person_master pm ON staff_data.person_name = pm.person_name;

-- Insert contact_details
INSERT INTO contact_details (cnt_person_id, cnt_email, cnt_phone)
SELECT person_id, email, phone FROM (
    SELECT 'John Doe' as name, 'john.doe@email.com' as email, '+1234567890' as phone UNION ALL
    SELECT 'Jane Smith', 'jane.smith@email.com', '+1234567891' UNION ALL
    SELECT 'Mike Johnson', 'mike.johnson@email.com', '+1234567892' UNION ALL
    SELECT 'Robert Wilson', 'robert.wilson@vendingco.com', '+1234567893' UNION ALL
    SELECT 'Sarah Brown', 'sarah.brown@vendingco.com', '+1234567894' UNION ALL
    SELECT 'Tom Davis', 'tom.davis@refreshment.com', '+1234567895'
) as contact_data
JOIN person_master pm ON contact_data.name = pm.person_name;

-- Insert tb_user
INSERT INTO tb_user (user_name, user_password, user_person_id)
SELECT username, password, person_id FROM (
    SELECT 'johndoe' as username, '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVjzieMwkOmANgNOgKQNNBDvAGK' as password, 'John Doe' as person_name UNION ALL
    SELECT 'janesmith', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVjzieMwkOmANgNOgKQNNBDvAGK', 'Jane Smith' UNION ALL
    SELECT 'mikejohnson', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVjzieMwkOmANgNOgKQNNBDvAGK', 'Mike Johnson' UNION ALL
    SELECT 'robertwilson', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVjzieMwkOmANgNOgKQNNBDvAGK', 'Robert Wilson' UNION ALL
    SELECT 'sarahbrown', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVjzieMwkOmANgNOgKQNNBDvAGK', 'Sarah Brown' UNION ALL
    SELECT 'tomdavis', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVjzieMwkOmANgNOgKQNNBDvAGK', 'Tom Davis'
) as user_data
JOIN person_master pm ON user_data.person_name = pm.person_name;

-- Insert tb_products
INSERT INTO tb_products (prd_name, prd_description, prd_image_url, prd_category) VALUES
('Coca Cola', 'Classic Coca Cola 330ml', '/images/coca_cola.jpg', @beverages_category),
('Pepsi', 'Pepsi 330ml', '/images/pepsi.jpg', @beverages_category),
('Orange Juice', 'Fresh Orange Juice 250ml', '/images/orange_juice.jpg', @beverages_category),
('Water Bottle', 'Mineral Water 500ml', '/images/water.jpg', @beverages_category),
('Potato Chips', 'Salted Potato Chips 150g', '/images/chips.jpg', @snacks_category),
('Chocolate Bar', 'Milk Chocolate Bar 50g', '/images/chocolate.jpg', @candy_category),
('Gummy Bears', 'Fruit Gummy Bears 100g', '/images/gummy_bears.jpg', @candy_category),
('Granola Bar', 'Healthy Granola Bar 40g', '/images/granola.jpg', @healthy_category),
('Mixed Nuts', 'Salted Mixed Nuts 80g', '/images/nuts.jpg', @healthy_category),
('Energy Drink', 'Energy Drink 250ml', '/images/energy_drink.jpg', @beverages_category);

-- Insert tb_vending_machines
INSERT INTO tb_vending_machines (mch_scrt, mch_location, mch_qr_image_url, mch_status, mch_last_restocked, mch_last_maintained) VALUES
('ABC123', 'Office Building A - Floor 1 Lobby', '/images/qr/abc123.png', @machine_active, '2025-12-15 10:00:00', '2025-12-10 14:30:00'),
('DEF456', 'Shopping Mall B - Food Court', '/images/qr/def456.png', @machine_active, '2025-12-14 16:00:00', '2025-12-12 09:15:00'),
('GHI789', 'Airport Terminal 1 - Gate A12', '/images/qr/ghi789.png', @machine_maintenance, '2025-12-13 11:00:00', '2025-12-16 13:45:00'),
('JKL012', 'University Campus - Library', '/images/qr/jkl012.png', @machine_active, '2025-12-16 08:30:00', '2025-12-08 10:20:00');

-- Get the actual machine IDs that were just created
SET @machine1_id = (SELECT mch_id FROM tb_vending_machines WHERE mch_scrt = 'ABC123');
SET @machine2_id = (SELECT mch_id FROM tb_vending_machines WHERE mch_scrt = 'DEF456');
SET @machine3_id = (SELECT mch_id FROM tb_vending_machines WHERE mch_scrt = 'GHI789');
SET @machine4_id = (SELECT mch_id FROM tb_vending_machines WHERE mch_scrt = 'JKL012');

-- Get actual product IDs
SET @product1_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Coca Cola');
SET @product2_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Pepsi');
SET @product3_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Orange Juice');
SET @product4_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Water Bottle');
SET @product5_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Potato Chips');
SET @product6_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Chocolate Bar');
SET @product7_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Gummy Bears');
SET @product8_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Granola Bar');
SET @product9_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Mixed Nuts');
SET @product10_id = (SELECT prd_id FROM tb_products WHERE prd_name = 'Energy Drink');

-- Insert tb_machine_slots
INSERT INTO tb_machine_slots (slt_machine_id, slt_product_id, slt_slot_number, slt_quantity, slt_max_capacity, slt_price) VALUES
-- Machine 1 (ABC123) - Slots 1-10
(@machine1_id, @product1_id, 1, 15, 20, 1.50), -- Coca Cola
(@machine1_id, @product2_id, 2, 12, 20, 1.50), -- Pepsi
(@machine1_id, @product3_id, 3, 8, 15, 2.00), -- Orange Juice
(@machine1_id, @product4_id, 4, 18, 25, 1.00), -- Water Bottle
(@machine1_id, @product5_id, 5, 10, 15, 2.50), -- Potato Chips
(@machine1_id, @product6_id, 6, 20, 25, 1.75), -- Chocolate Bar
(@machine1_id, @product7_id, 7, 14, 20, 2.25), -- Gummy Bears
(@machine1_id, @product8_id, 8, 6, 10, 3.00), -- Granola Bar
(@machine1_id, @product9_id, 9, 11, 15, 2.75), -- Mixed Nuts
(@machine1_id, @product10_id, 10, 9, 15, 3.50), -- Energy Drink
-- Machine 2 (DEF456) - Slots 1-8
(@machine2_id, @product1_id, 1, 5, 20, 1.50), -- Coca Cola
(@machine2_id, @product2_id, 2, 8, 20, 1.50), -- Pepsi
(@machine2_id, @product4_id, 3, 22, 25, 1.00), -- Water Bottle
(@machine2_id, @product5_id, 4, 3, 15, 2.50), -- Potato Chips
(@machine2_id, @product6_id, 5, 18, 25, 1.75), -- Chocolate Bar
(@machine2_id, @product7_id, 6, 12, 20, 2.25), -- Gummy Bears
(@machine2_id, @product10_id, 7, 15, 15, 3.50), -- Energy Drink
(@machine2_id, @product3_id, 8, 10, 15, 2.00), -- Orange Juice
-- Machine 3 (GHI789) - Slots 1-6 (under maintenance)
(@machine3_id, @product1_id, 1, 0, 20, 1.50), -- Coca Cola (empty)
(@machine3_id, @product4_id, 2, 0, 25, 1.00), -- Water Bottle (empty)
(@machine3_id, @product6_id, 3, 0, 25, 1.75), -- Chocolate Bar (empty)
(@machine3_id, @product8_id, 4, 0, 10, 3.00), -- Granola Bar (empty)
(@machine3_id, @product9_id, 5, 0, 15, 2.75), -- Mixed Nuts (empty)
(@machine3_id, @product10_id, 6, 0, 15, 3.50), -- Energy Drink (empty)
-- Machine 4 (JKL012) - Slots 1-12
(@machine4_id, @product1_id, 1, 25, 30, 1.50), -- Coca Cola
(@machine4_id, @product2_id, 2, 28, 30, 1.50), -- Pepsi
(@machine4_id, @product3_id, 3, 20, 25, 2.00), -- Orange Juice
(@machine4_id, @product4_id, 4, 35, 40, 1.00), -- Water Bottle
(@machine4_id, @product5_id, 5, 15, 20, 2.50), -- Potato Chips
(@machine4_id, @product6_id, 6, 30, 35, 1.75), -- Chocolate Bar
(@machine4_id, @product7_id, 7, 22, 25, 2.25), -- Gummy Bears
(@machine4_id, @product8_id, 8, 18, 20, 3.00), -- Granola Bar
(@machine4_id, @product9_id, 9, 25, 30, 2.75), -- Mixed Nuts
(@machine4_id, @product10_id, 10, 20, 25, 3.50), -- Energy Drink
(@machine4_id, @product1_id, 11, 12, 15, 1.50), -- Coca Cola (second slot)
(@machine4_id, @product4_id, 12, 18, 20, 1.00); -- Water Bottle (second slot)

-- Get actual user and machine IDs for orders
SET @user1_id = (SELECT person_id FROM person_master WHERE person_name = 'John Doe');
SET @user2_id = (SELECT person_id FROM person_master WHERE person_name = 'Jane Smith');
SET @user3_id = (SELECT person_id FROM person_master WHERE person_name = 'Mike Johnson');

-- Insert sample orders
INSERT INTO tb_orders (ord_user_id, ord_machine_id, ord_total_amount, ord_status, ord_payment_reference, ord_created_at) VALUES
(@user1_id, @machine1_id, 4.00, @order_completed, 'PAY001', '2025-12-16 09:15:00'),
(@user2_id, @machine2_id, 5.25, @order_completed, 'PAY002', '2025-12-16 11:30:00'),
(@user3_id, @machine4_id, 7.50, @order_pending, NULL, '2025-12-17 08:45:00'),
(@user1_id, @machine4_id, 3.50, @order_completed, 'PAY003', '2025-12-17 10:20:00');

-- Get actual slot IDs for order items
SET @slot1_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine1_id AND slt_slot_number = 1);
SET @slot4_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine1_id AND slt_slot_number = 4);
SET @slot11_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine2_id AND slt_slot_number = 1);
SET @slot14_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine2_id AND slt_slot_number = 4);
SET @slot16_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine2_id AND slt_slot_number = 6);
SET @slot41_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine4_id AND slt_slot_number = 1);
SET @slot44_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine4_id AND slt_slot_number = 5);
SET @slot45_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine4_id AND slt_slot_number = 6);
SET @slot40_id = (SELECT slt_id FROM tb_machine_slots WHERE slt_machine_id = @machine4_id AND slt_slot_number = 10);

-- Get actual order IDs for order items
SET @order1_id = (SELECT ord_id FROM tb_orders WHERE ord_payment_reference = 'PAY001');
SET @order2_id = (SELECT ord_id FROM tb_orders WHERE ord_payment_reference = 'PAY002');
SET @order3_id = (SELECT ord_id FROM tb_orders WHERE ord_payment_reference IS NULL);
SET @order4_id = (SELECT ord_id FROM tb_orders WHERE ord_payment_reference = 'PAY003');

-- Insert order items
INSERT INTO tb_order_items (oit_order_id, oit_slot_id, oit_quantity, oit_unit_price) VALUES
(@order1_id, @slot1_id, 2, 1.50), -- 2 Coca Cola from Machine 1 Slot 1
(@order1_id, @slot4_id, 1, 1.00), -- 1 Water Bottle from Machine 1 Slot 4
(@order2_id, @slot11_id, 1, 1.50), -- 1 Coca Cola from Machine 2 Slot 1
(@order2_id, @slot14_id, 1, 2.50), -- 1 Potato Chips from Machine 2 Slot 4
(@order2_id, @slot16_id, 1, 1.75), -- 1 Chocolate Bar from Machine 2 Slot 6
(@order3_id, @slot41_id, 2, 1.50), -- 2 Coca Cola from Machine 4 Slot 1
(@order3_id, @slot44_id, 1, 2.50), -- 1 Potato Chips from Machine 4 Slot 5
(@order3_id, @slot45_id, 1, 1.75), -- 1 Chocolate Bar from Machine 4 Slot 6
(@order4_id, @slot40_id, 1, 3.50); -- 1 Energy Drink from Machine 4 Slot 10

-- Insert dispense logs
INSERT INTO tb_dispense_logs (dsp_order_id, dsp_slot_id, dsp_quantity, dsp_status, dsp_timestamp) VALUES
(@order1_id, @slot1_id, 2, @dispense_success, '2025-12-16 09:16:00'),
(@order1_id, @slot4_id, 1, @dispense_success, '2025-12-16 09:16:30'),
(@order2_id, @slot11_id, 1, @dispense_success, '2025-12-16 11:31:00'),
(@order2_id, @slot14_id, 1, @dispense_success, '2025-12-16 11:31:30'),
(@order2_id, @slot16_id, 1, @dispense_success, '2025-12-16 11:32:00'),
(@order4_id, @slot40_id, 1, @dispense_success, '2025-12-17 10:21:00');

-- Get mechanic IDs for maintenance logs
SET @mechanic1_id = (SELECT person_id FROM person_master WHERE person_name = 'Sarah Brown');
SET @mechanic2_id = (SELECT person_id FROM person_master WHERE person_name = 'Tom Davis');

-- Insert maintenance logs
INSERT INTO tb_maintenance_logs (log_machine_id, log_mechanic_id, log_issue, log_status, log_created_at, log_resolved_at) VALUES
(@machine3_id, @mechanic1_id, 'Machine not dispensing items properly', @maintenance_in_progress, '2025-12-16 15:30:00', NULL),
(@machine1_id, @mechanic1_id, 'Regular maintenance check', @maintenance_resolved, '2025-12-10 14:30:00', '2025-12-10 16:45:00'),
(@machine2_id, @mechanic2_id, 'Refill and clean', @maintenance_resolved, '2025-12-12 09:15:00', '2025-12-12 11:30:00');

-- Insert transaction history
INSERT INTO tb_transaction_history (th_order_id, th_user_id, th_amount, th_status) VALUES
(@order1_id, @user1_id, 4.00, @payment_completed),
(@order2_id, @user2_id, 5.25, @payment_completed),
(@order4_id, @user1_id, 3.50, @payment_completed);

-- Insert payments
INSERT INTO tb_payments (pay_user_id, pay_machine_id, pay_total_amount, pay_status, pay_transaction_reference, pay_remarks) VALUES
(@user1_id, @machine1_id, 4.00, @payment_completed, 'PAY001', 'Payment processed successfully'),
(@user2_id, @machine2_id, 5.25, @payment_completed, 'PAY002', 'Payment processed successfully'),
(@user3_id, @machine4_id, 7.50, @payment_pending, NULL, 'Payment pending'),
(@user1_id, @machine4_id, 3.50, @payment_completed, 'PAY003', 'Payment processed successfully');

-- Get actual payment IDs for payment details
SET @payment1_id = (SELECT pay_id FROM tb_payments WHERE pay_transaction_reference = 'PAY001');
SET @payment2_id = (SELECT pay_id FROM tb_payments WHERE pay_transaction_reference = 'PAY002');
SET @payment4_id = (SELECT pay_id FROM tb_payments WHERE pay_transaction_reference = 'PAY003');

-- Insert payment details
INSERT INTO tb_payment_details (pdt_pay_id, pdt_prd_id, pdt_quantity, pdt_unit_price, pdt_subtotal, pdt_dispense_status, pdt_dispensed_at) VALUES
(@payment1_id, @product1_id, 2, 1.50, 3.00, @dispense_success, '2025-12-16 09:16:00'),
(@payment1_id, @product4_id, 1, 1.00, 1.00, @dispense_success, '2025-12-16 09:16:30'),
(@payment2_id, @product1_id, 1, 1.50, 1.50, @dispense_success, '2025-12-16 11:31:00'),
(@payment2_id, @product5_id, 1, 2.50, 2.50, @dispense_success, '2025-12-16 11:31:30'),
(@payment2_id, @product6_id, 1, 1.75, 1.75, @dispense_success, '2025-12-16 11:32:00'),
(@payment4_id, @product10_id, 1, 3.50, 3.50, @dispense_success, '2025-12-17 10:21:00');

-- Update slot quantities based on orders
UPDATE tb_machine_slots SET slt_quantity = slt_quantity - 2 WHERE slt_id = @slot1_id; -- Machine 1 Slot 1 (Coca Cola)
UPDATE tb_machine_slots SET slt_quantity = slt_quantity - 1 WHERE slt_id = @slot4_id; -- Machine 1 Slot 4 (Water)
UPDATE tb_machine_slots SET slt_quantity = slt_quantity - 1 WHERE slt_id = @slot11_id; -- Machine 2 Slot 1 (Coca Cola)
UPDATE tb_machine_slots SET slt_quantity = slt_quantity - 1 WHERE slt_id = @slot14_id; -- Machine 2 Slot 4 (Chips)
UPDATE tb_machine_slots SET slt_quantity = slt_quantity - 1 WHERE slt_id = @slot16_id; -- Machine 2 Slot 6 (Chocolate)
UPDATE tb_machine_slots SET slt_quantity = slt_quantity - 1 WHERE slt_id = @slot40_id; -- Machine 4 Slot 10 (Energy Drink)

-- Display summary of seeded data
SELECT 'Database seeded successfully!' as message;
SELECT CONCAT('Persons: ', COUNT(*)) as summary FROM person_master;
SELECT CONCAT('Products: ', COUNT(*)) as summary FROM tb_products;
SELECT CONCAT('Machines: ', COUNT(*)) as summary FROM tb_vending_machines;
SELECT CONCAT('Machine Slots: ', COUNT(*)) as summary FROM tb_machine_slots;
SELECT CONCAT('Orders: ', COUNT(*)) as summary FROM tb_orders;
SELECT CONCAT('Payments: ', COUNT(*)) as summary FROM tb_payments;
