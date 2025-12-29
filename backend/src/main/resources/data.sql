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

4️⃣ tb_person_master
INSERT INTO tb_person_master VALUES
(1,3,0,'Ravi',NULL,'Sharma',8,'1995-06-15','EMP-001',29,'9876543210',9,0,0,'2025-01-03 09:00:00',1,0,0,NULL,'IN','2025-01-03 09:00:00','2025-01-03 09:00:00','2025-01-03 09:00:00'),
(2,6,0,'Anita',NULL,'Verma',7,'1998-11-20','CUS-001',26,'9123456789',9,0,0,'2025-01-04 09:00:00',1,0,0,NULL,'IN','2025-01-04 09:00:00','2025-01-04 09:00:00','2025-01-04 09:00:00');

5️⃣ tb_department
INSERT INTO tb_department VALUES
(1,'Operations','OPS','Vending operations',1,1,'2025-01-05 09:00:00','2025-01-05 09:00:00','2025-01-05 09:00:00'),
(2,'Finance','FIN','Payments & billing',1,2,'2025-01-06 09:00:00','2025-01-06 09:00:00','2025-01-06 09:00:00');

6️⃣ tb_employee_master
INSERT INTO tb_employee_master VALUES
('EMP-001',1,11,1,'2022-01-01',NULL,'9876543210','ravi@company.com','HASH1','2025-01-07 09:00:00','2025-01-07 09:00:00','2025-01-07 09:00:00'),
('EMP-002',1,12,2,'2023-01-01',NULL,'9876500000','ravi.m@company.com','HASH2','2025-01-08 09:00:00','2025-01-08 09:00:00','2025-01-08 09:00:00');

7️⃣ tb_customer_master
INSERT INTO tb_customer_master VALUES
('CUS-001',2,'CUSHASH1','9123456789','anita@example.com','2025-01-09 09:00:00','2025-01-09 09:00:00','2025-01-09 09:00:00'),
('CUS-002',2,'CUSHASH2','9123000000','anita.v@example.com','2025-01-10 09:00:00','2025-01-10 09:00:00','2025-01-10 09:00:00');

8️⃣ tb_user
INSERT INTO tb_user VALUES
(1,1,1,'ravi.admin','admin@company.com','USERHASH1','9876543210',14,'2025-01-11 09:00:00','2025-01-11 09:00:00','2025-01-11 09:00:00'),
(2,1,2,'ravi.finance','finance@company.com','USERHASH2','9876500000',14,'2025-01-12 09:00:00','2025-01-12 09:00:00','2025-01-12 09:00:00');

9️⃣ tb_vending_machines
INSERT INTO tb_vending_machines VALUES
(1,'CHN001',1,16,'2025-01-13 09:00:00','2025-01-13 09:00:00','2025-01-13 09:00:00','2025-01-13 09:00:00','2025-01-13 09:00:00'),
(2,'BLR001',2,16,'2025-01-14 09:00:00','2025-01-14 09:00:00','2025-01-14 09:00:00','2025-01-14 09:00:00','2025-01-14 09:00:00');

🔟 tb_vm_location
INSERT INTO tb_vm_location VALUES
(1,1,1,'2025-01-15',NULL,'Chennai Central Metro',1,'2025-01-15 09:00:00','2025-01-15 09:00:00','2025-01-15 09:00:00'),
(2,2,2,'2025-01-16',NULL,'Bengaluru IT Park',1,'2025-01-16 09:00:00','2025-01-16 09:00:00','2025-01-16 09:00:00');

1️⃣1️⃣ tb_machine_slots
INSERT INTO tb_machine_slots VALUES
(1,1,1,10,0,'2025-01-17 09:00:00','2025-01-17 09:00:00','2025-01-17 09:00:00'),
(2,2,1,12,0,'2025-01-18 09:00:00','2025-01-18 09:00:00','2025-01-18 09:00:00');

1️⃣2️⃣ tb_vm_inventory_master
INSERT INTO tb_vm_inventory_master VALUES
(1,1,8,1,'2025-01-19 10:00:00','2025-01-19 08:00:00','2025-01-19 10:05:00','2025-01-19 08:00:00','2025-01-19 10:05:00','2025-01-19 10:05:00'),
(2,2,10,2,'2025-01-20 11:00:00','2025-01-20 09:00:00','2025-01-20 11:03:00','2025-01-20 09:00:00','2025-01-20 11:03:00','2025-01-20 11:03:00');

1️⃣3️⃣ tb_items
INSERT INTO tb_items VALUES
(1,'Mineral Water','Packaged drinking water',NULL,19,18.00,'220110',18.00,'2025-01-21 09:00:00','2025-01-21 09:00:00','2025-01-21 09:00:00'),
(2,'Potato Chips','Salted potato chips',NULL,21,12.00,'190590',12.00,'2025-01-22 09:00:00','2025-01-22 09:00:00','2025-01-22 09:00:00');

1️⃣4️⃣ tb_rate_card_master
INSERT INTO tb_rate_card_master VALUES
(1,1,1,1,1,20.00,'2025-01-01',NULL,'2025-01-10 09:00:00','2025-01-10 09:00:00','2025-01-10 09:00:00'),
(2,1,2,2,2,35.00,'2025-01-05',NULL,'2025-01-12 09:00:00','2025-01-12 09:00:00','2025-01-12 09:00:00');

1️⃣5️⃣ tb_cart
INSERT INTO tb_cart VALUES
(1,1,1,2,47.20,24,'2025-01-23 09:00:00','2025-01-23 09:00:00','2025-01-23 09:00:00'),
(2,2,2,1,39.20,24,'2025-01-24 09:00:00','2025-01-24 09:00:00','2025-01-24 09:00:00');

1️⃣6️⃣ tb_cart_items
INSERT INTO tb_cart_items VALUES
(1,1,1,2,20.00,18.00,47.20,'2025-01-23 09:05:00','2025-01-23 09:05:00','2025-01-23 09:05:00'),
(2,2,2,1,35.00,12.00,39.20,'2025-01-24 09:05:00','2025-01-24 09:05:00','2025-01-24 09:05:00');

1️⃣7️⃣ tb_orders
INSERT INTO tb_orders VALUES
(1,1,1,1,1,2,47.20,27,'PAYREF-001','2025-01-25 09:00:00','2025-01-25 09:00:00','2025-01-25 09:00:00'),
(2,2,2,2,1,1,39.20,27,'PAYREF-002','2025-01-26 09:00:00','2025-01-26 09:00:00','2025-01-26 09:00:00');

1️⃣8️⃣ tb_order_items
INSERT INTO tb_order_items VALUES
(1,1,1,1,33,20.00,2,47.20,'2025-01-25 09:02:00','2025-01-25 09:02:00','2025-01-25 09:02:00'),
(2,2,2,2,33,35.00,1,39.20,'2025-01-26 09:02:00','2025-01-26 09:02:00','2025-01-26 09:02:00');

1️⃣9️⃣ tb_dispense_logs
INSERT INTO tb_dispense_logs VALUES
(1,1,1,1,2,40,'2025-01-25 09:05:00','2025-01-25 09:05:00','2025-01-25 09:05:00'),
(2,2,2,2,1,40,'2025-01-26 09:05:00','2025-01-26 09:05:00','2025-01-26 09:05:00');

2️⃣0️⃣ tb_maintenance_logs
INSERT INTO tb_maintenance_logs VALUES
(1,1,1,'Motor jam in slot 1',44,'2025-01-27 09:00:00','2025-01-27 09:00:00','2025-01-27 09:00:00'),
(2,2,1,'Display issue',44,'2025-01-28 09:00:00','2025-01-28 09:00:00','2025-01-28 09:00:00');

2️⃣1️⃣ tb_payments
INSERT INTO tb_payments VALUES
(1,1,1,1,47.20,49,54,'RZP-TXN-001','Payment success','ATT-001','RZP_PAY_001',NULL,NULL,0.00,NULL,0,NULL,'RES-001',1,'2025-01-25 08:55:00','2025-01-25 08:56:00','2025-01-25 09:00:00','2025-01-25 09:00:00','2025-01-25 09:00:00','2025-01-25 09:00:00'),
(2,2,2,2,39.20,49,54,'RZP-TXN-002','Payment success','ATT-002','RZP_PAY_002',NULL,NULL,0.00,NULL,0,NULL,'RES-002',1,'2025-01-26 08:55:00','2025-01-26 08:56:00','2025-01-26 09:00:00','2025-01-26 09:00:00','2025-01-26 09:00:00','2025-01-26 09:00:00');

2️⃣2️⃣ tb_temp_users
INSERT INTO tb_temp_users VALUES
(1,'TMP-SESSION-001','Guest User 1',NULL,'9000000001','DEVICE-001',1,'2025-01-29 09:00:00'),
(2,'TMP-SESSION-002','Guest User 2',NULL,'9000000002','DEVICE-002',1,'2025-01-30 09:00:00');

2️⃣3️⃣ tb_payment_audit_log
INSERT INTO tb_payment_audit_log VALUES
(1,1,'PAYMENT_SUCCESS',50,49,'UPI payment confirmed',NULL,'2025-01-25 09:01:00'),
(2,2,'PAYMENT_SUCCESS',50,49,'UPI payment confirmed',NULL,'2025-01-26 09:01:00');