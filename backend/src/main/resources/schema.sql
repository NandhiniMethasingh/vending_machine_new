<<<<<<< HEAD
--NEW SCHEMA.sql


-- Database Schema for Vending Machine System
-- Includes all tables from schema.sql, payment enhancements, and temp users

=======
-- Database Schema for Vending Machine System
-- Includes all tables from schema.sql, payment enhancements, and temp users

>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
-- 1. tb_code_list 
CREATE TABLE tb_code_list (
  cl_id INT AUTO_INCREMENT PRIMARY KEY,
  cl_group VARCHAR(255),
  cl_label VARCHAR(255),
  cl_status VARCHAR(50),
  cl_order INT NOT NULL,
  cl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cl_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  cl_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- 2. tb_location_master
CREATE TABLE tb_location_master (
  loc_id INT AUTO_INCREMENT PRIMARY KEY,
  loc_name INT NOT NULL,
  loc_status INT DEFAULT 1,
  loc_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  loc_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  loc_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (loc_name) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 3. tb_organization
CREATE TABLE tb_organization (
  org_id INT AUTO_INCREMENT PRIMARY KEY,
  org_name VARCHAR(255),
  org_loc_id INT,
  org_status INT DEFAULT 1,
  org_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  org_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  org_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (org_loc_id) REFERENCES tb_location_master(loc_id)
) ENGINE=InnoDB;

-- 4. tb_person_master
CREATE TABLE tb_person_master (
  person_id INT AUTO_INCREMENT PRIMARY KEY,
  person_type INT NOT NULL,
  person_title INT DEFAULT 0,
  person_fname VARCHAR(100),
  person_mname VARCHAR(100),
  person_lname VARCHAR(100),
  person_sex INT DEFAULT 0,
  person_dob DATE,
  person_uid VARCHAR(40) DEFAULT '0',
  person_age INT DEFAULT 0,
  person_mobile VARCHAR(10),
  person_email VARCHAR(255),
  person_active INT DEFAULT 0,
  person_location INT DEFAULT 0,
  person_company INT DEFAULT 0,
  person_datereg DATETIME DEFAULT CURRENT_TIMESTAMP,
  person_org_id INT,
  person_company_id INT DEFAULT 0,
  person_department_id INT DEFAULT 0,
  person_image_path VARCHAR(200),
  person_country_uid VARCHAR(45),
  person_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  person_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  person_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

  FOREIGN KEY (person_type) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_sex) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_active) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_org_id) REFERENCES tb_organization(org_id)   
) ENGINE=InnoDB;

-- 5. tb_department
CREATE TABLE tb_department (
  dept_id INT AUTO_INCREMENT PRIMARY KEY,
  dept_name VARCHAR(255),
  dept_code VARCHAR(100),
  dept_description VARCHAR(500),
  dept_head_person_id INT,
  dept_org_id INT,
  dept_status INT DEFAULT 1,
  dept_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  dept_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  dept_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (dept_head_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (dept_org_id) REFERENCES tb_organization(org_id)
) ENGINE=InnoDB;

-- 6. tb_employee_master
CREATE TABLE tb_employee_master (
  emp_id VARCHAR(30) PRIMARY KEY,
  emp_person_id INT NOT NULL,
  emp_type INT,
  emp_grade INT,
  emp_doj DATE,
  emp_dol DATE,
  emp_mobile VARCHAR(10),
  emp_email VARCHAR(255),
  emp_status INT DEFAULT 1,
  emp_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  emp_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  emp_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (emp_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (emp_type) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 7. tb_customer_master
CREATE TABLE tb_customer_master (
  cus_id VARCHAR(30) PRIMARY KEY,
  cus_person_id INT NOT NULL,
  cus_mobile VARCHAR(10),
  cus_email VARCHAR(255),
  cus_status INT DEFAULT 1,
  cus_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cus_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  cus_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (cus_person_id) REFERENCES tb_person_master(person_id)
) ENGINE=InnoDB;

-- 8. tb_user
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
  FOREIGN KEY (user_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (user_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (user_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 9. tb_vending_machines
CREATE TABLE tb_vending_machines (
  mch_id INT AUTO_INCREMENT PRIMARY KEY,
  mch_slt_id INT NOT NULL,
  mch_serial_number VARCHAR(128) UNIQUE NOT NULL,
  mch_org_id INT NOT NULL,
  mch_status INT,
  mch_last_restocked TIMESTAMP,
  mch_last_maintained TIMESTAMP,                      
  mch_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  mch_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  mch_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

  FOREIGN KEY (mch_slt_id) REFERENCES tb_machine_slots(slt_id),
  FOREIGN KEY (mch_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (mch_status) REFERENCES tb_code_list(cl_id)  
) ENGINE=InnoDB;

-- 10. tb_vm_location 
CREATE TABLE tb_vm_location (
  vm_loc_id INT AUTO_INCREMENT PRIMARY KEY,
  vm_mch_id INT NOT NULL,
  vm_loc_id_ref INT NOT NULL,
  vm_date_of_installation DATE NOT NULL,
  vm_date_of_removal DATE DEFAULT NULL,
  vm_loc_info VARCHAR(255),
  vm_status INT DEFAULT 1,
  vm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  vm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  vm_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (vm_mch_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (vm_loc_id_ref) REFERENCES tb_location_master(loc_id)
) ENGINE=InnoDB;

-- 11. tb_items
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

  FOREIGN KEY (item_category) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 12. tb_rate_card_master
CREATE TABLE tb_rate_card_master (
  rcm_id INT AUTO_INCREMENT PRIMARY KEY,
  rcm_person_id INT NOT NULL,
  rcm_vending_machine_id INT NOT NULL,
  rcm_item_id INT NOT NULL,

  rcm_loc_id INT,                       

  rcm_item_price DECIMAL(10,2),
  rcm_effective_price_from DATE,
  rcm_effective_price_to DATE,
  rcm_status INT DEFAULT 1,

  rcm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  rcm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  rcm_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

  FOREIGN KEY (rcm_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (rcm_vending_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (rcm_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (rcm_loc_id) REFERENCES tb_location_master(loc_id)   
) ENGINE=InnoDB;

-- 13. tb_machine_slots
CREATE TABLE tb_machine_slots (
  slt_id INT AUTO_INCREMENT PRIMARY KEY,
  slt_vending_machine_id INT NOT NULL,
  slt_item_id INT,
  slt_slot_number INT NOT NULL,
  slt_max_capacity INT DEFAULT 10,
  slt_rotations INT DEFAULT 0,
  slt_status INT DEFAULT 1,
  slt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  slt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  slt_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (slt_vending_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (slt_item_id) REFERENCES tb_items(item_id)
) ENGINE=InnoDB;

-- 14. tb_vm_inventory_master
CREATE TABLE tb_vm_inventory_master (
  vmi_id INT AUTO_INCREMENT PRIMARY KEY,

  vmi_slt_id INT NOT NULL,
  vmi_slt_quantity INT NOT NULL,
  vmi_vending_machine_id INT NOT NULL,
  vmi_status INT DEFAULT 1,

  vmi_last_vending_date DATETIME DEFAULT NULL,
  vmi_last_loading_date DATETIME DEFAULT NULL,
  vmi_last_dispense_date DATETIME DEFAULT NULL,

  vmi_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  vmi_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  vmi_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

  FOREIGN KEY (vmi_slt_id)
    REFERENCES tb_machine_slots(slt_id),

  FOREIGN KEY (vmi_vending_machine_id)
    REFERENCES tb_vending_machines(mch_id)
) ENGINE=InnoDB;

-- 15. tb_cart
CREATE TABLE tb_cart (
  crt_id INT AUTO_INCREMENT PRIMARY KEY,
  crt_user_id INT NOT NULL,
  crt_machine_id INT NOT NULL,
  crt_total_pieces INT DEFAULT 0,
  crt_total_amount DECIMAL(10,2),
  crt_status INT,
  crt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  crt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  crt_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (crt_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (crt_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (crt_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 16. tb_cart_items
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
  FOREIGN KEY (cit_item_id) REFERENCES tb_items(item_id)
) ENGINE=InnoDB;

-- 17. tb_orders
CREATE TABLE tb_orders (
  ord_id INT AUTO_INCREMENT PRIMARY KEY,
  ord_user_id INT NOT NULL,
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
  FOREIGN KEY (ord_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (ord_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (ord_cart_id) REFERENCES tb_cart(crt_id),
  FOREIGN KEY (ord_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 18. tb_order_items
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
  FOREIGN KEY (oit_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (oit_item_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 19. tb_dispense_logs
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
  FOREIGN KEY (dsp_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (dsp_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 20. tb_maintenance_logs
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
  FOREIGN KEY (log_mechanic_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (log_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

-- 21. tb_payments (Enhanced with payment features)
CREATE TABLE tb_payments (
  pay_id INT AUTO_INCREMENT PRIMARY KEY,
  pay_user_id INT,
  pay_machine_id INT,
  pay_order_id INT,
  pay_total_amount DECIMAL(10,2),
  pay_status INT,
  pay_payment_mode INT,
  pay_transaction_reference VARCHAR(255),
  pay_remarks TEXT,
  
  -- Payment enhancement fields
<<<<<<< HEAD
  pay_attempt_key VARCHAR(255) UNIQUE,
=======
  pay_idempotency_key VARCHAR(255) UNIQUE,
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
  pay_gateway_payment_id VARCHAR(255),
  pay_gateway_response TEXT,
  pay_failure_reason TEXT,
  pay_refund_amount DECIMAL(10,2) DEFAULT 0.00,
  pay_refund_reference VARCHAR(255),
  pay_retry_count INT DEFAULT 0,
  pay_next_retry_at DATETIME,
<<<<<<< HEAD
=======
  pay_reservation_id VARCHAR(255),
  pay_reservation_status INT DEFAULT 0,
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
  pay_initiated_at DATETIME,
  pay_completed_at DATETIME,
  pay_last_verified_at DATETIME,
  
  pay_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  pay_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  pay_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  
  FOREIGN KEY (pay_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (pay_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (pay_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (pay_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (pay_payment_mode) REFERENCES tb_code_list(cl_id),
  
  -- Indexes for performance
<<<<<<< HEAD
  INDEX idx_pay_attempt_key (pay_attempt_key),
  INDEX idx_pay_gateway_payment_id (pay_gateway_payment_id),
  INDEX idx_pay_status_retry (pay_status, pay_next_retry_at)
) ENGINE=InnoDB;

-- 22. tb_temp_users (Temporary Users Table for Vending Machine Access)
CREATE TABLE tb_temp_users (
  temp_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  temp_session_id VARCHAR(64) NOT NULL UNIQUE,
  temp_name VARCHAR(100) NOT NULL,
  temp_email VARCHAR(255),
  temp_mobile VARCHAR(10),
  temp_device_id VARCHAR(64),
  temp_status INT DEFAULT 1,
  temp_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  temp_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  
  INDEX idx_session_id (temp_session_id),
  INDEX idx_device_id (temp_device_id),
  INDEX idx_email (temp_email)
=======
  INDEX idx_pay_idempotency_key (pay_idempotency_key),
  INDEX idx_pay_gateway_payment_id (pay_gateway_payment_id),
  INDEX idx_pay_status_retry (pay_status, pay_next_retry_at),
  INDEX idx_pay_reservation (pay_reservation_id, pay_reservation_status)
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
) ENGINE=InnoDB;

-- 22. tb_temp_users (Temporary Users Table for Vending Machine Access)
CREATE TABLE tb_temp_users (
  temp_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  temp_session_id VARCHAR(64) NOT NULL UNIQUE,
  temp_name VARCHAR(100) NOT NULL,
  temp_email VARCHAR(255),
  temp_mobile VARCHAR(10),
  temp_device_id VARCHAR(64),
  temp_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  
  INDEX idx_session_id (temp_session_id),
  INDEX idx_device_id (temp_device_id),
  INDEX idx_email (temp_email)
) ENGINE=InnoDB;

<<<<<<< HEAD
-- 23. tb_payment_audit_log (Payment audit log table)
=======
-- 23. tb_inventory_reservations (Inventory reservation tracking)
CREATE TABLE tb_inventory_reservations (
  ir_id INT AUTO_INCREMENT PRIMARY KEY,
  ir_reservation_id VARCHAR(255) UNIQUE NOT NULL,
  ir_order_id INT,
  ir_slot_id INT NOT NULL,
  ir_reserved_quantity INT NOT NULL,
  ir_status INT DEFAULT 1, -- RESERVED
  ir_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  ir_expires_at DATETIME,
  ir_confirmed_at DATETIME,
  ir_released_at DATETIME,
  FOREIGN KEY (ir_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (ir_slot_id) REFERENCES tb_machine_slots(slt_id),
  FOREIGN KEY (ir_status) REFERENCES tb_code_list(cl_id),
  INDEX idx_ir_reservation_id (ir_reservation_id),
  INDEX idx_ir_order_id (ir_order_id),
  INDEX idx_ir_status_expires (ir_status, ir_expires_at)
) ENGINE=InnoDB;

-- 24. tb_payment_audit_log (Payment audit log table)
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
CREATE TABLE tb_payment_audit_log (
  pal_id INT AUTO_INCREMENT PRIMARY KEY,
  pal_payment_id INT NOT NULL,
  pal_action VARCHAR(50) NOT NULL,
  pal_old_status INT,
  pal_new_status INT,
  pal_reason TEXT,
  pal_gateway_response TEXT,
  pal_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
<<<<<<< HEAD
  pal_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
=======
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
  FOREIGN KEY (pal_payment_id) REFERENCES tb_payments(pay_id),
  FOREIGN KEY (pal_old_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (pal_new_status) REFERENCES tb_code_list(cl_id),
  INDEX idx_pal_payment_id (pal_payment_id),
  INDEX idx_pal_action (pal_action),
  INDEX idx_pal_created_at (pal_created_at)
<<<<<<< HEAD
) ENGINE=InnoDB;
=======
) ENGINE=InnoDB;
>>>>>>> bf3c6ef2817cfb157d53eb1fb505535b1e30c3ce
