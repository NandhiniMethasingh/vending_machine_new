-- Sample Data for Vending Machine Database
-- This file contains sample data for testing the vending dashboard API

-- Insert into tb_code_list (Master data for codes)
INSERT INTO tb_code_list (cl_group, cl_label, cl_status, cl_order, cl_value) VALUES

-- ================= GENERIC STATUS =================
('STATUS', 'ACTIVE', 1, 1, 1),
('STATUS', 'INACTIVE', 1, 2, 0),
('STATUS', 'PENDING', 1, 3, 2),

-- ================= PERSON TYPES =================
('PERSON_TYPE', 'ADMIN', 1, 1, 1),
('PERSON_TYPE', 'OPERATOR', 1, 2, 2),
('PERSON_TYPE', 'CUSTOMER', 1, 3, 3),

-- ================= ITEM CATEGORY =================
('ITEM_CATEGORY', 'BEVERAGES', 1, 1, 1),
('ITEM_CATEGORY', 'SNACKS', 1, 2, 2),
('ITEM_CATEGORY', 'CANDIES', 1, 3, 3),
('ITEM_CATEGORY', 'HEALTHY', 1, 4, 4),

-- ================= CART STATUS =================
('CART_STATUS', 'ACTIVE', 1, 1, 1),                 -- user currently adding items
('CART_STATUS', 'CHECKED_OUT', 1, 2, 2),            -- cart checked out for order
('CART_STATUS', 'CLOSED', 1, 3, 3),                 -- cart closed/completed
('CART_STATUS', 'ABANDONED', 1, 4, 4),              -- user left / timeout

-- ================= PAYMENT MODE =================
('PAYMENT_MODE', 'CASH', 1, 1, 1),
('PAYMENT_MODE', 'CARD', 1, 2, 2),
('PAYMENT_MODE', 'UPI', 1, 3, 3),

-- ================= ORDER STATUS =================
('ORDER_STATUS', 'CREATED', 1, 1, 1),
('ORDER_STATUS', 'PAID', 1, 2, 2),
('ORDER_STATUS', 'PROCESSING', 1, 3, 3),
('ORDER_STATUS', 'VEND_REQUESTED', 1, 4, 4),
('ORDER_STATUS', 'VENDING_IN_PROGRESS', 1, 5, 5),
('ORDER_STATUS', 'VEND_SUCCESS', 1, 6, 6),
('ORDER_STATUS', 'PARTIAL_SUCCESS', 1, 7, 7),
('ORDER_STATUS', 'VEND_FAILED', 1, 8, 8),
('ORDER_STATUS', 'CANCELLED', 1, 9, 9),

-- ================= PAYMENT STATUS =================
('PAYMENT_STATUS', 'INITIATED', 1, 1, 1),
('PAYMENT_STATUS', 'PENDING', 1, 2, 2),
('PAYMENT_STATUS', 'PAID', 1, 3, 3),
('PAYMENT_STATUS', 'FAILED', 1, 4, 4),
('PAYMENT_STATUS', 'CANCELLED', 1, 5, 5),
('PAYMENT_STATUS', 'REFUND_INITIATED', 1, 6, 6),
('PAYMENT_STATUS', 'REFUNDED', 1, 7, 7),

-- ================= DISPENSE STATUS =================
('DISPENSE_STATUS', 'NOT_STARTED', 1, 1, 1),
('DISPENSE_STATUS', 'QUEUED', 1, 2, 2),
('DISPENSE_STATUS', 'IN_PROGRESS', 1, 3, 3),
('DISPENSE_STATUS', 'ITEM_RELEASED', 1, 4, 4),
('DISPENSE_STATUS', 'SUCCESS', 1, 5, 5),
('DISPENSE_STATUS', 'FAILED', 1, 6, 6),
('DISPENSE_STATUS', 'JAM_DETECTED', 1, 7, 7),
('DISPENSE_STATUS', 'OUT_OF_STOCK', 1, 8, 8),
('DISPENSE_STATUS', 'SENSOR_ERROR', 1, 9, 9),
('DISPENSE_STATUS', 'RETRYING', 1, 10, 10),
('DISPENSE_STATUS', 'ABORTED', 1, 11, 11),
('DISPENSE_STATUS', 'MANUAL_INTERVENTION_REQUIRED', 1, 12, 12);

-- Insert into tb_location_mtr
INSERT INTO tb_location_mtr (loc_name, loc_status) VALUES
(1, 1),  -- Bangalore
(2, 1),  -- Mumbai
(3, 1),  -- Delhi
(4, 1);  -- Chennai

-- Insert into tb_organization
INSERT INTO tb_organization (org_name, org_loc_id, org_phone, org_email, org_status) VALUES
('Vending Solutions India', 1, '08012345678', 'info@vendingindia.com', 1),
('Smart Vending Systems', 2, '02287654321', 'contact@smartvending.com', 1),
('Quick Vend Services', 3, '01123456789', 'support@quickvend.com', 1);

-- Insert into tb_person_mtr
INSERT INTO tb_person_mtr (person_type, person_title, person_fname, person_mname, person_lname, person_uid, person_status, person_org_id) VALUES
(1, 1, 'Admin', '', 'User', 'ADMIN001', 1, 1),
(2, 1, 'John', '', 'Smith', 'OPR001', 1, 1),
(2, 1, 'Sarah', '', 'Johnson', 'OPR002', 1, 2),
(3, 1, 'Raj', '', 'Kumar', 'CUST001', 1, 1),
(3, 1, 'Priya', '', 'Sharma', 'CUST002', 1, 2);

-- Insert into tb_department_mtr
INSERT INTO tb_department_mtr (dept_org_id, dept_name, dept_status) VALUES
(1, 'Operations', 1),
(1, 'Maintenance', 1),
(2, 'Sales', 1),
(2, 'Support', 1);

-- Insert into tb_user
INSERT INTO tb_user (user_person_id, user_org_id, user_name, user_email_id, user_password, user_mobile, user_jwt_token, user_jwt_expires_at, user_status) VALUES
(1, 1, 'admin_user', 'admin@vendingindia.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', '9876543210', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.admin.token.long.lived', '2026-12-31 23:59:59', 1), -- password: admin123
(2, 1, 'john_smith', 'john.smith@vendingindia.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', '9876543211', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.john.token.long.lived', '2026-12-31 23:59:59', 1),
(3, 2, 'sarah_johnson', 'sarah.j@smartvending.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', '9876543212', 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.sarah.token.long.lived', '2026-12-31 23:59:59', 1);

-- Insert into tb_items_mtr
INSERT INTO tb_items_mtr (item_name, item_description, item_image_url, item_category, item_gst_percentage, item_hsn_code, item_tax_rate, item_status) VALUES
('Coca Cola', 'Refreshing cola drink 330ml', 'https://example.com/images/coke.jpg', 1, 18.00, '22011000', 18.00, 1),
('Pepsi', 'Refreshing cola drink 330ml', 'https://example.com/images/pepsi.jpg', 1, 18.00, '22011000', 18.00, 1),
('Sprite', 'Lemon and lime drink 330ml', 'https://example.com/images/sprite.jpg', 1, 18.00, '22011000', 18.00, 1),
('Fanta', 'Orange flavored drink 330ml', 'https://example.com/images/fanta.jpg', 1, 18.00, '22011000', 18.00, 1),
('Lays Classic', 'Classic potato chips 40g', 'https://example.com/images/lays.jpg', 2, 18.00, '19059000', 18.00, 1),
('Kurkure', 'Crunchy snacks 40g', 'https://example.com/images/kurkure.jpg', 2, 18.00, '19059000', 18.00, 1),
('Bingo', 'Mad angles snacks 40g', 'https://example.com/images/bingo.jpg', 2, 18.00, '19059000', 18.00, 1),
('Dairy Milk Silk', 'Premium chocolate 60g', 'https://example.com/images/dairymilk.jpg', 3, 18.00, '18063200', 18.00, 1),
('KitKat', 'Chocolate wafer 40g', 'https://example.com/images/kitkat.jpg', 3, 18.00, '18063200', 18.00, 1),
('5 Star', 'Caramel chocolate 30g', 'https://example.com/images/5star.jpg', 3, 18.00, '18063200', 18.00, 1),
('Real Fruit Juice', 'Mixed fruit juice 250ml', 'https://example.com/images/real.jpg', 4, 12.00, '20099000', 12.00, 1),
('Tropicana', 'Orange juice 250ml', 'https://example.com/images/tropicana.jpg', 4, 12.00, '20099000', 12.00, 1),
('Bisleri Water', 'Mineral water 500ml', 'https://example.com/images/bisleri.jpg', 4, 18.00, '22011010', 18.00, 1),
('Red Bull', 'Energy drink 250ml', 'https://example.com/images/redbull.jpg', 1, 28.00, '22021000', 28.00, 1),
('Mirinda', 'Orange drink 330ml', 'https://example.com/images/mirinda.jpg', 1, 18.00, '22011000', 18.00, 1);

-- Insert into tb_vm_location
INSERT INTO tb_vm_location (vm_location_name, vm_org_id, vm_status) VALUES
('Bangalore Airport Terminal 1', 1, 1),
('Bangalore Metro Station', 1, 1),
('Mumbai Airport Terminal 2', 2, 1),
('Mumbai Central Railway Station', 2, 1),
('Delhi Airport Terminal 3', 3, 1),
('Delhi Metro Rajiv Chowk', 3, 1),
('Chennai Airport', 1, 1),
('Chennai Central Station', 1, 1),
('Bangalore IT Park', 1, 1),
('Mumbai Shopping Mall', 2, 1);

-- Insert into tb_vending_machines
INSERT INTO tb_vending_machines (vm_mch_serial_number, vm_mch_org_id, vm_mch_status, vm_mch_last_restocked, vm_mch_last_maintained) VALUES
('VM-BLR-001', 1, 1, '2025-01-06 10:00:00', '2025-01-01 09:00:00'),
('VM-BLR-002', 1, 1, '2025-01-06 11:00:00', '2025-01-02 10:00:00'),
('VM-BLR-003', 1, 1, '2025-01-06 12:00:00', '2025-01-03 11:00:00'),
('VM-MUM-001', 2, 1, '2025-01-06 09:00:00', '2025-01-01 08:00:00'),
('VM-MUM-002', 2, 1, '2025-01-06 10:30:00', '2025-01-02 09:30:00'),
('VM-DEL-001', 3, 1, '2025-01-06 08:00:00', '2025-01-01 07:00:00'),
('VM-DEL-002', 3, 1, '2025-01-06 09:30:00', '2025-01-02 08:30:00'),
('VM-CHN-001', 1, 1, '2025-01-06 11:30:00', '2025-01-03 10:30:00'),
('VM-BLR-004', 1, 1, '2025-01-06 13:00:00', '2025-01-04 12:00:00'),
('VM-MUM-003', 2, 1, '2025-01-06 14:00:00', '2025-01-04 13:00:00');

-- Insert into tb_vm_location_mapping
INSERT INTO tb_vm_location_mapping (vm_loc_vm_mch_id, vm_loc_vm_location_id, vm_loc_additional_loc_info, vm_date_of_installation) VALUES
(1, 1, 'Near Gate 5', '2024-01-01 09:00:00'),
(2, 2, 'Platform 2', '2024-01-15 10:00:00'),
(3, 3, 'Near Food Court', '2024-02-01 11:00:00'),
(4, 4, 'Main Hall', '2024-02-15 09:00:00'),
(5, 5, 'International Departures', '2024-03-01 08:00:00'),
(6, 6, 'Platform 1', '2024-03-15 09:30:00'),
(7, 7, 'Domestic Arrivals', '2024-04-01 10:00:00'),
(8, 8, 'Platform 3', '2024-04-15 11:00:00'),
(9, 9, 'Building A - Ground Floor', '2024-05-01 12:00:00'),
(10, 10, 'Food Court Area', '2024-05-15 13:00:00');

-- Insert into tb_vending_machine_row
INSERT INTO tb_vending_machine_row (vm_row_vm_mch_id, vm_row_number, vm_row_max_capacity, vm_row_status) VALUES
-- Machine 1 (VM-BLR-001) - 10 rows
(1, 1, 10, 1), (1, 2, 10, 1), (1, 3, 10, 1), (1, 4, 10, 1), (1, 5, 10, 1),
(1, 6, 10, 1), (1, 7, 10, 1), (1, 8, 10, 1), (1, 9, 10, 1), (1, 10, 10, 1),
-- Machine 2 (VM-BLR-002) - 10 rows
(2, 1, 10, 1), (2, 2, 10, 1), (2, 3, 10, 1), (2, 4, 10, 1), (2, 5, 10, 1),
(2, 6, 10, 1), (2, 7, 10, 1), (2, 8, 10, 1), (2, 9, 10, 1), (2, 10, 10, 1),
-- Machine 3 (VM-BLR-003) - 10 rows
(3, 1, 10, 1), (3, 2, 10, 1), (3, 3, 10, 1), (3, 4, 10, 1), (3, 5, 10, 1),
(3, 6, 10, 1), (3, 7, 10, 1), (3, 8, 10, 1), (3, 9, 10, 1), (3, 10, 10, 1);

-- Insert into tb_vm_row_item
INSERT INTO tb_vm_row_item (vmi_vm_mch_id, vmi_row_id, vmi_item_id, vmi_status) VALUES
-- Machine 1 (VM-BLR-001) - Items in each row
(1, 1, 1, 1),  -- Coca Cola
(1, 2, 2, 1),  -- Pepsi
(1, 3, 3, 1),  -- Sprite
(1, 4, 4, 1),  -- Fanta
(1, 5, 5, 1),  -- Lays Classic
(1, 6, 6, 1),  -- Kurkure
(1, 7, 7, 1),  -- Bingo
(1, 8, 8, 1),  -- Dairy Milk Silk
(1, 9, 9, 1),  -- KitKat
(1, 10, 10, 1), -- 5 Star
-- Machine 2 (VM-BLR-002) - Items in each row
(2, 11, 11, 1), -- Real Fruit Juice
(2, 12, 12, 1), -- Tropicana
(2, 13, 13, 1), -- Bisleri Water
(2, 14, 14, 1), -- Red Bull
(2, 15, 1, 1),  -- Coca Cola
(2, 16, 2, 1),  -- Pepsi
(2, 17, 5, 1),  -- Lays Classic
(2, 18, 6, 1),  -- Kurkure
(2, 19, 8, 1),  -- Dairy Milk Silk
(2, 20, 9, 1),  -- KitKat
-- Machine 3 (VM-BLR-003) - Items in each row
(3, 21, 15, 1), -- Mirinda
(3, 22, 3, 1),  -- Sprite
(3, 23, 4, 1),  -- Fanta
(3, 24, 11, 1), -- Real Fruit Juice
(3, 25, 13, 1), -- Bisleri Water
(3, 26, 14, 1), -- Red Bull
(3, 27, 5, 1),  -- Lays Classic
(3, 28, 7, 1),  -- Bingo
(3, 29, 10, 1), -- 5 Star
(3, 30, 8, 1);  -- Dairy Milk Silk

-- Insert into tb_vm_row_stock
INSERT INTO tb_vm_row_stock (vms_vmi_id, vms_quantity, vms_last_loading_date) VALUES
-- Machine 1 stock
(1, 8, '2025-01-06 10:00:00'),   -- Coca Cola
(2, 6, '2025-01-06 10:00:00'),   -- Pepsi
(3, 10, '2025-01-06 10:00:00'),  -- Sprite
(4, 4, '2025-01-06 10:00:00'),   -- Fanta
(5, 7, '2025-01-06 10:00:00'),   -- Lays Classic
(6, 9, '2025-01-06 10:00:00'),   -- Kurkure
(7, 5, '2025-01-06 10:00:00'),   -- Bingo
(8, 3, '2025-01-06 10:00:00'),   -- Dairy Milk Silk
(9, 6, '2025-01-06 10:00:00'),   -- KitKat
(10, 8, '2025-01-06 10:00:00'),  -- 5 Star
-- Machine 2 stock
(11, 12, '2025-01-06 11:00:00'),  -- Real Fruit Juice
(12, 10, '2025-01-06 11:00:00'),  -- Tropicana
(13, 15, '2025-01-06 11:00:00'),  -- Bisleri Water
(14, 6, '2025-01-06 11:00:00'),   -- Red Bull
(15, 9, '2025-01-06 11:00:00'),   -- Coca Cola
(16, 7, '2025-01-06 11:00:00'),   -- Pepsi
(17, 8, '2025-01-06 11:00:00'),   -- Lays Classic
(18, 11, '2025-01-06 11:00:00'),  -- Kurkure
(19, 4, '2025-01-06 11:00:00'),   -- Dairy Milk Silk
(20, 5, '2025-01-06 11:00:00'),   -- KitKat
-- Machine 3 stock
(21, 7, '2025-01-06 12:00:00'),   -- Mirinda
(22, 9, '2025-01-06 12:00:00'),   -- Sprite
(23, 5, '2025-01-06 12:00:00'),   -- Fanta
(24, 11, '2025-01-06 12:00:00'),  -- Real Fruit Juice
(25, 18, '2025-01-06 12:00:00'),  -- Bisleri Water
(26, 4, '2025-01-06 12:00:00'),   -- Red Bull
(27, 6, '2025-01-06 12:00:00'),   -- Lays Classic
(28, 8, '2025-01-06 12:00:00'),   -- Bingo
(29, 7, '2025-01-06 12:00:00'),   -- 5 Star
(30, 3, '2025-01-06 12:00:00');   -- Dairy Milk Silk

-- Insert into tb_rate_card_mtr
INSERT INTO tb_rate_card_mtr (rcm_person_id, rcm_item_id, rcm_vm_location_id, rcm_item_price, rcm_effective_date_from, rcm_status) VALUES
-- Bangalore Airport Location (ID: 1) pricing
(1, 1, 1, 35.00, '2025-01-01', 1),  -- Coca Cola
(1, 2, 1, 35.00, '2025-01-01', 1),  -- Pepsi
(1, 3, 1, 35.00, '2025-01-01', 1),  -- Sprite
(1, 4, 1, 35.00, '2025-01-01', 1),  -- Fanta
(1, 5, 1, 25.00, '2025-01-01', 1),  -- Lays Classic
(1, 6, 1, 20.00, '2025-01-01', 1),  -- Kurkure
(1, 7, 1, 20.00, '2025-01-01', 1),  -- Bingo
(1, 8, 1, 80.00, '2025-01-01', 1),  -- Dairy Milk Silk
(1, 9, 1, 40.00, '2025-01-01', 1),  -- KitKat
(1, 10, 1, 30.00, '2025-01-01', 1), -- 5 Star
(1, 11, 1, 45.00, '2025-01-01', 1), -- Real Fruit Juice
(1, 12, 1, 45.00, '2025-01-01', 1), -- Tropicana
(1, 13, 1, 20.00, '2025-01-01', 1), -- Bisleri Water
(1, 14, 1, 120.00, '2025-01-01', 1), -- Red Bull
(1, 15, 1, 35.00, '2025-01-01', 1), -- Mirinda
-- Bangalore Metro Location (ID: 2) pricing
(1, 1, 2, 30.00, '2025-01-01', 1),  -- Coca Cola
(1, 2, 2, 30.00, '2025-01-01', 1),  -- Pepsi
(1, 3, 2, 30.00, '2025-01-01', 1),  -- Sprite
(1, 4, 2, 30.00, '2025-01-01', 1),  -- Fanta
(1, 5, 2, 20.00, '2025-01-01', 1),  -- Lays Classic
(1, 6, 2, 18.00, '2025-01-01', 1),  -- Kurkure
(1, 7, 2, 18.00, '2025-01-01', 1),  -- Bingo
(1, 8, 2, 75.00, '2025-01-01', 1),  -- Dairy Milk Silk
(1, 9, 2, 35.00, '2025-01-01', 1),  -- KitKat
(1, 10, 2, 25.00, '2025-01-01', 1), -- 5 Star
(1, 11, 2, 40.00, '2025-01-01', 1), -- Real Fruit Juice
(1, 12, 2, 40.00, '2025-01-01', 1), -- Tropicana
(1, 13, 2, 15.00, '2025-01-01', 1), -- Bisleri Water
(1, 14, 2, 110.00, '2025-01-01', 1), -- Red Bull
(1, 15, 2, 30.00, '2025-01-01', 1); -- Mirinda

-- Insert sample refill logs
INSERT INTO tb_vm_refill (rfl_vm_mch_id, rfl_row_id, rfl_item_id, rfl_quantity, rfl_person_id, rfl_refill_date, rfl_last_date_of_refill, rfl_status) VALUES
(1, 1, 1, 20, 2, '2025-01-01 09:30:00', '2025-01-01 09:30:00', 1),
(1, 2, 2, 20, 2, '2025-01-01 09:35:00', '2025-01-01 09:35:00', 1),
(1, 3, 3, 20, 2, '2025-01-01 09:40:00', '2025-01-01 09:40:00', 1),
(2, 11, 11, 25, 2, '2025-01-01 10:00:00', '2025-01-01 10:00:00', 1),
(2, 12, 12, 25, 2, '2025-01-01 10:05:00', '2025-01-01 10:05:00', 1),
(3, 21, 15, 15, 2, '2025-01-01 10:30:00', '2025-01-01 10:30:00', 1),
(3, 22, 3, 15, 2, '2025-01-01 10:35:00', '2025-01-01 10:35:00', 1);

-- Insert sample carts (session-based and user-associated)
INSERT INTO tb_cart (crt_session_id, crt_vm_mch_id, crt_user_id, crt_cus_person_id, crt_total_pieces, crt_total_amount, crt_status) VALUES
('session-guest-001', 1, NULL, NULL, 2, 70.00, 1),  -- Guest cart - ACTIVE
('session-registered-001', 1, 2, 2, 3, 105.00, 1),  -- User John Smith's cart - ACTIVE
('session-registered-002', 2, 3, 3, 1, 45.00, 1),  -- User Sarah Johnson's cart - ACTIVE
('session-guest-002', 3, NULL, NULL, 0, 0.00, 1),  -- Empty guest cart - ACTIVE
('session-guest-003', 1, NULL, NULL, 1, 35.00, 3),  -- Guest cart - CHECKED_OUT
('session-registered-003', 2, 2, 2, 2, 60.00, 3); -- User cart - CHECKED_OUT

-- Insert sample cart items
INSERT INTO tb_cart_items (cit_cart_id, cit_item_id, cit_quantity, cit_unit_price, cit_tax_rate, cit_total_amount, cit_status) VALUES
-- Guest cart items (cart_id: 1)
(1, 1, 1, 35.00, 18.00, 35.00, 1),  -- Coca Cola
(1, 5, 1, 25.00, 18.00, 25.00, 1),  -- Lays Classic
-- User John Smith cart items (cart_id: 2)
(2, 2, 1, 35.00, 18.00, 35.00, 1),  -- Pepsi
(2, 6, 1, 20.00, 18.00, 20.00, 1),  -- Kurkure
(2, 9, 1, 40.00, 18.00, 40.00, 1),  -- KitKat
-- User Sarah Johnson cart items (cart_id: 3)
(3, 12, 1, 45.00, 12.00, 45.00, 1),  -- Tropicana
-- Checked-out guest cart items (cart_id: 5)
(5, 3, 1, 35.00, 18.00, 35.00, 1),  -- Sprite
-- Checked-out user cart items (cart_id: 6)
(6, 4, 1, 35.00, 18.00, 35.00, 1),  -- Fanta
(6, 8, 1, 80.00, 18.00, 80.00, 1);  -- Dairy Milk Silk

-- Insert sample orders (from checked-out carts)
INSERT INTO tb_orders (ord_session_id, ord_vm_mch_id, ord_cart_id, ord_user_id, ord_paid_status, ord_total_quantity, ord_total_amount, ord_status, ord_payment_reference) VALUES
-- Guest order (from cart_id: 5)
('session-guest-003', 1, 5, NULL, 3, 1, 35.00, 2, 'GUEST-session-guest-003-1736587200000'),
-- Registered user order (from cart_id: 6)
('session-registered-003', 2, 6, 2, 1, 2, 115.00, 1, 'USER-2-1736587260000');

-- Insert sample order items
INSERT INTO tb_order_items (oit_order_id, oit_item_id, oit_item_status, oit_unit_price, oit_total_quantity, oit_total_amount) VALUES
-- Guest order items (order_id: 1)
(1, 3, 1, 35.00, 1, 35.00),  -- Sprite
-- Registered user order items (order_id: 2)
(2, 4, 1, 35.00, 1, 35.00),  -- Fanta
(2, 8, 1, 80.00, 1, 80.00);  -- Dairy Milk Silk

-- Insert sample payments
INSERT INTO tb_payments (pay_session_id, pay_vm_mch_id, pay_order_id, pay_total_amount, pay_status, pay_payment_mode, pay_transaction_reference, pay_attempt_key, pay_initiated_at, pay_completed_at) VALUES
-- Guest payment (order_id: 1)
('session-guest-003', 1, 1, 35.00, 3, 1, 'TXN-GUEST-001', 'ATTEMPT-GUEST-001', '2025-01-11 09:30:00', '2025-01-11 09:31:00'),
-- Registered user payment (order_id: 2) - pending
('session-registered-003', 2, 2, 115.00, 2, 2, 'TXN-USER-002', 'ATTEMPT-USER-002', '2025-01-11 09:35:00', NULL);

-- Insert sample dispense logs
INSERT INTO tb_dispense_logs (dsp_order_id, dsp_row_id, dsp_vm_mch_id, dsp_quantity, dsp_status, dsp_created_at) VALUES
-- Guest order dispensed
(1, 3, 1, 1, 3, '2025-01-11 09:32:00'),  -- Sprite dispensed from row 3
-- Registered user order - not dispensed yet (payment pending)
(2, NULL, 2, NULL, 1, '2025-01-11 09:36:00');  -- Pending dispense
