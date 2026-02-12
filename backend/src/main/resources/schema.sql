  CREATE TABLE tb_code_list (
    cl_id INT AUTO_INCREMENT PRIMARY KEY,
    cl_group VARCHAR(255),
    cl_label VARCHAR(255),
    cl_status INT,
    cl_order INT NOT NULL,
    cl_value INT,
    cl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    cl_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    cl_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
  ) ENGINE=InnoDB;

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

  CREATE TABLE tb_department_mtr (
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
    FOREIGN KEY (emp_dept_id) REFERENCES tb_department_mtr(dept_id),
    FOREIGN KEY (emp_type) REFERENCES tb_code_list(cl_id),
    FOREIGN KEY (emp_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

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

  CREATE TABLE tb_user (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    user_person_id INT NOT NULL,
    user_org_id INT,
    user_name VARCHAR(255),
    user_email_id VARCHAR(255),
    user_password VARCHAR(255) NULL,
    user_mobile VARCHAR(10),
    user_jwt_token VARCHAR(2048),
    user_jwt_expires_at DATETIME,
    user_status INT NOT NULL,
    user_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    user_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    user_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_person_id) REFERENCES tb_person_mtr(person_id),
    FOREIGN KEY (user_org_id) REFERENCES tb_organization(org_id),
    FOREIGN KEY (user_status) REFERENCES tb_code_list(cl_id),
    INDEX idx_user_jwt_token (user_jwt_token),
    INDEX idx_user_jwt_expires (user_jwt_expires_at)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_vending_machines (
    vm_mch_id INT AUTO_INCREMENT PRIMARY KEY,
    vm_mch_serial_number VARCHAR(128) UNIQUE NOT NULL,
    vm_mch_org_id INT NOT NULL,
    vm_mch_status INT,
    vm_mch_last_restocked TIMESTAMP,
    vm_mch_last_maintained TIMESTAMP,
    vm_mch_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    vm_mch_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    vm_mch_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (vm_mch_org_id) REFERENCES tb_organization(org_id),
    FOREIGN KEY (vm_mch_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_vm_location (
    vm_location_id INT AUTO_INCREMENT PRIMARY KEY,
    vm_location_name VARCHAR(255) NOT NULL, 
    vm_org_id INT NOT NULL,         
    vm_status INT DEFAULT 1,          
    vm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    vm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    vm_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (vm_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_vm_location_mapping (
    vm_loc_map_id INT AUTO_INCREMENT PRIMARY KEY,
    vm_loc_vm_mch_id INT NOT NULL,      -- FK to tb_vending_machines
    vm_loc_vm_location_id INT NOT NULL,     -- FK to tb_vm_location
    vm_loc_additional_loc_info VARCHAR(255), 
    vm_date_of_installation DATETIME, 
    vm_date_of_removal DATETIME,        
    vm_loc_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    vm_loc_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    vm_loc_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (vm_loc_vm_location_id) REFERENCES tb_vm_location(vm_location_id),
    FOREIGN KEY (vm_loc_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_items_mtr (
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

  CREATE TABLE tb_vending_machine_row (
    vm_row_id INT AUTO_INCREMENT PRIMARY KEY,
    vm_row_vm_mch_id INT NOT NULL,
    vm_row_number INT NOT NULL,
    vm_row_max_capacity INT DEFAULT 10,
    vm_row_status INT DEFAULT 1,
    vm_row_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    vm_row_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    vm_row_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (vm_row_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (vm_row_status) REFERENCES tb_code_list(cl_id),
    UNIQUE KEY uq_machine_slot (vm_row_vm_mch_id, vm_row_number)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_vm_row_item (
    vmi_id INT AUTO_INCREMENT PRIMARY KEY,
    vmi_vm_mch_id INT NOT NULL,
    vmi_row_id INT NOT NULL,
    vmi_item_id INT NOT NULL,
    vmi_status INT DEFAULT 1,
    vmi_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    vmi_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    vmi_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (vmi_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (vmi_row_id) REFERENCES tb_vending_machine_row(vm_row_id),
    FOREIGN KEY (vmi_item_id) REFERENCES tb_items_mtr(item_id),
    FOREIGN KEY (vmi_status) REFERENCES tb_code_list(cl_id),

    UNIQUE KEY uq_vm_slot (vmi_vm_mch_id, vmi_row_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_vm_row_stock (
    vms_id INT AUTO_INCREMENT PRIMARY KEY,
    vms_vmi_id INT NOT NULL,
    vms_quantity INT NOT NULL,
    vms_last_vending_date DATETIME,
    vms_last_loading_date DATETIME,
    vms_last_dispense_date DATETIME,
    vms_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    vms_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    vms_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (vms_vmi_id) REFERENCES tb_vm_row_item(vmi_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_rate_card_mtr (
    rcm_id INT AUTO_INCREMENT PRIMARY KEY,
    rcm_person_id INT NOT NULL,
    rcm_item_id INT NOT NULL,
    rcm_vm_location_id INT,
    rcm_item_price DECIMAL(10,2),
    rcm_effective_date_from DATE,
    rcm_effective_date_to DATE,
    rcm_status INT DEFAULT 1,
    rcm_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    rcm_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    rcm_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (rcm_person_id) REFERENCES tb_person_mtr(person_id),
    FOREIGN KEY (rcm_item_id) REFERENCES tb_items_mtr(item_id),
    FOREIGN KEY (rcm_vm_location_id) REFERENCES tb_vm_location(vm_location_id),
    FOREIGN KEY (rcm_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_cart (
    crt_id INT AUTO_INCREMENT PRIMARY KEY,
    crt_session_id VARCHAR(64) NOT NULL,
    crt_vm_mch_id INT NOT NULL,
    crt_user_id INT NULL,
    crt_cus_person_id INT NULL,
    crt_total_pieces INT DEFAULT 0,
    crt_total_amount DECIMAL(10,2),
    crt_status INT,
    crt_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    crt_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    crt_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (crt_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (crt_user_id) REFERENCES tb_user(user_id),
    FOREIGN KEY (crt_cus_person_id) REFERENCES tb_person_mtr(person_id),
    FOREIGN KEY (crt_status) REFERENCES tb_code_list(cl_id),
    INDEX idx_cart_session_id (crt_session_id),
    INDEX idx_cart_session_machine (crt_session_id, crt_vm_mch_id),
    INDEX idx_cart_user_id (crt_user_id)
  ) ENGINE=InnoDB;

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
    FOREIGN KEY (cit_item_id) REFERENCES tb_items_mtr(item_id),
    FOREIGN KEY (cit_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_orders (
    ord_id INT AUTO_INCREMENT PRIMARY KEY,
    ord_session_id VARCHAR(64) NOT NULL,
    ord_vm_mch_id INT NOT NULL,
    ord_cart_id INT,
    ord_user_id INT,
    ord_paid_status INT NOT NULL,
    ord_total_quantity INT,
    ord_total_amount DECIMAL(10,2),
    ord_status INT,
    ord_payment_reference VARCHAR(255),
    ord_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    ord_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    ord_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ord_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (ord_cart_id) REFERENCES tb_cart(crt_id),
    FOREIGN KEY (ord_user_id) REFERENCES tb_user(user_id),
    FOREIGN KEY (ord_paid_status) REFERENCES tb_code_list(cl_id),
    FOREIGN KEY (ord_status) REFERENCES tb_code_list(cl_id),
    FOREIGN KEY (ord_session_id) REFERENCES tb_cart(crt_session_id),
    INDEX idx_orders_session_id (ord_session_id),
    INDEX idx_orders_user_id (ord_user_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_order_items (
    oit_id INT AUTO_INCREMENT PRIMARY KEY,
    oit_order_id INT NOT NULL,
    oit_item_id INT NOT NULL,
    oit_item_status INT,
    oit_unit_price DECIMAL(10,2),
    oit_total_quantity INT,
    oit_total_amount DECIMAL(10,2),
    oit_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    oit_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    oit_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (oit_order_id) REFERENCES tb_orders(ord_id),
    FOREIGN KEY (oit_item_id) REFERENCES tb_items_mtr(item_id),
    FOREIGN KEY (oit_item_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_dispense_logs (
    dsp_id INT AUTO_INCREMENT PRIMARY KEY,
    dsp_order_id INT,
    dsp_row_id INT,
    dsp_vm_mch_id INT,
    dsp_quantity INT DEFAULT 1,
    dsp_status INT,
    dsp_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    dsp_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    dsp_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (dsp_order_id) REFERENCES tb_orders(ord_id),
    FOREIGN KEY (dsp_row_id) REFERENCES tb_vending_machine_row(vm_row_id),
    FOREIGN KEY (dsp_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (dsp_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;


  CREATE TABLE tb_payments (
    pay_id INT AUTO_INCREMENT PRIMARY KEY,
    pay_session_id VARCHAR(64),
    pay_vm_mch_id INT,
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
    FOREIGN KEY (pay_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (pay_order_id) REFERENCES tb_orders(ord_id),
    FOREIGN KEY (pay_status) REFERENCES tb_code_list(cl_id),
    FOREIGN KEY (pay_payment_mode) REFERENCES tb_code_list(cl_id),
    FOREIGN KEY (pay_session_id) REFERENCES tb_cart(crt_session_id),
    
    -- Indexes for performance
    INDEX idx_pay_session_id (pay_session_id),
    INDEX idx_pay_attempt_key (pay_attempt_key),
    INDEX idx_pay_gateway_payment_id (pay_gateway_payment_id),
    INDEX idx_pay_status_retry (pay_status, pay_next_retry_at)
  ) ENGINE=InnoDB;


  CREATE TABLE tb_fulfillment (
    ffl_id INT AUTO_INCREMENT PRIMARY KEY,
    ffl_order_id INT NOT NULL,
    ffl_vm_mch_id INT NOT NULL,
    ffl_status INT NOT NULL,     --
    ffl_initiated_at DATETIME,
    ffl_completed_at DATETIME,
    ffl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    ffl_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    ffl_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (ffl_order_id) REFERENCES tb_orders(ord_id),
    FOREIGN KEY (ffl_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (ffl_status) REFERENCES tb_code_list(cl_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_fulfillment_items (
    ffli_id INT AUTO_INCREMENT PRIMARY KEY,
    ffli_ffl_id INT NOT NULL,
    ffli_vm_mch_id INT NOT NULL,
    ffli_row_id INT NOT NULL,
    ffli_item_id INT NOT NULL,
    ffli_quantity INT NOT NULL,
    ffli_requested_qty INT NOT NULL,
    ffli_delivered_qty INT NOT NULL,
    ffli_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    ffli_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    ffli_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (ffli_ffl_id) REFERENCES tb_fulfillment(ffl_id),
    FOREIGN KEY (ffli_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (ffli_row_id) REFERENCES tb_vending_machine_row(vm_row_id),
    FOREIGN KEY (ffli_item_id) REFERENCES tb_items_mtr(item_id)
  ) ENGINE=InnoDB;

  CREATE TABLE tb_vm_refill (
    rfl_id INT AUTO_INCREMENT PRIMARY KEY,
    rfl_vm_mch_id INT NOT NULL,          
    rfl_row_id INT NOT NULL,            
    rfl_item_id INT NOT NULL,           
    rfl_quantity INT NOT NULL,            
    rfl_person_id INT NOT NULL,           
    rfl_refill_date DATETIME NOT NULL,
    rfl_last_date_of_refill DATETIME NOT NULL,     
    rfl_status INT DEFAULT 1,             
    rfl_created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    rfl_updated_on DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    rfl_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (rfl_vm_mch_id) REFERENCES tb_vending_machines(vm_mch_id),
    FOREIGN KEY (rfl_row_id) REFERENCES tb_vending_machine_row(vm_row_id),
    FOREIGN KEY (rfl_item_id) REFERENCES tb_items_mtr(item_id),
    FOREIGN KEY (rfl_person_id) REFERENCES tb_person_mtr(person_id),
    FOREIGN KEY (rfl_status) REFERENCES tb_code_list(cl_id),
    INDEX idx_refill_machine (rfl_vm_mch_id),
    INDEX idx_refill_person (rfl_person_id),
    INDEX idx_refill_date (rfl_refill_date)
  ) ENGINE=InnoDB;


CREATE TABLE tb_audit_log (
    audit_id INT AUTO_INCREMENT PRIMARY KEY,

    audit_activity INT NOT NULL,
    audit_operation INT NOT NULL,

    audit_customer_id VARCHAR(30) NULL,
    audit_person_id INT NULL,

    audit_cookie_id BIGINT NULL,

    login_audit_id INT NOT NULL DEFAULT 0,
    audit_session_id INT NULL,

    audit_org_id INT NOT NULL,

    audit_information VARCHAR(255) NULL,
    audit_created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_audit_activity
        FOREIGN KEY (audit_activity)
        REFERENCES tb_code_list (cl_id),

    CONSTRAINT fk_audit_operation
        FOREIGN KEY (audit_operation)
        REFERENCES tb_code_list (cl_id),

    CONSTRAINT fk_audit_customer
        FOREIGN KEY (audit_customer_id)
        REFERENCES tb_customer_mtr (cus_id),

    CONSTRAINT fk_audit_person
        FOREIGN KEY (audit_person_id)
        REFERENCES tb_person_mtr (person_id),

    CONSTRAINT fk_audit_login_cookie
        FOREIGN KEY (audit_login_cookie_id)
        REFERENCES tb_login_cookie (login_id),

    CONSTRAINT fk_audit_org
        FOREIGN KEY (audit_org_id)
        REFERENCES tb_organization (org_id)
);


CREATE TABLE tb_login_cookie (
    login_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Customer reference (nullable for failed login)
    login_customer_id VARCHAR(30) NULL,

    -- Grouping ID for login attempts (matches tb_audit_log.login_audit_id)
    login_audit_id INT NOT NULL,

    -- Login attempt tracking
    login_attempt_count INT NOT NULL DEFAULT 0,
    login_last_login_status INT NOT NULL,
    login_last_login_at DATETIME NULL,

    login_org_id INT NOT NULL,

    -- Cookie lifecycle
    login_cookie_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    login_cookie_expiry_at DATETIME NOT NULL,
    login_cookie_updated_at DATETIME NULL,

    /* =========================
       FOREIGN KEY CONSTRAINTS
       ========================= */

    CONSTRAINT fk_login_customer
        FOREIGN KEY (login_customer_id)
        REFERENCES tb_customer_mtr (cus_id),

    CONSTRAINT fk_login_login_status
        FOREIGN KEY (login_last_login_status)
        REFERENCES tb_code_list (cl_id),

    CONSTRAINT fk_login_org
        FOREIGN KEY (login_org_id)
        REFERENCES tb_organization (org_id)
);



