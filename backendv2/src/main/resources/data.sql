-- Consolidated Seed Data for Vending Machine System
-- Includes all data from data.sql plus payment enhancement codes

-- 1. tb_code_list

INSERT INTO tb_code_list (cl_id, cl_group, cl_label, cl_status) VALUES
(1, 'loc_name', 'CHENNAI', 1),
(2, 'loc_name', 'BENGALURU', 1),
(3, 'person_type', 'LOADMAN', 1),
(4, 'person_type', 'MECHANIC', 1),
(5, 'person_type', 'ADMIN', 1),
(6, 'person_type', 'CUSTOMER', 1),
(7, 'person_sex', 'FEMALE', 1),
(8, 'person_sex', 'MALE', 1),
(9, 'person_active', 'YES', 1),
(10, 'person_active', 'NO', 1),
(11, 'emp_type', 'LOADMAN', 1),
(12, 'emp_type', 'MECHANIC', 1),
(13, 'emp_type', 'ADMIN', 1),
(14, 'user_status', 'ACTIVE', 1),
(15, 'user_status', 'INACTIVE', 1),
(16, 'mch_status', 'ACTIVE', 1),
(17, 'mch_status', 'INACTIVE', 1),
(18, 'mch_status', 'MAINTENANCE', 1),
(19, 'item_category', 'BEVERAGES', 1),
(20, 'item_category', 'DRINK', 1),
(21, 'item_category', 'CHIPS', 1),
(22, 'item_category', 'CHOCOLATE', 1),
(23, 'crt_status', 'EMPTY', 1),
(24, 'crt_status', 'FILLED', 1),
(25, 'crt_status', 'CHECKOUT', 1),
(26, 'ord_status', 'CREATED', 1),
(27, 'ord_status', 'PAID', 1),
(28, 'ord_status', 'FAILED', 1),
(29, 'ord_status', 'DISPENSING', 1),
(30, 'ord_status', 'COMPLETED', 1),
(31, 'ord_status', 'CANCELLED', 1),
(32, 'oit_item_status', 'PENDING', 1),
(33, 'oit_item_status', 'PAID', 1),
(34, 'oit_item_status', 'DISPENSING', 1),
(35, 'oit_item_status', 'DISPENSED', 1),
(36, 'oit_item_status', 'FAILED', 1),
(37, 'oit_item_status', 'REFUNDED', 1),
(38, 'dsp_status', 'PENDING', 1),
(39, 'dsp_status', 'IN_PROGRESS', 1),
(40, 'dsp_status', 'SUCCESS', 1),
(41, 'dsp_status', 'FAILED', 1),
(42, 'dsp_status', 'RETRYING', 1),
(43, 'dsp_status', 'CANCELLED', 1),
(44, 'log_status', 'OPEN', 1),
(45, 'log_status', 'IN_PROGRESS', 1),
(46, 'log_status', 'ON_HOLD', 1),
(47, 'log_status', 'RESOLVED', 1),
(48, 'log_status', 'CLOSED', 1),
(49, 'pay_status', 'SUCCESS', 1),
(50, 'pay_status', 'PENDING', 1),
(51, 'pay_status', 'CANCELLED', 1),
(52, 'pay_status', 'FAILED', 1),
(53, 'pay_status', 'REFUNDED', 1),
(54, 'pay_payment_mode', 'UPI', 1),
(55, 'pay_payment_mode', 'NETBANKING', 1),
(56, 'pay_payment_mode', 'CARD', 1),
-- Additional payment status codes from enhancements
(57, 'pay_status', 'CREATED', 1),
(58, 'pay_status', 'INITIATED', 1),
(59, 'pay_status', 'TIMEOUT', 1),
(60, 'pay_reservation_status', 'RESERVED', 1),
(61, 'pay_reservation_status', 'RELEASED', 1),
(62, 'pay_reservation_status', 'CONFIRMED', 1);

-- 2. tb_location_master

INSERT INTO tb_location_master (
  loc_id,
  loc_name,
  location_created_at,
  location_updated_on,
  location_timestamp
) VALUES (
  1,
  1,
  '2025-01-01 10:00:00',
  '2025-01-01 10:00:00',
  '2025-01-01 10:00:00'
);
INSERT INTO tb_location_master (
  loc_id,
  loc_name,
  location_created_at,
  location_updated_on,
  location_timestamp
) VALUES (
  2,
  2,
  '2025-01-02 11:30:00',
  '2025-01-02 11:30:00',
  '2025-01-02 11:30:00'
);

-- 3. tb_organization

INSERT INTO tb_organization (
  org_id,
  org_name,
  org_loc_id,
  org_created_at,
  org_updated_on,
  org_timestamp
) VALUES (
  1,
  'Prominous Technologies',
  1,
  '2025-01-01 09:00:00',
  '2025-01-01 09:00:00',
  '2025-01-01 09:00:00'
);
INSERT INTO tb_organization (
  org_id,
  org_name,
  org_loc_id,
  org_created_at,
  org_updated_on,
  org_timestamp
) VALUES (
  2,
  'Vending Solutions India',
  2,
  '2025-01-02 10:30:00',
  '2025-01-02 10:30:00',
  '2025-01-02 10:30:00'
);

-- 4. tb_person_master

INSERT INTO tb_person_master (
  person_id,
  person_type,
  person_title,
  person_fname,
  person_mname,
  person_lname,
  person_sex,
  person_dob,
  person_uid,
  person_age,
  person_mobile,
  person_email,
  person_active,
  person_location,
  person_company,
  person_datereg,
  person_org_id,
  person_company_id,
  person_department_id,
  person_image_path,
  person_country_uid,
  person_created_at,
  person_updated_on,
  person_timestamp
) VALUES (
  1,
  3,
  0,
  'Ravi',
  'K',
  'Sharma',
  8,
  '1995-06-15',
  'EMP-LOAD-001',
  29,
  '9876543210',
  'ravi.sharma@example.com',
  9,
  1,
  1,
  '2025-01-05 09:00:00',
  1,
  1,
  101,
  '/images/ravi.png',
  'IN',
  '2025-01-05 09:00:00',
  '2025-01-05 09:00:00',
  '2025-01-05 09:00:00'
);
INSERT INTO tb_person_master (
  person_id,
  person_type,
  person_title,
  person_fname,
  person_mname,
  person_lname,
  person_sex,
  person_dob,
  person_uid,
  person_age,
  person_mobile,
  person_email,
  person_active,
  person_location,
  person_company,
  person_datereg,
  person_org_id,
  person_company_id,
  person_department_id,
  person_image_path,
  person_country_uid,
  person_created_at,
  person_updated_on,
  person_timestamp
) VALUES (
  2,
  6,
  0,
  'Anita',
  NULL,
  'Verma',
  7,
  '1998-11-20',
  'CUS-0001',
  26,
  '9123456780',
  'anita.verma@example.com',
  9,
  2,
  0,
  '2025-01-06 10:30:00',
  1,
  0,
  0,
  NULL,
  'IN',
  '2025-01-06 10:30:00',
  '2025-01-06 10:30:00',
  '2025-01-06 10:30:00'
);

-- 5. tb_department

INSERT INTO tb_department (
  dept_id,
  dept_name,
  dept_code,
  dept_description,
  dept_head_person_id,
  dept_org_id,
  dept_created_at,
  dept_updated_on,
  dept_timestamp
) VALUES (
  1,
  'Operations',
  'OPS',
  'Handles vending machine operations and loading activities',
  1,
  1,
  '2025-01-10 09:00:00',
  '2025-01-10 09:00:00',
  '2025-01-10 09:00:00'
);
INSERT INTO tb_department (
  dept_id,
  dept_name,
  dept_code,
  dept_description,
  dept_head_person_id,
  dept_org_id,
  dept_created_at,
  dept_updated_on,
  dept_timestamp
) VALUES (
  2,
  'Maintenance',
  'MNT',
  'Responsible for repair and preventive maintenance of vending machines',
  1,
  1,
  '2025-01-11 10:30:00',
  '2025-01-11 10:30:00',
  '2025-01-11 10:30:00'
);

-- 6. tb_employee_master

INSERT INTO tb_employee_master (
  emp_id,
  emp_person_id,
  emp_type,
  emp_grade,
  emp_doj,
  emp_dol,
  emp_mobile,
  emp_email,
  emp_password,
  emp_created_at,
  emp_updated_on,
  emp_timestamp
) VALUES (
  'EMP-001',
  1,
  11,
  1,
  '2024-06-01',
  NULL,
  '9876543210',
  'loadman.ravi@company.com',
  '$2a$10$abcdef1234567890hashedpassword',
  '2025-01-15 09:00:00',
  '2025-01-15 09:00:00',
  '2025-01-15 09:00:00'
);
INSERT INTO tb_employee_master (
  emp_id,
  emp_person_id,
  emp_type,
  emp_grade,
  emp_doj,
  emp_dol,
  emp_mobile,
  emp_email,
  emp_password,
  emp_created_at,
  emp_updated_on,
  emp_timestamp
) VALUES (
  'EMP-002',
  2,
  12,
  2,
  '2024-07-10',
  NULL,
  '9123456789',
  'mechanic.anita@company.com',
  '$2a$10$xyz987654321hashedpassword',
  '2025-01-16 10:30:00',
  '2025-01-16 10:30:00',
  '2025-01-16 10:30:00'
);

-- 7.  tb_customer_master

INSERT INTO tb_customer_master (
  cus_id,
  cus_person_id,
  cus_password,
  cus_mobile,
  cus_email,
  cus_created_at,
  cus_updated_on,
  cus_timestamp
) VALUES (
  'CUS-001',
  2,
  '$2a$10$abcdef1234567890hashedpassword',
  '9123456780',
  'anita.verma@example.com',
  '2025-01-20 09:15:00',
  '2025-01-20 09:15:00',
  '2025-01-20 09:15:00'
);
INSERT INTO tb_customer_master (
  cus_id,
  cus_person_id,
  cus_password,
  cus_mobile,
  cus_email,
  cus_created_at,
  cus_updated_on,
  cus_timestamp
) VALUES (
  'CUS-002',
  3,
  '$2a$10$xyz987654321hashedpassword',
  '9876501234',
  'rahul.kumar@example.com',
  '2025-01-21 10:45:00',
  '2025-01-21 10:45:00',
  '2025-01-21 10:45:00'
);

-- 8.  tb_user

INSERT INTO tb_user (
  user_id,
  user_person_id,
  user_org_id,
  user_name,
  user_email_id,
  user_password,
  user_mobile,
  user_status,
  user_created_at,
  user_updated_on,
  user_timestamp
) VALUES (
  1,
  1,
  1,
  'ravi.admin',
  'ravi.admin@company.com',
  '$2a$10$abcdef1234567890hashedpassword',
  '9876543210',
  14,
  '2025-01-25 09:00:00',
  '2025-01-25 09:00:00',
  '2025-01-25 09:00:00'
);
INSERT INTO tb_user (
  user_id,
  user_person_id,
  user_org_id,
  user_name,
  user_email_id,
  user_password,
  user_mobile,
  user_status,
  user_created_at,
  user_updated_on,
  user_timestamp
) VALUES (
  2,
  2,
  1,
  'anita.user',
  'anita.user@example.com',
  '$2a$10$xyz987654321hashedpassword',
  '9123456780',
  15,
  '2025-01-26 10:30:00',
  '2025-01-26 10:30:00',
  '2025-01-26 10:30:00'
);

-- 9. tb_vending_machines

INSERT INTO tb_vending_machines (
  mch_id,
  mch_serial_number,
  mch_org_id,
  mch_status,
  mch_last_restocked,
  mch_last_maintained,
  mch_created_at,
  mch_updated_on,
  mch_timestamp
) VALUES (
  1,
  'VM-CHN-001',
  1,
  16,
  '2025-01-28 08:30:00',
  '2025-01-20 14:00:00',
  '2025-01-15 09:00:00',
  '2025-01-28 08:30:00',
  '2025-01-28 08:30:00'
);
INSERT INTO tb_vending_machines (
  mch_id,
  mch_serial_number,
  mch_org_id,
  mch_status,
  mch_last_restocked,
  mch_last_maintained,
  mch_created_at,
  mch_updated_on,
  mch_timestamp
) VALUES (
  2,
  'VM-BLR-002',
  1,
  18,
  '2025-01-18 11:15:00',
  '2025-01-27 16:45:00',
  '2025-01-18 10:00:00',
  '2025-01-27 16:45:00',
  '2025-01-27 16:45:00'
);

-- 10. tb_vm_location 

INSERT INTO tb_vm_location (
  vm_loc_id,
  vm_mch_id,
  vm_loc_id_ref,
  vm_date_of_installation,
  vm_date_of_removal,
  vm_loc_info,
  vm_created_at,
  vm_updated_on,
  vm_timestamp
) VALUES (
  1,
  1,
  1,
  '2025-01-15',
  NULL,
  'Installed at Chennai Central Metro Station',
  '2025-01-15 09:30:00',
  '2025-01-15 09:30:00',
  '2025-01-15 09:30:00'
);
INSERT INTO tb_vm_location (
  vm_loc_id,
  vm_mch_id,
  vm_loc_id_ref,
  vm_date_of_installation,
  vm_date_of_removal,
  vm_loc_info,
  vm_created_at,
  vm_updated_on,
  vm_timestamp
) VALUES (
  2,
  2,
  2,
  '2025-01-18',
  NULL,
  'Installed at Bengaluru IT Park – Block A',
  '2025-01-18 10:00:00',
  '2025-01-18 10:00:00',
  '2025-01-18 10:00:00'
);

-- 11. tb_items

INSERT INTO tb_items (
  item_id,
  item_name,
  item_description,
  item_image_url,
  item_category,
  item_gst_percentage,
  item_hsn_code,
  item_tax_rate,
  item_created_at,
  item_updated_on,
  item_timestamp
) VALUES (
  1,
  'Mineral Water Bottle',
  '500ml packaged drinking water',
  'https://example.com/images/water_500ml.png',
  19,
  18.00,
  '220110',
  18.00,
  '2025-02-01 09:00:00',
  '2025-02-01 09:00:00',
  '2025-02-01 09:00:00'
);
INSERT INTO tb_items (
  item_id,
  item_name,
  item_description,
  item_image_url,
  item_category,
  item_gst_percentage,
  item_hsn_code,
  item_tax_rate,
  item_created_at,
  item_updated_on,
  item_timestamp
) VALUES (
  2,
  'Potato Chips',
  'Salted potato chips – 50g pack',
  'https://example.com/images/chips_50g.png',
  21,
  12.00,
  '190590',
  12.00,
  '2025-02-01 09:30:00',
  '2025-02-01 09:30:00',
  '2025-02-01 09:30:00'
);
INSERT INTO tb_items (
  item_id,
  item_name,
  item_description,
  item_image_url,
  item_category,
  item_gst_percentage,
  item_hsn_code,
  item_tax_rate,
  item_created_at,
  item_updated_on,
  item_timestamp
) VALUES (
  3,
  'Cola Drink',
  '330ml cola carbonated drink',
  'https://example.com/images/cola_330ml.png',
  20,
  18.00,
  '220110',
  18.00,
  '2025-02-01 10:00:00',
  '2025-02-01 10:00:00',
  '2025-02-01 10:00:00'
);
INSERT INTO tb_items (
  item_id,
  item_name,
  item_description,
  item_image_url,
  item_category,
  item_gst_percentage,
  item_hsn_code,
  item_tax_rate,
  item_created_at,
  item_updated_on,
  item_timestamp
) VALUES (
  4,
  'Chocolate Bar',
  'Milk chocolate bar - 100g',
  'https://example.com/images/chocolate_100g.png',
  22,
  18.00,
  '180632',
  18.00,
  '2025-02-01 10:30:00',
  '2025-02-01 10:30:00',
  '2025-02-01 10:30:00'
);

-- 12. tb_rate_card_master

INSERT INTO tb_rate_card_master (
  rcm_id,
  rcm_person_id,
  rcm_vending_machine_id,
  rcm_item_id,
  rcm_loc_id,
  rcm_item_price,
  rcm_effective_price_from,
  rcm_effective_price_to,
  rcm_created_at,
  rcm_updated_on,
  rcm_timestamp
) VALUES (
  1,
  1,
  1,
  1,
  1,
  20.00,
  '2025-02-01',
  NULL,
  '2025-02-01 10:00:00',
  '2025-02-01 10:00:00',
  '2025-02-01 10:00:00'
);
INSERT INTO tb_rate_card_master (
  rcm_id,
  rcm_person_id,
  rcm_vending_machine_id,
  rcm_item_id,
  rcm_loc_id,
  rcm_item_price,
  rcm_effective_price_from,
  rcm_effective_price_to,
  rcm_created_at,
  rcm_updated_on,
  rcm_timestamp
) VALUES (
  2,
  1,
  1,
  2,
  1,
  35.00,
  '2025-02-01',
  NULL,
  '2025-02-01 10:30:00',
  '2025-02-01 10:30:00',
  '2025-02-01 10:30:00'
);
INSERT INTO tb_rate_card_master (
  rcm_id,
  rcm_person_id,
  rcm_vending_machine_id,
  rcm_item_id,
  rcm_loc_id,
  rcm_item_price,
  rcm_effective_price_from,
  rcm_effective_price_to,
  rcm_created_at,
  rcm_updated_on,
  rcm_timestamp
) VALUES (
  3,
  1,
  1,
  3,
  1,
  25.00,
  '2025-02-01',
  NULL,
  '2025-02-01 11:00:00',
  '2025-02-01 11:00:00',
  '2025-02-01 11:00:00'
);
INSERT INTO tb_rate_card_master (
  rcm_id,
  rcm_person_id,
  rcm_vending_machine_id,
  rcm_item_id,
  rcm_loc_id,
  rcm_item_price,
  rcm_effective_price_from,
  rcm_effective_price_to,
  rcm_created_at,
  rcm_updated_on,
  rcm_timestamp
) VALUES (
  4,
  1,
  1,
  4,
  1,
  40.00,
  '2025-02-01',
  NULL,
  '2025-02-01 11:30:00',
  '2025-02-01 11:30:00',
  '2025-02-01 11:30:00'
);

-- 13. tb_machine_slots

INSERT INTO tb_machine_slots (
  slt_id,
  slt_vending_machine_id,
  slt_slot_number,
  slt_max_capacity,
  slt_rotations,
  slt_item_id,
  slt_created_at,
  slt_updated_on,
  slt_timestamp
) VALUES (
  1,
  1,
  1,
  12,
  0,
  1,
  '2025-02-05 09:00:00',
  '2025-02-05 09:00:00',
  '2025-02-05 09:00:00'
);
INSERT INTO tb_machine_slots (
  slt_id,
  slt_vending_machine_id,
  slt_slot_number,
  slt_max_capacity,
  slt_rotations,
  slt_item_id,
  slt_created_at,
  slt_updated_on,
  slt_timestamp
) VALUES (
  2,
  1,
  2,
  15,
  0,
  2,
  '2025-02-05 10:00:00',
  '2025-02-05 10:00:00',
  '2025-02-05 10:00:00'
);
INSERT INTO tb_machine_slots (
  slt_id,
  slt_vending_machine_id,
  slt_slot_number,
  slt_max_capacity,
  slt_rotations,
  slt_item_id,
  slt_created_at,
  slt_updated_on,
  slt_timestamp
) VALUES (
  3,
  1,
  3,
  10,
  0,
  3,
  '2025-02-05 11:00:00',
  '2025-02-05 11:00:00',
  '2025-02-05 11:00:00'
);
INSERT INTO tb_machine_slots (
  slt_id,
  slt_vending_machine_id,
  slt_slot_number,
  slt_max_capacity,
  slt_rotations,
  slt_item_id,
  slt_created_at,
  slt_updated_on,
  slt_timestamp
) VALUES (
  4,
  1,
  4,
  8,
  0,
  4,
  '2025-02-05 11:30:00',
  '2025-02-05 11:30:00',
  '2025-02-05 11:30:00'
);

-- 14. tb_vm_inventory_master

INSERT INTO tb_vm_inventory_master (
  vmi_id,
  vmi_slt_id,
  vmi_slt_quantity,
  vmi_vending_machine_id,
  vmi_last_vending_date,
  vmi_last_loading_date,
  vmi_last_dispense_date,
  vmi_created_at,
  vmi_updated_on,
  vmi_timestamp
) VALUES (
  1,
  1,
  8,
  1,
  '2025-02-06 10:15:00',
  '2025-02-05 09:30:00',
  '2025-02-06 10:15:00',
  '2025-02-06 10:15:00',
  '2025-02-06 10:15:00',
  '2025-02-06 10:15:00'
);
INSERT INTO tb_vm_inventory_master (
  vmi_id,
  vmi_slt_id,
  vmi_slt_quantity,
  vmi_vending_machine_id,
  vmi_last_vending_date,
  vmi_last_loading_date,
  vmi_last_dispense_date,
  vmi_created_at,
  vmi_updated_on,
  vmi_timestamp
) VALUES (
  2,
  2,
  12,
  1,
  '2025-02-06 11:00:00',
  '2025-02-05 10:00:00',
  '2025-02-06 11:00:00',
  '2025-02-06 11:00:00',
  '2025-02-06 11:00:00',
  '2025-02-06 11:00:00'
);
INSERT INTO tb_vm_inventory_master (
  vmi_id,
  vmi_slt_id,
  vmi_slt_quantity,
  vmi_vending_machine_id,
  vmi_last_vending_date,
  vmi_last_loading_date,
  vmi_last_dispense_date,
  vmi_created_at,
  vmi_updated_on,
  vmi_timestamp
) VALUES (
  3,
  3,
  6,
  1,
  '2025-02-06 09:30:00',
  '2025-02-05 11:00:00',
  '2025-02-06 09:30:00',
  '2025-02-06 09:30:00',
  '2025-02-06 09:30:00',
  '2025-02-06 09:30:00'
);
INSERT INTO tb_vm_inventory_master (
  vmi_id,
  vmi_slt_id,
  vmi_slt_quantity,
  vmi_vending_machine_id,
  vmi_last_vending_date,
  vmi_last_loading_date,
  vmi_last_dispense_date,
  vmi_created_at,
  vmi_updated_on,
  vmi_timestamp
) VALUES (
  4,
  4,
  4,
  1,
  '2025-02-06 08:45:00',
  '2025-02-05 11:30:00',
  '2025-02-06 08:45:00',
  '2025-02-06 08:45:00',
  '2025-02-06 08:45:00',
  '2025-02-06 08:45:00'
);

-- 15. tb_cart

INSERT INTO tb_cart (
  crt_id,
  crt_session_id,
  crt_machine_id,
  crt_total_pieces,
  crt_total_amount,
  crt_status,
  crt_created_at,
  crt_updated_on,
  crt_timestamp
) VALUES (
  1,
  'session_abc123def456',
  1,
  0,
  0.00,
  23,
  '2025-02-07 09:00:00',
  '2025-02-07 09:00:00',
  '2025-02-07 09:00:00'
);
INSERT INTO tb_cart (
  crt_id,
  crt_session_id,
  crt_machine_id,
  crt_total_pieces,
  crt_total_amount,
  crt_status,
  crt_created_at,
  crt_updated_on,
  crt_timestamp
) VALUES (
  2,
  'session_xyz789uvw012',
  2,
  3,
  105.00,
  24,
  '2025-02-07 10:15:00',
  '2025-02-07 10:20:00',
  '2025-02-07 10:20:00'
);

-- 16. tb_cart_items

INSERT INTO tb_cart_items (
  cit_id,
  cit_cart_id,
  cit_item_id,
  cit_quantity,
  cit_unit_price,
  cit_tax_rate,
  cit_total_amount,
  cit_created_at,
  cit_updated_on,
  cit_timestamp
) VALUES (
  1,
  2,
  1,
  2,
  20.00,
  18.00,
  47.20,
  '2025-02-07 10:20:00',
  '2025-02-07 10:20:00',
  '2025-02-07 10:20:00'
);
INSERT INTO tb_cart_items (
  cit_id,
  cit_cart_id,
  cit_item_id,
  cit_quantity,
  cit_unit_price,
  cit_tax_rate,
  cit_total_amount,
  cit_created_at,
  cit_updated_on,
  cit_timestamp
) VALUES (
  2,
  2,
  2,
  1,
  35.00,
  12.00,
  39.20,
  '2025-02-07 10:21:00',
  '2025-02-07 10:21:00',
  '2025-02-07 10:21:00'
);

-- 17.  tb_orders

INSERT INTO tb_orders (
  ord_id,
  ord_session_id,
  ord_machine_id,
  ord_cart_id,
  ord_paid_status,
  ord_total_quantity,
  ord_total_amount,
  ord_status,
  ord_payment_reference,
  ord_created_at,
  ord_updated_on,
  ord_timestamp
) VALUES (
  1,
  'session_abc123def456',
  1,
  2,
  0,
  3,
  86.40,
  26,
  NULL,
  '2025-02-07 10:25:00',
  '2025-02-07 10:25:00',
  '2025-02-07 10:25:00'
);
INSERT INTO tb_orders (
  ord_id,
  ord_session_id,
  ord_machine_id,
  ord_cart_id,
  ord_paid_status,
  ord_total_quantity,
  ord_total_amount,
  ord_status,
  ord_payment_reference,
  ord_created_at,
  ord_updated_on,
  ord_timestamp
) VALUES (
  2,
  'session_xyz789uvw012',
  2,
  2,
  1,
  3,
  86.40,
  27,
  'RAZORPAY_PAY_987654321',
  '2025-02-07 10:30:00',
  '2025-02-07 10:32:00',
  '2025-02-07 10:32:00'
);

-- 18. tb_order_items

INSERT INTO tb_order_items (
  oit_id,
  oit_order_id,
  oit_slot_id,
  oit_item_id,
  oit_item_status,
  oit_unit_price,
  oit_total_quantity,
  oit_total_amount,
  oit_created_at,
  oit_updated_on,
  oit_timestamp
) VALUES (
  1,
  1,
  1,
  1,
  32,
  20.00,
  2,
  47.20,
  '2025-02-07 10:26:00',
  '2025-02-07 10:26:00',
  '2025-02-07 10:26:00'
);
INSERT INTO tb_order_items (
  oit_id,
  oit_order_id,
  oit_slot_id,
  oit_item_id,
  oit_item_status,
  oit_unit_price,
  oit_total_quantity,
  oit_total_amount,
  oit_created_at,
  oit_updated_on,
  oit_timestamp
) VALUES (
  2,
  2,
  2,
  2,
  33,
  35.00,
  1,
  39.20,
  '2025-02-07 10:33:00',
  '2025-02-07 10:33:00',
  '2025-02-07 10:33:00'
);

-- 19. tb_dispense_logs

INSERT INTO tb_dispense_logs (
  dsp_id,
  dsp_order_id,
  dsp_slot_id,
  dsp_machine_id,
  dsp_quantity,
  dsp_status,
  dsp_created_at,
  dsp_updated_on,
  dsp_timestamp
) VALUES (
  1,
  2,
  1,
  1,
  1,
  39,
  '2025-02-07 10:35:00',
  '2025-02-07 10:35:00',
  '2025-02-07 10:35:00'
);
INSERT INTO tb_dispense_logs (
  dsp_id,
  dsp_order_id,
  dsp_slot_id,
  dsp_machine_id,
  dsp_quantity,
  dsp_status,
  dsp_created_at,
  dsp_updated_on,
  dsp_timestamp
) VALUES (
  2,
  2,
  1,
  1,
  1,
  40,
  '2025-02-07 10:36:30',
  '2025-02-07 10:36:30',
  '2025-02-07 10:36:30'
);

-- 20. tb_maintenance_logs

INSERT INTO tb_maintenance_logs (
  log_id,
  log_machine_id,
  log_mechanic_id,
  log_issue,
  log_status,
  log_created_at,
  log_updated_on,
  log_timestamp
) VALUES (
  1,
  1,
  1,
  'Machine not dispensing items from slot 1',
  44,
  '2025-02-08 09:00:00',
  '2025-02-08 09:00:00',
  '2025-02-08 09:00:00'
);
INSERT INTO tb_maintenance_logs (
  log_id,
  log_machine_id,
  log_mechanic_id,
  log_issue,
  log_status,
  log_created_at,
  log_updated_on,
  log_timestamp
) VALUES (
  2,
  2,
  1,
  'Cooling unit failure fixed and machine restarted',
  48,
  '2025-02-08 10:30:00',
  '2025-02-08 12:15:00',
  '2025-02-08 12:15:00'
);

-- 21. tb_payments

INSERT INTO tb_payments (
  pay_id,
  pay_session_id,
  pay_machine_id,
  pay_order_id,
  pay_total_amount,
  pay_status,
  pay_payment_mode,
  pay_transaction_reference,
  pay_remarks,
  pay_idempotency_key,
  pay_gateway_payment_id,
  pay_reservation_id,
  pay_initiated_at,
  pay_completed_at,
  pay_created_at,
  pay_updated_on,
  pay_timestamp
) VALUES (
  1,
  'session_xyz789uvw012',
  2,
  2,
  86.40,
  49,
  54,
  'RAZORPAY_TXN_123456789',
  'Payment successful via Razorpay UPI',
  'IDEMP_123456789',
  'RAZORPAY_PAY_987654321',
  'RESERVE_987654321',
  '2025-02-07 10:30:00',
  '2025-02-07 10:34:00',
  '2025-02-07 10:34:00',
  '2025-02-07 10:34:00',
  '2025-02-07 10:34:00'
);
INSERT INTO tb_payments (
  pay_id,
  pay_session_id,
  pay_machine_id,
  pay_order_id,
  pay_total_amount,
  pay_status,
  pay_payment_mode,
  pay_transaction_reference,
  pay_remarks,
  pay_idempotency_key,
  pay_reservation_id,
  pay_initiated_at,
  pay_created_at,
  pay_updated_on,
  pay_timestamp
) VALUES (
  2,
  'session_abc123def456',
  1,
  1,
  86.40,
  50,
  55,
  'BANK_TXN_PENDING_98765',
  'Netbanking payment initiated, awaiting confirmation',
  'IDEMP_987654321',
  'RESERVE_123456789',
  '2025-02-07 10:28:00',
  '2025-02-07 10:28:00',
  '2025-02-07 10:28:00',
  '2025-02-07 10:28:00'
);

-- 22. tb_temp_users

INSERT INTO tb_temp_users (
  temp_id,
  temp_session_id,
  temp_name,
  temp_email,
  temp_mobile,
  temp_device_id,
  temp_created_at
) VALUES (
  1,
  'session_abc123def456',
  'John Doe',
  'john.doe@example.com',
  '9876543210',
  'APP-UUID-12345',
  '2025-02-07 09:00:00'
);
INSERT INTO tb_temp_users (
  temp_id,
  temp_session_id,
  temp_name,
  temp_email,
  temp_mobile,
  temp_device_id,
  temp_created_at
) VALUES (
  2,
  'session_xyz789uvw012',
  'Jane Smith',
  'jane.smith@example.com',
  '9123456780',
  'APP-UUID-67890',
  '2025-02-07 10:15:00'
);

-- 23. tb_inventory_reservations (Sample data for payment flow)

INSERT INTO tb_inventory_reservations (
  ir_id,
  ir_reservation_id,
  ir_order_id,
  ir_slot_id,
  ir_reserved_quantity,
  ir_status,
  ir_created_at,
  ir_expires_at,
  ir_confirmed_at,
  ir_released_at
) VALUES (
  1,
  'RESERVE_123456789',
  1,
  1,
  2,
  60,
  '2025-02-07 10:28:00',
  '2025-02-07 10:43:00',
  '2025-02-07 10:32:00',
  NULL
);
INSERT INTO tb_inventory_reservations (
  ir_id,
  ir_reservation_id,
  ir_order_id,
  ir_slot_id,
  ir_reserved_quantity,
  ir_status,
  ir_created_at,
  ir_expires_at,
  ir_confirmed_at,
  ir_released_at
) VALUES (
  2,
  'RESERVE_987654321',
  2,
  2,
  1,
  62,
  '2025-02-07 10:30:00',
  '2025-02-07 10:45:00',
  '2025-02-07 10:34:00',
  NULL
);

-- 24. tb_payment_audit_log (Sample audit trail)

INSERT INTO tb_payment_audit_log (
  pal_id,
  pal_payment_id,
  pal_action,
  pal_old_status,
  pal_new_status,
  pal_reason,
  pal_gateway_response,
  pal_created_at
) VALUES (
  1,
  1,
  'PAYMENT_INITIATED',
  NULL,
  57,
  'Payment initiated via Razorpay UPI',
  '{"status": "created", "payment_id": "RAZORPAY_PAY_987654321"}',
  '2025-02-07 10:30:00'
);
INSERT INTO tb_payment_audit_log (
  pal_id,
  pal_payment_id,
  pal_action,
  pal_old_status,
  pal_new_status,
  pal_reason,
  pal_gateway_response,
  pal_created_at
) VALUES (
  2,
  1,
  'PAYMENT_COMPLETED',
  57,
  49,
  'Payment successfully completed',
  '{"status": "success", "transaction_id": "RAZORPAY_TXN_123456789"}',
  '2025-02-07 10:34:00'
);
