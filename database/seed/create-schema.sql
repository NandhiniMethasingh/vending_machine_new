-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS vending_machine;
USE vending_machine;

-- 1. person_master
CREATE TABLE person_master (
    person_id INT AUTO_INCREMENT PRIMARY KEY,
    person_name VARCHAR(255) NOT NULL,
    person_type INT,
    person_status INT,
    person_gender INT,
    person_dob DATE,
    person_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    person_last_login TIMESTAMP NULL,
    person_organization_id INT,
    INDEX idx_person_type (person_type),
    INDEX idx_person_status (person_status),
    INDEX idx_person_org (person_organization_id)
);

-- 2. customer_master
CREATE TABLE customer_master (
    cus_id INT AUTO_INCREMENT PRIMARY KEY,
    FOREIGN KEY (cus_id) REFERENCES person_master(person_id) ON DELETE CASCADE
);

-- 3. staff_master
CREATE TABLE staff_master (
    stf_id INT AUTO_INCREMENT PRIMARY KEY,
    stf_role INT,
    stf_org_id INT,
    FOREIGN KEY (stf_id) REFERENCES person_master(person_id) ON DELETE CASCADE,
    INDEX idx_staff_role (stf_role),
    INDEX idx_staff_org (stf_org_id)
);

-- 4. contact_details
CREATE TABLE contact_details (
    cnt_id INT AUTO_INCREMENT PRIMARY KEY,
    cnt_person_id INT NOT NULL,
    cnt_email VARCHAR(255) UNIQUE,
    cnt_phone VARCHAR(20),
    FOREIGN KEY (cnt_person_id) REFERENCES person_master(person_id) ON DELETE CASCADE,
    INDEX idx_contact_person (cnt_person_id)
);

-- 5. tb_user
CREATE TABLE tb_user (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(255) UNIQUE NOT NULL,
    user_password VARCHAR(255) NOT NULL,
    user_person_id INT NOT NULL,
    FOREIGN KEY (user_person_id) REFERENCES person_master(person_id) ON DELETE CASCADE,
    INDEX idx_user_person (user_person_id)
);

-- 6. organization
CREATE TABLE organization (
    org_id INT AUTO_INCREMENT PRIMARY KEY,
    org_name VARCHAR(255) NOT NULL,
    org_place_id INT
);

-- 7. code_list
CREATE TABLE code_list (
    cl_id INT AUTO_INCREMENT PRIMARY KEY,
    cl_group VARCHAR(100) NOT NULL,
    cl_label VARCHAR(255) NOT NULL,
    cl_status INT DEFAULT 1,
    INDEX idx_code_group (cl_group)
);

-- 8. tb_products
CREATE TABLE tb_products (
    prd_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    prd_name VARCHAR(255) NOT NULL,
    prd_description TEXT,
    prd_image_url VARCHAR(500),
    prd_category INT,
    INDEX idx_product_category (prd_category),
    FOREIGN KEY (prd_category) REFERENCES code_list(cl_id)
);

-- 9. tb_vending_machines
CREATE TABLE tb_vending_machines (
    mch_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    mch_scrt CHAR(6) NOT NULL UNIQUE 
        DEFAULT (SUBSTRING(REPLACE(UUID(), '-', ''), 1, 6)), -- New Auto-Generated Unique Code
    mch_location VARCHAR(500) NOT NULL,
    mch_qr_image_url VARCHAR(500),
    mch_status INT,
    mch_last_restocked TIMESTAMP NULL,
    mch_last_maintained TIMESTAMP NULL,
    INDEX idx_machine_status (mch_status),
    FOREIGN KEY (mch_status) REFERENCES code_list(cl_id)
);

-- 10. tb_machine_slots
CREATE TABLE tb_machine_slots (
    slt_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    slt_machine_id BIGINT NOT NULL,
    slt_product_id BIGINT,
    slt_slot_number INT NOT NULL,
    slt_quantity INT DEFAULT 0,
    slt_max_capacity INT NOT NULL,
    slt_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (slt_machine_id) REFERENCES tb_vending_machines(mch_id) ON DELETE CASCADE,
    FOREIGN KEY (slt_product_id) REFERENCES tb_products(prd_id),
    UNIQUE KEY uk_machine_slot (slt_machine_id, slt_slot_number)
);

-- 11. tb_cart
CREATE TABLE tb_cart (
    crt_id INT AUTO_INCREMENT PRIMARY KEY,
    crt_user_id INT NOT NULL,
    crt_machine_id BIGINT NOT NULL,
    crt_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (crt_user_id) REFERENCES person_master(person_id) ON DELETE CASCADE,
    FOREIGN KEY (crt_machine_id) REFERENCES tb_vending_machines(mch_id) ON DELETE CASCADE
);

-- 12. tb_cart_items
CREATE TABLE tb_cart_items (
    cit_id INT AUTO_INCREMENT PRIMARY KEY,
    cit_cart_id INT NOT NULL,
    cit_slot_id BIGINT NOT NULL,
    cit_quantity INT NOT NULL,
    cit_total_amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (cit_cart_id) REFERENCES tb_cart(crt_id) ON DELETE CASCADE,
    FOREIGN KEY (cit_slot_id) REFERENCES tb_machine_slots(slt_id)
);

-- 13. tb_orders
CREATE TABLE tb_orders (
    ord_id INT AUTO_INCREMENT PRIMARY KEY,
    ord_user_id INT NOT NULL,
    ord_machine_id BIGINT NOT NULL,
    ord_total_amount DECIMAL(10,2) NOT NULL,
    ord_status INT,
    ord_payment_reference VARCHAR(255),
    ord_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ord_user_id) REFERENCES person_master(person_id),
    FOREIGN KEY (ord_machine_id) REFERENCES tb_vending_machines(mch_id),
    FOREIGN KEY (ord_status) REFERENCES code_list(cl_id)
);

-- 14. tb_order_items
CREATE TABLE tb_order_items (
    oit_id INT AUTO_INCREMENT PRIMARY KEY,
    oit_order_id INT NOT NULL,
    oit_slot_id BIGINT NOT NULL,
    oit_quantity INT NOT NULL,
    oit_unit_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (oit_order_id) REFERENCES tb_orders(ord_id) ON DELETE CASCADE,
    FOREIGN KEY (oit_slot_id) REFERENCES tb_machine_slots(slt_id)
);

-- 15. tb_dispense_logs
CREATE TABLE tb_dispense_logs (
    dsp_id INT AUTO_INCREMENT PRIMARY KEY,
    dsp_order_id INT NOT NULL,
    dsp_slot_id BIGINT NOT NULL,
    dsp_quantity INT NOT NULL,
    dsp_status INT,
    dsp_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (dsp_order_id) REFERENCES tb_orders(ord_id),
    FOREIGN KEY (dsp_slot_id) REFERENCES tb_machine_slots(slt_id),
    FOREIGN KEY (dsp_status) REFERENCES code_list(cl_id)
);

-- 16. tb_maintenance_logs
CREATE TABLE tb_maintenance_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    log_machine_id BIGINT NOT NULL,
    log_mechanic_id INT,
    log_issue TEXT NOT NULL,
    log_status INT,
    log_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    log_resolved_at TIMESTAMP NULL,
    FOREIGN KEY (log_machine_id) REFERENCES tb_vending_machines(mch_id),
    FOREIGN KEY (log_mechanic_id) REFERENCES person_master(person_id),
    FOREIGN KEY (log_status) REFERENCES code_list(cl_id)
);

-- 17. tb_transaction_history
CREATE TABLE tb_transaction_history (
    th_id INT AUTO_INCREMENT PRIMARY KEY,
    th_order_id INT NOT NULL,
    th_user_id INT NOT NULL,
    th_time_of_transaction TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    th_amount DECIMAL(10,2) NOT NULL,
    th_status INT,
    FOREIGN KEY (th_order_id) REFERENCES tb_orders(ord_id),
    FOREIGN KEY (th_user_id) REFERENCES person_master(person_id),
    FOREIGN KEY (th_status) REFERENCES code_list(cl_id)
);

-- 18. tb_payments
CREATE TABLE tb_payments (
    pay_id INT AUTO_INCREMENT PRIMARY KEY,
    pay_user_id INT NOT NULL,
    pay_machine_id BIGINT NOT NULL,
    pay_total_amount DECIMAL(10,2) NOT NULL,
    pay_status INT,
    pay_transaction_reference VARCHAR(255),
    pay_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    pay_updated_at TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    pay_remarks TEXT,
    FOREIGN KEY (pay_user_id) REFERENCES person_master(person_id),
    FOREIGN KEY (pay_machine_id) REFERENCES tb_vending_machines(mch_id),
    FOREIGN KEY (pay_status) REFERENCES code_list(cl_id)
);

-- 19. tb_payment_details
CREATE TABLE tb_payment_details (
    pdt_id INT AUTO_INCREMENT PRIMARY KEY,
    pdt_pay_id INT NOT NULL,
    pdt_prd_id BIGINT NOT NULL,
    pdt_quantity INT NOT NULL,
    pdt_unit_price DECIMAL(10,2) NOT NULL,
    pdt_subtotal DECIMAL(10,2) NOT NULL,
    pdt_dispense_status INT,
    pdt_dispensed_at TIMESTAMP NULL,
    FOREIGN KEY (pdt_pay_id) REFERENCES tb_payments(pay_id) ON DELETE CASCADE,
    FOREIGN KEY (pdt_prd_id) REFERENCES tb_products(prd_id),
    FOREIGN KEY (pdt_dispense_status) REFERENCES code_list(cl_id)
);

-- Add foreign key constraints that were missing
ALTER TABLE person_master 
ADD FOREIGN KEY (person_type) REFERENCES code_list(cl_id),
ADD FOREIGN KEY (person_status) REFERENCES code_list(cl_id),
ADD FOREIGN KEY (person_gender) REFERENCES code_list(cl_id),
ADD FOREIGN KEY (person_organization_id) REFERENCES organization(org_id);

ALTER TABLE staff_master 
ADD FOREIGN KEY (stf_role) REFERENCES code_list(cl_id),
ADD FOREIGN KEY (stf_org_id) REFERENCES organization(org_id);

ALTER TABLE organization 
ADD FOREIGN KEY (org_place_id) REFERENCES code_list(cl_id);
