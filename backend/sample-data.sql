-- Sample data for testing the vending machine API

-- Insert sample organization
INSERT INTO tb_organization (org_id, org_name, org_loc_id) VALUES (1, 1, 1);

-- Insert sample vending machine
INSERT INTO tb_vending_machines (mch_serial_number, mch_org_id, mch_status) 
VALUES ('VM001', 1, 1);

-- Insert sample items
INSERT INTO tb_items (item_id, item_name, item_description, item_image_url, item_category) VALUES
(101, 'Energy Drink', 'Refreshing energy drink', 'https://example.com/energy.jpg', 1),
(102, 'Water Bottle', 'Pure drinking water', 'https://example.com/water.jpg', 1),
(103, 'Chips', 'Crunchy potato chips', 'https://example.com/chips.jpg', 1);

-- Insert sample machine slots
INSERT INTO tb_machine_slots (slt_vending_machine_id, slt_slot_number, slt_max_capacity, slt_item_id) VALUES
(1, 1, 20, 101),
(1, 2, 20, 102),
(1, 3, 15, 103);

-- Insert sample inventory
INSERT INTO tb_vm_inventory_master (vmi_slt_id, vmi_slt_quantity, vmi_vending_machine_id) VALUES
(1, 12, 1),
(2, 20, 1),
(3, 8, 1);

-- Insert sample rate card prices
INSERT INTO tb_rate_card_master (rcm_person_id, rcm_vending_machine_id, rcm_item_id, rcm_item_price, rcm_effective_price_from) VALUES
(1, 1, 101, 45.00, '2025-01-01'),
(1, 1, 102, 25.00, '2025-01-01'),
(1, 1, 103, 30.00, '2025-01-01');
