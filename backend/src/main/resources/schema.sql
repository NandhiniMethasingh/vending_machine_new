-- Updated DB schema

--Create tb_code_list

CREATE TABLE tb_code_list (
  cl_id INT AUTO_INCREMENT PRIMARY KEY,
  cl_group VARCHAR(255),
  cl_label VARCHAR(255),
  cl_status VARCHAR(50),
  cl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cl_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

--Create tb_location_master

CREATE TABLE tb_location_master (
  loc_id INT AUTO_INCREMENT PRIMARY KEY,
  loc_name INT NOT NULL,
  location_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  location_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (loc_name) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_organization

CREATE TABLE tb_organization (
  org_id INT AUTO_INCREMENT PRIMARY KEY,
  org_name VARCHAR(255),
  org_loc_id INT,
  org_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  org_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (org_loc_id) REFERENCES tb_location_master(loc_id)
) ENGINE=InnoDB;

--Create tb_person_master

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
  person_active INT DEFAULT 0,
  person_location INT DEFAULT 0,
  person_company INT DEFAULT 0,
  person_datereg DATETIME DEFAULT CURRENT_TIMESTAMP,
  person_org_id INT,
  person_company_id INT DEFAULT 0,
  person_department_id INT DEFAULT 0,
  person_marital_status INT,
  person_user_id INT DEFAULT 0,
  person_occupation VARCHAR(45),
  person_image_path VARCHAR(200),
  person_country_uid VARCHAR(45),
  person_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  person_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (person_type) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_sex) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_active) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (person_org_id) REFERENCES tb_organization(org_id)
) ENGINE=InnoDB;

--Create tb_department

CREATE TABLE tb_department (
  dept_id INT AUTO_INCREMENT PRIMARY KEY,
  dept_name VARCHAR(255),
  dept_code VARCHAR(100),
  dept_description VARCHAR(500),
  dept_head_person_id INT,
  dept_org_id INT,
  dept_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  dept_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (dept_head_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (dept_org_id) REFERENCES tb_organization(org_id)
) ENGINE=InnoDB;

--Create tb_employee_master

CREATE TABLE tb_employee_master (
  emp_person_id INT PRIMARY KEY,
  emp_type INT DEFAULT 0,
  emp_id INT DEFAULT 0,
  emp_dept_id INT NOT NULL,
  emp_user_id INT DEFAULT 0,
  emp_grade INT DEFAULT 0,
  emp_doj DATE,
  emp_dol DATE,
  emp_pay_mode INT DEFAULT 0,
  emp_med_nonmed INT DEFAULT 0,
  emp_pf_number VARCHAR(300),
  emp_esi_number VARCHAR(300),
  emp_performance_cycle INT DEFAULT 0,
  emp_currency_id INT DEFAULT 0,
  emp_email TEXT,
  emp_email_hostname TEXT,
  emp_email_password VARCHAR(250),
  emp_notice_period INT DEFAULT 0,
  emp_pan_num VARCHAR(100),
  emp_uan_num VARCHAR(100),
  emp_leave_reason INT DEFAULT 0,
  emp_probation_period TINYINT(1) DEFAULT 0,
  emp_probation_date DATE,
  emp_leave_en_id INT DEFAULT 0,
  emp_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  emp_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (emp_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (emp_dept_id) REFERENCES tb_department(dept_id),
  FOREIGN KEY (emp_type) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (emp_pay_mode) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (emp_med_nonmed) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (emp_currency_id) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (emp_leave_reason) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_customer_master

CREATE TABLE tb_customer_master (
  cus_id INT AUTO_INCREMENT PRIMARY KEY,
  cus_person_id INT NOT NULL,
  cus_user_id INT DEFAULT 0,
  cus_phone VARCHAR(50),
  cus_email VARCHAR(255),
  cus_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cus_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (cus_person_id) REFERENCES tb_person_master(person_id)
) ENGINE=InnoDB;

--Create tb_user

CREATE TABLE tb_user (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  user_person_id INT NOT NULL,
  user_org_id INT,
  user_cus_id INT NOT NULL,
  user_name VARCHAR(255),
  user_email_id VARCHAR(255),
  user_password VARCHAR(255),
  user_status INT NOT NULL,
  user_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  user_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (user_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (user_cus_id) REFERENCES tb_customer_master(cus_id),
  FOREIGN KEY (user_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (user_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_contact_details

CREATE TABLE tb_contact_details (
  cd_id INT AUTO_INCREMENT PRIMARY KEY,
  cd_person_id INT NOT NULL,
  cd_no VARCHAR(250),
  cd_mobile VARCHAR(20),
  cd_streetname1 VARCHAR(100),
  cd_streetname2 VARCHAR(250),
  cd_streetname3 VARCHAR(100),
  cd_flatname VARCHAR(50),
  ct_locality VARCHAR(50),
  cd_city VARCHAR(50),
  cd_state INT,
  cd_country INT,
  cd_pincode INT,
  cd_offphno VARCHAR(50),
  cd_phno VARCHAR(50),
  cd_emailid VARCHAR(255),
  cd_landmark VARCHAR(20),
  cd_name VARCHAR(20),
  cd_default TINYINT(1) DEFAULT 0,
  cd_status INT,
  cd_phoneno VARCHAR(20),
  cd_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cd_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (cd_person_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (cd_state) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (cd_country) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (cd_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_vending_machines

CREATE TABLE tb_vending_machines (
  mch_id INT AUTO_INCREMENT PRIMARY KEY,
  mch_secret VARCHAR(128) UNIQUE NOT NULL,
  mch_org_id INT NOT NULL,
  mch_loc_id INT NOT NULL,
  mch_location VARCHAR(255),
  mch_status INT,
  mch_last_restocked DATETIME,
  mch_last_maintained DATETIME,
  mch_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  mch_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (mch_org_id) REFERENCES tb_organization(org_id),
  FOREIGN KEY (mch_loc_id) REFERENCES tb_location_master(loc_id),
  FOREIGN KEY (mch_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_items

CREATE TABLE tb_items (
  item_id INT AUTO_INCREMENT PRIMARY KEY,
  item_name VARCHAR(255),
  item_description TEXT,
  item_image_url VARCHAR(1024),
  item_category INT,
  item_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  item_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (item_category) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_rate_card_master

CREATE TABLE tb_rate_card_master (
    rcm_id INT(11) NOT NULL AUTO_INCREMENT,
    rcm_person_id INT(11) NOT NULL,
    rcm_machine_id INT(11) NOT NULL,
    rcm_item_id INT(11) NOT NULL,

    rcm_item_price DECIMAL(10,2) DEFAULT 0.00,
    rcm_tax_rate DECIMAL(5,2) NOT NULL,
    rcm_hsn VARCHAR(10) NOT NULL,

    igst_rate DECIMAL(5,2) DEFAULT NULL,
    igst_value DECIMAL(10,2) DEFAULT NULL,

    cgst_rate DECIMAL(5,2) DEFAULT NULL,
    cgst_value DECIMAL(10,2) DEFAULT NULL,

    sgst_rate DECIMAL(5,2) DEFAULT NULL,
    sgst_value DECIMAL(10,2) DEFAULT NULL,

    rcm_effective_price_from DATE DEFAULT NULL,
    rcm_effective_price_to DATE DEFAULT NULL,

    rcm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    rcm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    PRIMARY KEY (rcm_id),

    CONSTRAINT fk_rcm_person
        FOREIGN KEY (rcm_person_id)
        REFERENCES tb_person_master(person_id),

    CONSTRAINT fk_rcm_machine
        FOREIGN KEY (rcm_machine_id)
        REFERENCES tb_vending_machines(mch_id),

    CONSTRAINT fk_rcm_item
        FOREIGN KEY (rcm_item_id)
        REFERENCES tb_items(item_id)
) ENGINE=InnoDB;

--Create tb_machine_slots

CREATE TABLE tb_machine_slots (
  slt_id INT AUTO_INCREMENT PRIMARY KEY,
  slt_machine_id INT NOT NULL,
  slt_item_id INT NOT NULL,
  slt_slot_number INT NOT NULL,
  slt_quantity INT DEFAULT 0,
  slt_max_capacity INT DEFAULT 10,
  slt_rotations INT DEFAULT 0,
  slt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  slt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (slt_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (slt_item_id) REFERENCES tb_items(item_id)
) ENGINE=InnoDB;

--Create tb_cart

CREATE TABLE tb_cart (
  crt_id INT AUTO_INCREMENT PRIMARY KEY,
  crt_user_id INT NOT NULL,
  crt_machine_id INT NOT NULL,
  crt_total_quantity INT DEFAULT 0,
  crt_total_amount DECIMAL(10,2),
  crt_status INT,
  crt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  crt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (crt_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (crt_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (crt_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_cart_items

CREATE TABLE tb_cart_items (
  cit_id INT AUTO_INCREMENT PRIMARY KEY,
  cit_cart_id INT NOT NULL,
  cit_item_id INT NOT NULL,
  cit_quantity INT NOT NULL,
  cit_total_amount DECIMAL(10,2),
  cit_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  cit_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (cit_cart_id) REFERENCES tb_cart(crt_id),
  FOREIGN KEY (cit_item_id) REFERENCES tb_items(item_id)
) ENGINE=InnoDB;

--Create tb_orders

CREATE TABLE tb_orders (
  ord_id INT AUTO_INCREMENT PRIMARY KEY,
  ord_user_id INT NOT NULL,
  ord_machine_id INT NOT NULL,
  ord_cart_id INT,
  ord_total_quantity INT DEFAULT 0,
  ord_total_amount DECIMAL(10,2),
  ord_status INT,
  ord_payment_reference VARCHAR(255),
  ord_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  ord_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (ord_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (ord_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (ord_cart_id) REFERENCES tb_cart(crt_id),
  FOREIGN KEY (ord_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_order_items

CREATE TABLE tb_order_items (
  oit_id INT AUTO_INCREMENT PRIMARY KEY,
  oit_order_id INT NOT NULL,
  oit_slot_id INT NOT NULL,
  oit_item_id INT NOT NULL,
  oit_item_status INT NOT NULL,
  oit_paid_status INT NOT NULL,
  oit_unit_price DECIMAL(10,2),
  oit_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  oit_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (oit_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (oit_slot_id) REFERENCES tb_machine_slots(slt_id),
  FOREIGN KEY (oit_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (oit_item_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (oit_paid_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_dispense_logs

CREATE TABLE tb_dispense_logs (
  dsp_id INT AUTO_INCREMENT PRIMARY KEY,
  dsp_order_id INT NOT NULL,
  dsp_slot_id INT NOT NULL,
  dsp_machine_id INT NOT NULL,
  dsp_quantity INT NOT NULL,
  dsp_status INT,
  dsp_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  dsp_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (dsp_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (dsp_slot_id) REFERENCES tb_machine_slots(slt_id),
  FOREIGN KEY (dsp_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (dsp_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_maintenance_logs

CREATE TABLE tb_maintenance_logs (
  log_id INT AUTO_INCREMENT PRIMARY KEY,
  log_machine_id INT NOT NULL,
  log_mechanic_id INT NOT NULL,
  log_issue TEXT,
  log_status INT,
  log_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  log_resolved_at DATETIME,
  log_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (log_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (log_mechanic_id) REFERENCES tb_person_master(person_id),
  FOREIGN KEY (log_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_payments

CREATE TABLE tb_payments (
  pay_id INT AUTO_INCREMENT PRIMARY KEY,
  pay_user_id INT NOT NULL,
  pay_machine_id INT NOT NULL,
  pay_order_id INT,
  pay_cart_id INT,
  pay_total_amount DECIMAL(10,2),
  pay_status INT,
  pay_payment_mode INT,
  pay_payment_upi_mode VARCHAR(255),
  pay_transaction_reference VARCHAR(255),
  pay_remarks TEXT,
  pay_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  pay_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (pay_user_id) REFERENCES tb_user(user_id),
  FOREIGN KEY (pay_machine_id) REFERENCES tb_vending_machines(mch_id),
  FOREIGN KEY (pay_order_id) REFERENCES tb_orders(ord_id),
  FOREIGN KEY (pay_cart_id) REFERENCES tb_cart(crt_id),
  FOREIGN KEY (pay_status) REFERENCES tb_code_list(cl_id),
  FOREIGN KEY (pay_payment_mode) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;

--Create tb_payment_details

CREATE TABLE tb_payment_details (
  pdt_id INT AUTO_INCREMENT PRIMARY KEY,
  pdt_pay_id INT NOT NULL,
  pdt_item_id INT NOT NULL,
  pdt_quantity INT NOT NULL,
  pdt_unit_price DECIMAL(10,2),
  pdt_subtotal DECIMAL(10,2),
  pdt_dispense_status INT,
  pdt_dispensed_at DATETIME,
  pdt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  pdt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (pdt_pay_id) REFERENCES tb_payments(pay_id),
  FOREIGN KEY (pdt_item_id) REFERENCES tb_items(item_id),
  FOREIGN KEY (pdt_dispense_status) REFERENCES tb_code_list(cl_id)
) ENGINE=InnoDB;





