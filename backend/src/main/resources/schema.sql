1. tb_code_list
CREATE TABLE tb_code_list (
  cl_id INT AUTO_INCREMENT PRIMARY KEY,
  cl_group VARCHAR(255),
  cl_label VARCHAR(255),
  cl_status VARCHAR(50),
  cl_order INT NOT NULL,
  cl_value INT,
  cl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cl_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  cl_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

2. tb_location_mtr
CREATE TABLE tb_location_mtr (
  loc_id INT AUTO_INCREMENT PRIMARY KEY,
  loc_name INT NOT NULL,
  loc_status INT DEFAULT 1,
  loc_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  loc_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  loc_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (loc_name) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (loc_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

3. tb_organization
CREATE TABLE tb_organization (
  org_id INT AUTO_INCREMENT PRIMARY KEY,
  org_name VARCHAR(255),
  org_loc_id INT,
  org_phone VARCHAR(15),
  org_email VARCHAR(255),
  org_status INT DEFAULT 1,
  org_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  org_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  org_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (org_loc_id) REFERENCES tb_location_mtr(loc_id),
  FOREIGN KEY (org_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

4. tb_person_mtr
CREATE TABLE tb_person_mtr (
  person_id INT AUTO_INCREMENT PRIMARY KEY,
  person_type INT NOT NULL,
  person_title INT DEFAULT 0,
  person_fname VARCHAR(100),
  person_mname VARCHAR(100),
  person_lname VARCHAR(100),
  person_uid VARCHAR(40),
  person_status INT DEFAULT 1,
  person_location INT,
  person_company INT,
  person_org_id INT,
  person_department_id INT,
  person_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  person_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  person_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (person_type) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_org_id) REFERENCES tb_organization(org_id)
) ENGINE=InnoDB;

5. tb_department
CREATE TABLE tb_department (
  dept_id INT AUTO_INCREMENT PRIMARY KEY,
  dept_org_id INT,
  dept_name VARCHAR(255),
  dept_status INT DEFAULT 1,
  dept_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  dept_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  dept_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (dept_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (dept_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

6. tb_employee_mtr
CREATE TABLE tb_employee_mtr (
  emp_id VARCHAR(30) PRIMARY KEY,
  emp_person_id INT NOT NULL,
  emp_org_id INT,
  emp_dept_id INT,
  emp_type INT,
  emp_grade INT,
  emp_doj DATE,
  emp_dol DATE,
  emp_phone VARCHAR(10),
  emp_email VARCHAR(255),
  emp_status INT DEFAULT 1,
  emp_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  emp_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  emp_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (emp_person_id) REFERENCES tb_person_mtr(person_id),
  FOREIGN KEY (emp_dept_id) REFERENCES tb_department(dept_id),
  FOREIGN KEY (emp_type) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (emp_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

7. tb_customer_mtr
CREATE TABLE tb_customer_mtr (
  cus_id VARCHAR(30) PRIMARY KEY,
  cus_name VARCHAR(255),
  cus_person_id INT NOT NULL,
  cus_email_id VARCHAR(255),
  cus_phone VARCHAR(10),
  cus_password VARCHAR(255),
  cus_status INT DEFAULT 1,
  cus_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cus_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  cus_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (cus_person_id) REFERENCES tb_person_mtr(person_id),
  FOREIGN KEY (cus_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

8. tb_user
CREATE TABLE tb_user (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  user_person_id INT NOT NULL,
  user_org_id INT,
  user_name VARCHAR(255),
  user_email_id VARCHAR(255),
  user_password VARCHAR(255) NOT NULL,
  user_mobile VARCHAR(10),
  user_status INT NOT NULL,
  user_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  user_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  user_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_person_id) REFERENCES tb_person_mtr(person_id),
  FOREIGN KEY (user_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (user_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

9. tb_vending_machines
CREATE TABLE tb_vending_machines (
  mch_id INT AUTO_INCREMENT PRIMARY KEY,
  mch_serial_number VARCHAR(128) UNIQUE NOT NULL,
  mch_org_id INT NOT NULL,
  mch_status INT,
  mch_last_restocked TIMESTAMP,
  mch_last_maintained TIMESTAMP,
  mch_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  mch_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  mch_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (mch_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (mch_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

10. tb_vm_location
CREATE TABLE tb_vm_location (
  vm_loc_id INT NOT NULL,
  vm_mch_id INT NOT NULL,
  vm_date_of_installation DATE NOT NULL,
  vm_date_of_removal DATE,
  vm_loc_info VARCHAR(255),
  vm_status INT DEFAULT 1,
  vm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  vm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  vm_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (vm_mch_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (vm_loc_id) REFERENCES tb_location_mtr(loc_id),
  FOREIGN KEY (vm_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

11. tb_item_mtr
CREATE TABLE tb_items (
  item_id INT AUTO_INCREMENT PRIMARY KEY,
  item_name VARCHAR(255),
  item_description TEXT,
  item_image_url VARCHAR(1024),
  item_category INT,
  item_gst_percentage DECIMAL(5,2),
  item_hsn_code VARCHAR(10),
  item_tax_rate DECIMAL(5,2),
  item_status INT DEFAULT 1,
  item_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  item_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  item_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (item_category) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (item_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

12. tb_vending_machine_slots
CREATE TABLE tb_vending_machine_slots (
  slt_id INT AUTO_INCREMENT PRIMARY KEY,
  slt_vending_machine_id INT NOT NULL,
  slt_slot_number INT NOT NULL,
  slt_max_capacity INT DEFAULT 10,
  slt_status INT DEFAULT 1,
  slt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  slt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  slt_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (slt_vending_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (slt_status) REFERENCES tb_code_list(cl_id),
  UNIQUE KEY uq_machine_slot (slt_vending_machine_id, slt_slot_number)
) ENGINE=InnoDB;

13. tb_vm_inventory_item_mapping
CREATE TABLE tb_vm_inventory_item_mapping (
  vmi_id INT AUTO_INCREMENT PRIMARY KEY,
  vmi_vending_machine_id INT NOT NULL,
  vmi_slt_id INT NOT NULL,
  vmi_item_id INT NOT NULL,
  vmi_status INT DEFAULT 1,
  vmi_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  vmi_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  vmi_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

  FOREIGN KEY (vmi_vending_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (vmi_slt_id) REFERENCES tb_vending_machine_slots(slt_id),
  FOREIGN KEY (vmi_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (vmi_status) REFERENCES tb_code_list(cl_id),

  UNIQUE KEY uq_vm_slot (vmi_vending_machine_id, vmi_slt_id)
) ENGINE=InnoDB;

14. CREATE TABLE tb_vm_inventory_stock_mapping (
  vms_id INT AUTO_INCREMENT PRIMARY KEY,
  vms_vmi_id INT NOT NULL,
  vms_quantity INT NOT NULL,
  vms_last_vending_date DATETIME,
  vms_last_loading_date DATETIME,
  vms_last_dispense_date DATETIME,
  vms_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  vms_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  vms_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (vms_vmi_id) REFERENCES tb_vm_inventory_item_mapping(vmi_id)
) ENGINE=InnoDB;

15. tb_rate_card_mtr
CREATE TABLE tb_rate_card_mtr (
  rcm_id INT AUTO_INCREMENT PRIMARY KEY,
  rcm_person_id INT NOT NULL,
 -- rcm_vending_machine_id INT NOT NULL,
  rcm_item_id INT NOT NULL,
  rcm_loc_id INT,
  rcm_item_price DECIMAL(10,2),
  rcm_effective_date_from DATE,
  rcm_effective_date_to DATE,
  rcm_status INT DEFAULT 1,
  rcm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  rcm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  rcm_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (rcm_person_id) REFERENCES tb_person_mtr(person_id),
  FOREIGN KEY (rcm_vending_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (rcm_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (rcm_loc_id) REFERENCES tb_location_mtr(loc_id),
  FOREIGN KEY (rcm_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

16. tb_cart
CREATE TABLE tb_cart (
  crt_id INT AUTO_INCREMENT PRIMARY KEY,
  crt_session_id VARCHAR(64) NOT NULL,
  crt_machine_id INT NOT NULL,
  crt_slt_id INT,
  crt_total_pieces INT DEFAULT 0,
  crt_total_amount DECIMAL(10,2),
  crt_status INT,
  crt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  crt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  crt_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
<<<<<<< HEAD
  FOREIGN KEY (crt_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (crt_slt_id) REFERENCES tb_vending_machine_slots(slt_id),
=======
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16
  FOREIGN KEY (crt_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (crt_status) REFERENCES tb_code_list(cl_id),
  INDEX idx_cart_session_id (crt_session_id),
  INDEX idx_cart_session_machine (crt_session_id, crt_machine_id)
) ENGINE=InnoDB;

17. tb_cart_items
CREATE TABLE tb_cart_items (
  cit_id INT AUTO_INCREMENT PRIMARY KEY,
  cit_cart_id INT NOT NULL,
  cit_item_id INT NOT NULL,
  cit_quantity INT NOT NULL,
  cit_unit_price DECIMAL(10,2),
  cit_tax_rate DECIMAL(5,2),
  cit_status INT DEFAULT 1,
  cit_total_amount DECIMAL(10,2),
  cit_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cit_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  cit_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (cit_cart_id) REFERENCES tb_cart(crt_id),
  FOREIGN KEY (cit_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (cit_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

18. tb_orders
CREATE TABLE tb_orders (
  ord_id INT AUTO_INCREMENT PRIMARY KEY,
  ord_session_id VARCHAR(64) NOT NULL,
  ord_machine_id INT NOT NULL,
  ord_cart_id INT,
  ord_paid_status INT NOT NULL,
  ord_total_quantity INT,
  ord_total_amount DECIMAL(10,2),
  ord_status INT,
  ord_payment_reference VARCHAR(255),
  ord_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  ord_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  ord_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (ord_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (ord_cart_id) REFERENCES tb_cart(crt_id),
<<<<<<< HEAD
  FOREIGN KEY (ord_paid_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (ord_status) REFERENCES tb_code_list(cl_id)
=======
  FOREIGN KEY (ord_status) REFERENCES tb_code_list(cl_id),
  INDEX idx_orders_session_id (ord_session_id)
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16
) ENGINE=InnoDB;

19. tb_order_items
CREATE TABLE tb_order_items (
  oit_id INT AUTO_INCREMENT PRIMARY KEY,
  oit_order_id INT NOT NULL,
  oit_slot_id INT NOT NULL,
  oit_item_id INT NOT NULL,
  oit_item_status INT,
  oit_unit_price DECIMAL(10,2),
  oit_total_quantity INT,
  oit_total_amount DECIMAL(10,2),
  oit_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  oit_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  oit_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (oit_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (oit_slot_id) REFERENCES tb_vending_machine_slots(slt_id),
  FOREIGN KEY (oit_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (oit_item_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

20. tb_dispense_logs
CREATE TABLE tb_dispense_logs (
  dsp_id INT AUTO_INCREMENT PRIMARY KEY,
  dsp_order_id INT,
  dsp_slot_id INT,
  dsp_machine_id INT,
  dsp_quantity INT,
  dsp_status INT,
  dsp_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  dsp_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  dsp_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (dsp_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (dsp_slot_id) REFERENCES tb_vending_machine_slots(slt_id),
  FOREIGN KEY (dsp_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (dsp_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

21. tb_maintenance_logs
CREATE TABLE tb_maintenance_logs (
  log_id INT AUTO_INCREMENT PRIMARY KEY,
  log_machine_id INT,
  log_mechanic_id INT,
  log_issue TEXT,
  log_status INT,
  log_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  log_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  log_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (log_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (log_mechanic_id) REFERENCES tb_person_mtr(person_id),
  FOREIGN KEY (log_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

22. tb_payments
CREATE TABLE tb_payments (
  pay_id INT AUTO_INCREMENT PRIMARY KEY,
  pay_session_id VARCHAR(64),
  pay_machine_id INT,
  pay_order_id INT,
  pay_total_amount DECIMAL(10,2),
  pay_status INT,
  pay_payment_mode INT,
  pay_transaction_reference VARCHAR(255),
  pay_attempt_key VARCHAR(255) UNIQUE,
  pay_gateway_payment_id VARCHAR(255),
  pay_gateway_response TEXT,
  pay_failure_reason TEXT,
  pay_refund_amount DECIMAL(10,2) DEFAULT 0.00,
  pay_refund_reference VARCHAR(255),
  pay_retry_count INT DEFAULT 0,
  pay_next_retry_at DATETIME,
  pay_initiated_at DATETIME,
  pay_completed_at DATETIME,
  pay_last_verified_at DATETIME,
  pay_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  pay_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  pay_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
<<<<<<< HEAD
  FOREIGN KEY (pay_user_id) REFERENCES tb_user(user_id),
=======
  
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16
  FOREIGN KEY (pay_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (pay_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (pay_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (pay_payment_mode) REFERENCES tb_code_list(cl_id),
<<<<<<< HEAD
  INDEX idx_pay_attempt_key (pay_attempt_key),
=======
  
  -- Indexes for performance
  INDEX idx_pay_session_id (pay_session_id),
  INDEX idx_pay_idempotency_key (pay_idempotency_key),
>>>>>>> 8309a9f3309bb1ca18a529e56d74c7fb5d602a16
  INDEX idx_pay_gateway_payment_id (pay_gateway_payment_id),
  INDEX idx_pay_status_retry (pay_status, pay_next_retry_at)
) ENGINE=InnoDB;




