<<<<<<< HEAD
1️⃣ tb_code_list
INSERT INTO tb_code_list (cl_id, cl_group, cl_label, cl_status, cl_order) VALUES
(1,'loc_name','CHENNAI',1,1),
(2,'loc_name','BENGALURU',1,2),
(3,'person_type','LOADMAN',1,3),
(4,'person_type','MECHANIC',1,4),
(5,'person_type','ADMIN',1,5),
(6,'person_type','CUSTOMER',1,6),
(7,'person_sex','FEMALE',1,7),
(8,'person_sex','MALE',1,8),
(9,'person_active','YES',1,9),
(10,'person_active','NO',1,10),
(11,'emp_type','LOADMAN',1,11),
(12,'emp_type','MECHANIC',1,12),
(13,'emp_type','ADMIN',1,13),
(14,'user_status','ACTIVE',1,14),
(15,'user_status','INACTIVE',1,15),
(16,'mch_status','ACTIVE',1,16),
(17,'mch_status','INACTIVE',1,17),
(18,'mch_status','MAINTENANCE',1,18),
(19,'item_category','BEVERAGES',1,19),
(20,'item_category','DRINK',1,20),
(21,'item_category','CHIPS',1,21),
(22,'item_category','CHOCOLATE',1,22),
(23,'crt_status','EMPTY',1,23),
(24,'crt_status','FILLED',1,24),
(25,'crt_status','CHECKOUT',1,25),
(26,'ord_status','CREATED',1,26),
(27,'ord_status','PAID',1,27),
(28,'ord_status','FAILED',1,28),
(29,'ord_status','DISPENSING',1,29),
(30,'ord_status','COMPLETED',1,30),
(31,'ord_status','CANCELLED',1,31),
(32,'oit_item_status','PENDING',1,32),
(33,'oit_item_status','PAID',1,33),
(34,'oit_item_status','DISPENSING',1,34),
(35,'oit_item_status','DISPENSED',1,35),
(36,'oit_item_status','FAILED',1,36),
(37,'oit_item_status','REFUNDED',1,37),
(38,'dsp_status','PENDING',1,38),
(39,'dsp_status','IN_PROGRESS',1,39),
(40,'dsp_status','SUCCESS',1,40),
(41,'dsp_status','FAILED',1,41),
(42,'dsp_status','RETRYING',1,42),
(43,'dsp_status','CANCELLED',1,43),
(44,'log_status','OPEN',1,44),
(45,'log_status','IN_PROGRESS',1,45),
(46,'log_status','ON_HOLD',1,46),
(47,'log_status','RESOLVED',1,47),
(48,'log_status','CLOSED',1,48),
(49,'pay_status','SUCCESS',1,49),
(50,'pay_status','PENDING',1,50),
(51,'pay_status','CANCELLED',1,51),
(52,'pay_status','FAILED',1,52),
(53,'pay_status','REFUNDED',1,53),
(54,'pay_payment_mode','UPI',1,54),
(55,'pay_payment_mode','NETBANKING',1,55),
(56,'pay_payment_mode','CARD',1,56);

2️⃣ tb_location_master
INSERT INTO tb_location_master VALUES
(1,1,'2025-01-01 09:00:00','2025-01-01 09:00:00','2025-01-01 09:00:00'),
(2,2,'2025-01-02 09:00:00','2025-01-02 09:00:00','2025-01-02 09:00:00');

3️⃣ tb_organization
INSERT INTO tb_organization VALUES
(1,'Prominous Technologies',1,'2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00'),
(2,'SmartVend Pvt Ltd',2,'2025-01-02 10:00:00','2025-01-02 10:00:00','2025-01-02 10:00:00');
=======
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
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

4️⃣ tb_person_master
INSERT INTO tb_person_master VALUES
(1,3,0,'Ravi',NULL,'Sharma',8,'1995-06-15','EMP-001',29,'9876543210',9,0,0,'2025-01-03 09:00:00',1,0,0,NULL,'IN','2025-01-03 09:00:00','2025-01-03 09:00:00','2025-01-03 09:00:00'),
(2,6,0,'Anita',NULL,'Verma',7,'1998-11-20','CUS-001',26,'9123456789',9,0,0,'2025-01-04 09:00:00',1,0,0,NULL,'IN','2025-01-04 09:00:00','2025-01-04 09:00:00','2025-01-04 09:00:00');

<<<<<<< HEAD
5️⃣ tb_department
INSERT INTO tb_department VALUES
(1,'Operations','OPS','Vending operations',1,1,'2025-01-05 09:00:00','2025-01-05 09:00:00','2025-01-05 09:00:00'),
(2,'Finance','FIN','Payments & billing',1,2,'2025-01-06 09:00:00','2025-01-06 09:00:00','2025-01-06 09:00:00');
=======
-- 3. tb_organization
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

6️⃣ tb_employee_master
INSERT INTO tb_employee_master VALUES
('EMP-001',1,11,1,'2022-01-01',NULL,'9876543210','ravi@company.com','HASH1','2025-01-07 09:00:00','2025-01-07 09:00:00','2025-01-07 09:00:00'),
('EMP-002',1,12,2,'2023-01-01',NULL,'9876500000','ravi.m@company.com','HASH2','2025-01-08 09:00:00','2025-01-08 09:00:00','2025-01-08 09:00:00');

<<<<<<< HEAD
7️⃣ tb_customer_master
INSERT INTO tb_customer_master VALUES
('CUS-001',2,'CUSHASH1','9123456789','anita@example.com','2025-01-09 09:00:00','2025-01-09 09:00:00','2025-01-09 09:00:00'),
('CUS-002',2,'CUSHASH2','9123000000','anita.v@example.com','2025-01-10 09:00:00','2025-01-10 09:00:00','2025-01-10 09:00:00');
=======
-- 4. tb_person_master
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

8️⃣ tb_user
INSERT INTO tb_user VALUES
(1,1,1,'ravi.admin','admin@company.com','USERHASH1','9876543210',14,'2025-01-11 09:00:00','2025-01-11 09:00:00','2025-01-11 09:00:00'),
(2,1,2,'ravi.finance','finance@company.com','USERHASH2','9876500000',14,'2025-01-12 09:00:00','2025-01-12 09:00:00','2025-01-12 09:00:00');

<<<<<<< HEAD
9️⃣ tb_vending_machines
INSERT INTO tb_vending_machines VALUES
(1,'CHN001',1,16,'2025-01-13 09:00:00','2025-01-13 09:00:00','2025-01-13 09:00:00','2025-01-13 09:00:00','2025-01-13 09:00:00'),
(2,'BLR001',2,16,'2025-01-14 09:00:00','2025-01-14 09:00:00','2025-01-14 09:00:00','2025-01-14 09:00:00','2025-01-14 09:00:00');
=======
-- 5. tb_department
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

🔟 tb_vm_location
INSERT INTO tb_vm_location VALUES
(1,1,1,'2025-01-15',NULL,'Chennai Central Metro',1,'2025-01-15 09:00:00','2025-01-15 09:00:00','2025-01-15 09:00:00'),
(2,2,2,'2025-01-16',NULL,'Bengaluru IT Park',1,'2025-01-16 09:00:00','2025-01-16 09:00:00','2025-01-16 09:00:00');

<<<<<<< HEAD
1️⃣1️⃣ tb_machine_slots
INSERT INTO tb_machine_slots VALUES
(1,1,1,10,0,'2025-01-17 09:00:00','2025-01-17 09:00:00','2025-01-17 09:00:00'),
(2,2,1,12,0,'2025-01-18 09:00:00','2025-01-18 09:00:00','2025-01-18 09:00:00');
=======
-- 6. tb_employee_master
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

1️⃣2️⃣ tb_vm_inventory_master
INSERT INTO tb_vm_inventory_master VALUES
(1,1,8,1,'2025-01-19 10:00:00','2025-01-19 08:00:00','2025-01-19 10:05:00','2025-01-19 08:00:00','2025-01-19 10:05:00','2025-01-19 10:05:00'),
(2,2,10,2,'2025-01-20 11:00:00','2025-01-20 09:00:00','2025-01-20 11:03:00','2025-01-20 09:00:00','2025-01-20 11:03:00','2025-01-20 11:03:00');

<<<<<<< HEAD
1️⃣3️⃣ tb_items
INSERT INTO tb_items VALUES
(1,'Mineral Water','Packaged drinking water',NULL,19,18.00,'220110',18.00,'2025-01-21 09:00:00','2025-01-21 09:00:00','2025-01-21 09:00:00'),
(2,'Potato Chips','Salted potato chips',NULL,21,12.00,'190590',12.00,'2025-01-22 09:00:00','2025-01-22 09:00:00','2025-01-22 09:00:00');
=======
-- 7.  tb_customer_master
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

1️⃣4️⃣ tb_rate_card_master
INSERT INTO tb_rate_card_master VALUES
(1,1,1,1,1,20.00,'2025-01-01',NULL,'2025-01-10 09:00:00','2025-01-10 09:00:00','2025-01-10 09:00:00'),
(2,1,2,2,2,35.00,'2025-01-05',NULL,'2025-01-12 09:00:00','2025-01-12 09:00:00','2025-01-12 09:00:00');

<<<<<<< HEAD
1️⃣5️⃣ tb_cart
INSERT INTO tb_cart VALUES
(1,1,1,2,47.20,24,'2025-01-23 09:00:00','2025-01-23 09:00:00','2025-01-23 09:00:00'),
(2,2,2,1,39.20,24,'2025-01-24 09:00:00','2025-01-24 09:00:00','2025-01-24 09:00:00');
=======
-- 8.  tb_user
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

1️⃣6️⃣ tb_cart_items
INSERT INTO tb_cart_items VALUES
(1,1,1,2,20.00,18.00,47.20,'2025-01-23 09:05:00','2025-01-23 09:05:00','2025-01-23 09:05:00'),
(2,2,2,1,35.00,12.00,39.20,'2025-01-24 09:05:00','2025-01-24 09:05:00','2025-01-24 09:05:00');

<<<<<<< HEAD
1️⃣7️⃣ tb_orders
INSERT INTO tb_orders VALUES
(1,1,1,1,1,2,47.20,27,'PAYREF-001','2025-01-25 09:00:00','2025-01-25 09:00:00','2025-01-25 09:00:00'),
(2,2,2,2,1,1,39.20,27,'PAYREF-002','2025-01-26 09:00:00','2025-01-26 09:00:00','2025-01-26 09:00:00');
=======
-- 9. tb_vending_machines
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

1️⃣8️⃣ tb_order_items
INSERT INTO tb_order_items VALUES
(1,1,1,1,33,20.00,2,47.20,'2025-01-25 09:02:00','2025-01-25 09:02:00','2025-01-25 09:02:00'),
(2,2,2,2,33,35.00,1,39.20,'2025-01-26 09:02:00','2025-01-26 09:02:00','2025-01-26 09:02:00');

<<<<<<< HEAD
1️⃣9️⃣ tb_dispense_logs
INSERT INTO tb_dispense_logs VALUES
(1,1,1,1,2,40,'2025-01-25 09:05:00','2025-01-25 09:05:00','2025-01-25 09:05:00'),
(2,2,2,2,1,40,'2025-01-26 09:05:00','2025-01-26 09:05:00','2025-01-26 09:05:00');
=======
-- 10. tb_vm_location 
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

2️⃣0️⃣ tb_maintenance_logs
INSERT INTO tb_maintenance_logs VALUES
(1,1,1,'Motor jam in slot 1',44,'2025-01-27 09:00:00','2025-01-27 09:00:00','2025-01-27 09:00:00'),
(2,2,1,'Display issue',44,'2025-01-28 09:00:00','2025-01-28 09:00:00','2025-01-28 09:00:00');

<<<<<<< HEAD
2️⃣1️⃣ tb_payments
INSERT INTO tb_payments VALUES
(1,1,1,1,47.20,49,54,'RZP-TXN-001','Payment success','ATT-001','RZP_PAY_001',NULL,NULL,0.00,NULL,0,NULL,'RES-001',1,'2025-01-25 08:55:00','2025-01-25 08:56:00','2025-01-25 09:00:00','2025-01-25 09:00:00','2025-01-25 09:00:00','2025-01-25 09:00:00'),
(2,2,2,2,39.20,49,54,'RZP-TXN-002','Payment success','ATT-002','RZP_PAY_002',NULL,NULL,0.00,NULL,0,NULL,'RES-002',1,'2025-01-26 08:55:00','2025-01-26 08:56:00','2025-01-26 09:00:00','2025-01-26 09:00:00','2025-01-26 09:00:00','2025-01-26 09:00:00');
=======
-- 11. tb_items
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce

2️⃣2️⃣ tb_temp_users
INSERT INTO tb_temp_users VALUES
(1,'TMP-SESSION-001','Guest User 1',NULL,'9000000001','DEVICE-001',1,'2025-01-29 09:00:00'),
(2,'TMP-SESSION-002','Guest User 2',NULL,'9000000002','DEVICE-002',1,'2025-01-30 09:00:00');

<<<<<<< HEAD
2️⃣3️⃣ tb_payment_audit_log
INSERT INTO tb_payment_audit_log VALUES
(1,1,'PAYMENT_SUCCESS',50,49,'UPI payment confirmed',NULL,'2025-01-25 09:01:00'),
(2,2,'PAYMENT_SUCCESS',50,49,'UPI payment confirmed',NULL,'2025-01-26 09:01:00');
=======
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
  2,
  2,
  2,
  35.00,
  '2025-02-01',
  NULL,
  '2025-02-01 10:30:00',
  '2025-02-01 10:30:00',
  '2025-02-01 10:30:00'
);

-- 13. tb_machine_slots

INSERT INTO tb_machine_slots (
  slt_id,
  slt_vending_machine_id,
  slt_slot_number,
  slt_max_capacity,
  slt_rotations,
  slt_created_at,
  slt_updated_on,
  slt_timestamp
) VALUES (
  1,
  1,
  1,
  12,
  0,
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
  slt_created_at,
  slt_updated_on,
  slt_timestamp
) VALUES (
  2,
  2,
  2,
  15,
  0,
  '2025-02-05 10:00:00',
  '2025-02-05 10:00:00',
  '2025-02-05 10:00:00'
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
  2,
  '2025-02-06 11:00:00',
  '2025-02-05 10:00:00',
  '2025-02-06 11:00:00',
  '2025-02-06 11:00:00',
  '2025-02-06 11:00:00',
  '2025-02-06 11:00:00'
);

-- 15. tb_cart

INSERT INTO tb_cart (
  crt_id,
  crt_user_id,
  crt_machine_id,
  crt_total_pieces,
  crt_total_amount,
  crt_status,
  crt_created_at,
  crt_updated_on,
  crt_timestamp
) VALUES (
  1,
  1,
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
  crt_user_id,
  crt_machine_id,
  crt_total_pieces,
  crt_total_amount,
  crt_status,
  crt_created_at,
  crt_updated_on,
  crt_timestamp
) VALUES (
  2,
  2,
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
  ord_user_id,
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
  1,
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
  ord_user_id,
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
  2,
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
  pay_user_id,
  pay_machine_id,
  pay_order_id,
  pay_total_amount,
  pay_status,
  pay_payment_mode,
  pay_transaction_reference,
  pay_remarks,
  pay_created_at,
  pay_updated_on,
  pay_timestamp
) VALUES (
  1,
  2,
  2,
  2,
  86.40,
  49,
  54,
  'RAZORPAY_TXN_123456789',
  'Payment successful via Razorpay UPI',
  '2025-02-07 10:34:00',
  '2025-02-07 10:34:00',
  '2025-02-07 10:34:00'
);
INSERT INTO tb_payments (
  pay_id,
  pay_user_id,
  pay_machine_id,
  pay_order_id,
  pay_total_amount,
  pay_status,
  pay_payment_mode,
  pay_transaction_reference,
  pay_remarks,
  pay_created_at,
  pay_updated_on,
  pay_timestamp
) VALUES (
  2,
  1,
  1,
  1,
  86.40,
  50,
  55,
  'BANK_TXN_PENDING_98765',
  'Netbanking payment initiated, awaiting confirmation',
  '2025-02-07 10:28:00',
  '2025-02-07 10:28:00',
  '2025-02-07 10:28:00'
);
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
