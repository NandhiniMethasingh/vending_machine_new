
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
INSERT INTO tb_location_mtr
(loc_id, loc_name, loc_status, loc_created_at, loc_updated_on, loc_timestamp)
VALUES
(1, 1, 9, '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

3. tb_organization
INSERT INTO tb_organization
(org_id, org_name, org_loc_id, org_phone, org_email, org_status,
 org_created_at, org_updated_on, org_timestamp)
VALUES
(1,'SmartVend Pvt Ltd',1,'9876543210','info@smartvend.com',14,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

4. tb_person_mtr
INSERT INTO tb_person_mtr
(person_id, person_type, person_title, person_fname, person_lname,
 person_uid, person_status, person_org_id,
 person_created_at, person_updated_on, person_timestamp)
VALUES
(1,5,0,'Admin','User','ADM-001',9,1,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

5. tb_department_mtr
INSERT INTO tb_department_mtr
(dept_id, dept_org_id, dept_name, dept_status,
 dept_created_at, dept_updated_on, dept_timestamp)
VALUES
(1,1,'Operations',44,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

6. tb_employee_mtr
INSERT INTO tb_employee_mtr
(emp_id, emp_person_id, emp_org_id, emp_dept_id,
 emp_type, emp_grade, emp_doj,
 emp_phone, emp_email, emp_status,
 emp_created_at, emp_updated_on, emp_timestamp)
VALUES
('EMP-001',1,1,1,13,1,'2024-01-01',
 '9876543210','admin@smartvend.com',9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

7. tb_customer_mtr
INSERT INTO tb_customer_mtr
(cus_id, cus_name, cus_person_id, cus_email_id, cus_phone,
 cus_password, cus_status,
 cus_created_at, cus_updated_on, cus_timestamp)
VALUES
('CUS-001','Guest Customer',1,'guest@mail.com','9000000000',
 'HASHEDPWD',9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

8. tb_user
INSERT INTO tb_user
(user_id, user_person_id, user_org_id, user_name,
 user_email_id, user_password, user_mobile, user_status,
 user_created_at, user_updated_on, user_timestamp)
VALUES
(1,1,1,'admin','admin@smartvend.com','HASHEDPWD','9876543210',14,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

9. tb_vending_machines
INSERT INTO tb_vending_machines
(vm_mch_id, vm_mch_serial_number, vm_mch_org_id, vm_mch_status,
 vm_mch_created_at, vm_mch_updated_on, vm_mch_timestamp)
VALUES
(1,'VM-CHN-001',1,16,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

10 tb_vm_location
INSERT INTO tb_vm_location
(vm_location_id, vm_location_name, vm_org_id, vm_status,
 vm_created_at, vm_updated_on, vm_timestamp)
VALUES
(1,'IIITDM Campus',1,9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

11. tb_vm_location_mapping
INSERT INTO tb_vm_location_mapping
(vm_loc_map_id, vm_loc_vm_mch_id, vm_loc_vm_location_id,
 vm_loc_additional_loc_info, vm_date_of_installation,
 vm_loc_created_at, vm_loc_updated_on, vm_loc_timestamp)
VALUES
(1,1,1,'1st Floor','2025-01-01 09:00:00',
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

12. tb_items_mtr
INSERT INTO tb_items_mtr
(item_id, item_name, item_category,
 item_gst_percentage, item_hsn_code, item_tax_rate, item_status,
 item_created_at, item_updated_on, item_timestamp)
VALUES
(1,'Mineral Water',19,18.00,'220110',18.00,9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

13. tb_vending_machine_row
INSERT INTO tb_vending_machine_row
(vm_row_id, vm_row_vm_mch_id, vm_row_number, vm_row_status,
 vm_row_created_at, vm_row_updated_on, vm_row_timestamp)
VALUES
(1,1,1,9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

14. tb_vm_row_item
INSERT INTO tb_vm_row_item
(vmi_id, vmi_vm_mch_id, vmi_row_id, vmi_item_id, vmi_status,
 vmi_created_at, vmi_updated_on, vmi_timestamp)
VALUES
(1,1,1,1,9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

15. tb_vm_row_stock
INSERT INTO tb_vm_row_stock
(vms_id, vms_vmi_id, vms_quantity,
 vms_created_at, vms_updated_on, vms_timestamp)
VALUES
(1,1,10,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

16. tb_rate_card_mtr
INSERT INTO tb_rate_card_mtr
(rcm_id, rcm_person_id, rcm_item_id, rcm_vm_location_id,
 rcm_item_price, rcm_effective_date_from, rcm_status,
 rcm_created_at, rcm_updated_on, rcm_timestamp)
VALUES
(1,1,1,1,20.00,'2025-01-01',9,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

17. tb_cart
INSERT INTO tb_cart
(crt_id, crt_session_id, crt_vm_mch_id,
 crt_total_pieces, crt_total_amount, crt_status,
 crt_created_at, crt_updated_on, crt_timestamp)
VALUES
(1,'SESSION-001',1,1,23.60,24,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

18. tb_cart_items
INSERT INTO tb_cart_items
(cit_id, cit_cart_id, cit_item_id, cit_quantity,
 cit_unit_price, cit_tax_rate, cit_status, cit_total_amount,
 cit_created_at, cit_updated_on, cit_timestamp)
VALUES
(1,1,1,1,20.00,18.00,9,23.60,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

19. tb_orders
INSERT INTO tb_orders
(ord_id, ord_session_id, ord_vm_mch_id, ord_cart_id,
 ord_paid_status, ord_total_quantity, ord_total_amount, ord_status,
 ord_created_at, ord_updated_on, ord_timestamp)
VALUES
(1,'SESSION-001',1,1,27,1,23.60,26,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

20. tb_order_items
INSERT INTO tb_order_items
(oit_id, oit_order_id, oit_item_id, oit_item_status,
 oit_unit_price, oit_total_quantity, oit_total_amount,
 oit_created_at, oit_updated_on, oit_timestamp)
VALUES
(1,1,1,33,20.00,1,23.60,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

21. tb_dispense_logs
INSERT INTO tb_dispense_logs
(dsp_id, dsp_order_id, dsp_row_id, dsp_vm_mch_id,
 dsp_quantity, dsp_status,
 dsp_created_at, dsp_updated_on, dsp_timestamp)
VALUES
(1,1,1,1,1,38,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

22. tb_payments
INSERT INTO tb_payments
(pay_id, pay_session_id, pay_vm_mch_id, pay_order_id,
 pay_total_amount, pay_status, pay_payment_mode, pay_attempt_key,
 pay_created_at, pay_updated_on, pay_timestamp)
VALUES
(1,'SESSION-001',1,1,23.60,49,54,'ATTEMPT-001',
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

23. tb_fulfillment
INSERT INTO tb_fulfillment
(ffl_id, ffl_order_id, ffl_vm_mch_id, ffl_status,
 ffl_created_at, ffl_updated_on, ffl_timestamp)
VALUES
(1,1,1,40,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');

24. tb_fulfillment_items
INSERT INTO tb_fulfillment_items
(ffli_id, ffli_ffl_id, ffli_vm_mch_id, ffli_row_id, ffli_item_id,
 ffli_quantity, ffli_requested_qty, ffli_delivered_qty,
 ffli_created_at, ffli_updated_on, ffli_timestamp)
VALUES
(1,1,1,1,1,1,1,1,
 '2025-01-01 10:00:00','2025-01-01 10:00:00','2025-01-01 10:00:00');





