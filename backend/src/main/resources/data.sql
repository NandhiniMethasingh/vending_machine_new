
1. tb_code_list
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




2. tb_location_mtr


INSERT INTO tb_location_mtr (loc_id, loc_name, loc_status, loc_created_at, loc_updated_on, loc_timestamp) VALUES 
(1, 1, 14, '2025-01-01 10:00:00', '2025-01-01 10:00:00', '2025-01-01 10:00:00');
3. tb_organization


INSERT INTO tb_organization (org_id, org_name, org_loc_id, org_phone, org_email, org_status, org_created_at, org_updated_on, org_timestamp) VALUES 
(1, 'SmartVend Corp', 1, '9840012345', 'contact@smartvend.com', 14, '2025-01-01 10:05:00', '2025-01-01 10:05:00', '2025-01-01 10:05:00');
4. tb_person_mtr


INSERT INTO tb_person_mtr (person_id, person_type, person_title, person_fname, person_mname, person_lname, person_uid, person_status, person_location, person_company, person_org_id, person_department_id, person_created_at, person_updated_on, person_timestamp) VALUES 
(1, 5, 8, 'Admin', 'K', 'User', 'UID-001', 14, 1, 1, 1, 1, '2025-01-01 10:10:00', '2025-01-01 10:10:00', '2025-01-01 10:10:00'),
(2, 4, 8, 'Robert', 'D', 'Mechanic', 'UID-002', 14, 1, 1, 1, 1, '2025-01-01 10:10:00', '2025-01-01 10:10:00', '2025-01-01 10:10:00');
5. tb_department


INSERT INTO tb_department (dept_id, dept_org_id, dept_name, dept_status, dept_created_at, dept_updated_on, dept_timestamp) VALUES 
(1, 1, 'Technical Dept', 14, '2025-01-01 10:15:00', '2025-01-01 10:15:00', '2025-01-01 10:15:00');
6. tb_employee_mtr


INSERT INTO tb_employee_mtr (emp_id, emp_person_id, emp_org_id, emp_dept_id, emp_type, emp_grade, emp_doj, emp_dol, emp_phone, emp_email, emp_status, emp_created_at, emp_updated_on, emp_timestamp) VALUES 
('EMP-001', 2, 1, 1, 12, 1, '2025-01-01', NULL, '9988776655', 'robert@smartvend.com', 14, '2025-01-01 10:20:00', '2025-01-01 10:20:00', '2025-01-01 10:20:00');
7. tb_customer_mtr


INSERT INTO tb_customer_mtr (cus_id, cus_name, cus_person_id, cus_email_id, cus_phone, cus_password, cus_status, cus_created_at, cus_updated_on, cus_timestamp) VALUES 
('CUS-101', 'John Doe', 1, 'john@email.com', '9840011223', 'pw123', 14, '2025-01-01 10:25:00', '2025-01-01 10:25:00', '2025-01-01 10:25:00');
8. tb_user


INSERT INTO tb_user (user_id, user_person_id, user_org_id, user_name, user_email_id, user_password, user_mobile, user_status, user_created_at, user_updated_on, user_timestamp) VALUES 
(1, 1, 1, 'admin_super', 'admin@smartvend.com', 'hashed_pass', '9000011111', 14, '2025-01-01 10:30:00', '2025-01-01 10:30:00', '2025-01-01 10:30:00');9. tb_vending_machines


INSERT INTO tb_vending_machines (mch_id, mch_serial_number, mch_org_id, mch_status, mch_last_restocked, mch_last_maintained, mch_created_at, mch_updated_on, mch_timestamp) VALUES 
(1, 'VM-1001', 1, 16, '2025-12-30 15:00:00', '2025-12-25 09:00:00', '2025-01-01 10:35:00', '2025-01-01 10:35:00', '2025-01-01 10:35:00');

10. tb_vm_location


INSERT INTO tb_vm_location (vm_loc_id, vm_mch_id, vm_date_of_installation, vm_date_of_removal, vm_loc_info, vm_status, vm_created_at, vm_updated_on, vm_timestamp) VALUES 
(1, 1, '2025-01-10', NULL, 'Terminal 1 Floor 2', 14, '2025-01-10 12:00:00', '2025-01-10 12:00:00', '2025-01-10 12:00:00');

11. tb_items


INSERT INTO tb_items (item_id, item_name, item_description, item_image_url, item_category, item_gst_percentage, item_hsn_code, item_tax_rate, item_status, item_created_at, item_updated_on, item_timestamp) VALUES 
(1, 'Classic Cola', '330ml Can', 'http://image.com/cola.jpg', 20, 18.00, '2202', 18.00, 14, '2025-01-01 10:40:00', '2025-01-01 10:40:00', '2025-01-01 10:40:00');

12. tb_vending_machine_slots


<<<<<<< HEAD
INSERT INTO tb_vending_machine_slots (slt_id, slt_vending_machine_id, slt_slot_number, slt_max_capacity, slt_status, slt_created_at, slt_updated_on, slt_timestamp) VALUES 
(1, 1, 10, 15, 14, '2025-01-01 10:45:00', '2025-01-01 10:45:00', '2025-01-01 10:45:00');
=======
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
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16

13. tb_vm_inventory_item_mapping


INSERT INTO tb_vm_inventory_item_mapping (vmi_id, vmi_vending_machine_id, vmi_slt_id, vmi_item_id, vmi_status, vmi_created_at, vmi_updated_on, vmi_timestamp) VALUES 
(1, 1, 1, 1, 14, '2025-01-01 10:50:00', '2025-01-01 10:50:00', '2025-01-01 10:50:00');

<<<<<<< HEAD
14. tb_vm_inventory_stock_mapping
=======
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
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16


INSERT INTO tb_vm_inventory_stock_mapping (vms_id, vms_vmi_id, vms_quantity, vms_last_vending_date, vms_last_loading_date, vms_last_dispense_date, vms_created_at, vms_updated_on, vms_timestamp) VALUES 
(1, 1, 12, '2025-12-31 08:00:00', '2025-12-30 15:00:00', '2025-12-31 08:00:00', '2025-12-30 15:00:00', '2025-12-31 08:00:00', '2025-12-31 08:00:00');

15. tb_rate_card_mtr

INSERT INTO tb_rate_card_mtr (rcm_id, rcm_person_id, rcm_item_id, rcm_loc_id, rcm_item_price, rcm_effective_date_from, rcm_effective_date_to, rcm_status, rcm_created_at, rcm_updated_on, rcm_timestamp) VALUES 
(1, 1, 1, 1, 50.00, '2025-01-01', '2025-12-31', 14, '2025-01-01 11:00:00', '2025-01-01 11:00:00', '2025-01-01 11:00:00');

16. tb_cart
INSERT INTO tb_cart (crt_id, crt_user_id, crt_machine_id, crt_slt_id, crt_total_pieces, crt_total_amount, crt_status, crt_created_at, crt_updated_on, crt_timestamp) VALUES 
(1, 1, 1, 1, 1, 50.00, 25, '2025-12-31 11:30:00', '2025-12-31 11:30:00', '2025-12-31 11:30:00');

17. tb_cart_items
INSERT INTO tb_cart_items (cit_id, cit_cart_id, cit_item_id, cit_quantity, cit_unit_price, cit_tax_rate, cit_status, cit_total_amount, cit_created_at, cit_updated_on, cit_timestamp) VALUES 
(1, 1, 1, 1, 50.00, 18.00, 14, 50.00, '2025-12-31 11:30:00', '2025-12-31 11:30:00', '2025-12-31 11:30:00');

18. tb_orders
INSERT INTO tb_orders (ord_id, ord_user_id, ord_machine_id, ord_cart_id, ord_paid_status, ord_total_quantity, ord_total_amount, ord_status, ord_payment_reference, ord_created_at, ord_updated_on, ord_timestamp) VALUES 
(1, 1, 1, 1, 27, 1, 50.00, 30, 'REF-9911', '2025-12-31 11:35:00', '2025-12-31 11:40:00', '2025-12-31 11:40:00');

<<<<<<< HEAD
19. tb_order_items
INSERT INTO tb_order_items (oit_id, oit_order_id, oit_slot_id, oit_item_id, oit_item_status, oit_unit_price, oit_total_quantity, oit_total_amount, oit_created_at, oit_updated_on, oit_timestamp) VALUES 
(1, 1, 1, 1, 35, 50.00, 1, 50.00, '2025-12-31 11:35:00', '2025-12-31 11:40:00', '2025-12-31 11:40:00');

20. tb_dispense_logs
INSERT INTO tb_dispense_logs (dsp_id, dsp_order_id, dsp_slot_id, dsp_machine_id, dsp_quantity, dsp_status, dsp_created_at, dsp_updated_on, dsp_timestamp) VALUES 
(1, 1, 1, 1, 1, 40, '2025-12-31 11:40:05', '2025-12-31 11:40:05', '2025-12-31 11:40:05');

21. tb_maintenance_logs
INSERT INTO tb_maintenance_logs (log_id, log_machine_id, log_mechanic_id, log_issue, log_status, log_created_at, log_updated_on, log_timestamp) VALUES 
(1, 1, 2, 'Sensor Alignment', 47, '2025-12-25 09:00:00', '2025-12-25 10:30:00', '2025-12-25 10:30:00');

22. tb_payments
INSERT INTO tb_payments (pay_id, pay_user_id, pay_machine_id, pay_order_id, pay_total_amount, pay_status, pay_payment_mode, pay_transaction_reference, pay_attempt_key, pay_gateway_payment_id, pay_gateway_response, pay_failure_reason, pay_refund_amount, pay_refund_reference, pay_retry_count, pay_next_retry_at, pay_initiated_at, pay_completed_at, pay_last_verified_at, pay_created_at, pay_updated_on, pay_timestamp) VALUES 
(1, 1, 1, 1, 50.00, 49, 54, 'TXN_123', 'KEY_001', 'G_ID_XYZ', '{"res":"success"}', NULL, 0.00, NULL, 0, NULL, '2025-12-31 11:35:00', '2025-12-31 11:36:00', '2025-12-31 11:36:00', '2025-12-31 11:35:00', '2025-12-31 11:36:00', '2025-12-31 11:36:00');
=======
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
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16
