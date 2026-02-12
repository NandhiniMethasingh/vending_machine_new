-- user_id added 26-01-14
ALTER TABLE `tb_cart` 
ADD COLUMN `crt_user_id` INT NULL DEFAULT 0 AFTER `crt_timestamp`;

ALTER TABLE `tb_orders` 
ADD COLUMN `ord_user_id` INT NULL DEFAULT 0 AFTER `ord_timestamp`;

ALTER TABLE `tb_fulfillment` 
ADD COLUMN `ffl_user_id` INT NULL DEFAULT 0 AFTER `ffl_timestamp`;

ALTER TABLE `tb_code_list` 
CHANGE COLUMN `cl_group` `cl_group` VARCHAR(255) NOT NULL ,
DROP PRIMARY KEY,
ADD PRIMARY KEY (`cl_id`, `cl_group`);
;


UPDATE `tb_code_list` SET `cl_id` = '1' WHERE (`cl_id` = '4') and (`cl_group` = 'PERSON_TYPE');
UPDATE `tb_code_list` SET `cl_id` = '2' WHERE (`cl_id` = '5') and (`cl_group` = 'PERSON_TYPE');
UPDATE `tb_code_list` SET `cl_id` = '1' WHERE (`cl_id` = '7') and (`cl_group` = 'ITEM_CATEGORY');
UPDATE `tb_code_list` SET `cl_id` = '3' WHERE (`cl_id` = '6') and (`cl_group` = 'PERSON_TYPE');
UPDATE `tb_code_list` SET `cl_id` = '2' WHERE (`cl_id` = '8') and (`cl_group` = 'ITEM_CATEGORY');
UPDATE `tb_code_list` SET `cl_id` = '3' WHERE (`cl_id` = '9') and (`cl_group` = 'ITEM_CATEGORY');
UPDATE `tb_code_list` SET `cl_id` = '4' WHERE (`cl_id` = '10') and (`cl_group` = 'ITEM_CATEGORY');
UPDATE `tb_code_list` SET `cl_id` = '1' WHERE (`cl_id` = '11') and (`cl_group` = 'PAYMENT_MODE');
UPDATE `tb_code_list` SET `cl_id` = '2' WHERE (`cl_id` = '12') and (`cl_group` = 'PAYMENT_MODE');
UPDATE `tb_code_list` SET `cl_id` = '3' WHERE (`cl_id` = '13') and (`cl_group` = 'PAYMENT_MODE');


ALTER TABLE `tb_code_list` 
DROP COLUMN `cl_timestamp`,
DROP COLUMN `cl_updated_on`,
DROP COLUMN `cl_created_at`;


INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('1', 'CART_STATUS', 'ACTIVE', '1', '1', '1');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('2', 'CART_STATUS', 'CHECKED_OUT', '2', '2', '2');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('3', 'CART_STATUS', 'CLOSED', '3', '3', '3');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('4', 'CART_STATUS', 'ABANDONED', '4', '4', '4');



INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('1', 'ORDER_STATUS', 'CREATED', '1', '1', '1');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('2', 'ORDER_STATUS', 'PAID', '1', '2', '2');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('3', 'ORDER_STATUS', 'VEND_REQUESTED', '1', '3', '3');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('4', 'ORDER_STATUS', 'VENDING_IN_PROGRESS', '1', '4', '4');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('5', 'ORDER_STATUS', 'VEND_SUCCESS', '1', '5', '5');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('6', 'ORDER_STATUS', 'PARTIAL_SUCCESS', '1', '6', '6');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('7', 'ORDER_STATUS', 'VEND_FAILED', '1', '7', '7');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('8', 'ORDER_STATUS', 'CANCELLED', '1', '8', '8');


INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('1', 'PAYMENT_STATUS', 'INITIATED', '1', '1', '1');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('2', 'PAYMENT_STATUS', 'PENDING', '1', '2', '2');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('3', 'PAYMENT_STATUS', 'PAID', '1', '3', '3');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('4', 'PAYMENT_STATUS', 'FAILED', '1', '4', '4');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('5', 'PAYMENT_STATUS', 'CANCELLED', '1', '5', '5');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('6', 'PAYMENT_STATUS', 'REFUND_INITIATED', '1', '6', '6');
INSERT INTO `tb_code_list` (`cl_id`, `cl_group`, `cl_label`, `cl_status`, `cl_order`, `cl_value`) VALUES ('7', 'PAYMENT_STATUS', 'REFUNDED', '1', '6', '7');

ALTER TABLE `tb_code_list` 
CHANGE COLUMN `cl_status` `cl_status` INT NULL DEFAULT '1' ;
UPDATE `vending_machine`.`tb_items_mtr` SET `item_status` = '0' WHERE (`item_id` = '15');
UPDATE `vending_machine`.`tb_items_mtr` SET `item_status` = '0' WHERE `item_id` in (5,6,7,8,9,10,11,12,13,14);


UPDATE `tb_code_list` SET `cl_status` = '0' WHERE (`cl_id` = '2') and (`cl_group` = 'GST_CALCULATION_TYPE');




INSERT INTO tb_code_list VALUES
(1, 'AUDIT_ACTIVITY', 'SIGNUP', 1, 1, 1),
(2, 'AUDIT_ACTIVITY', 'SIGNIN', 1, 2, 2),
(3, 'AUDIT_ACTIVITY', 'LOGOUT', 1, 3, 3);

INSERT INTO tb_code_list VALUES
(1, 'AUDIT_STATUS', 'SUCCESS', 1, 1, 1),
(2, 'AUDIT_STATUS', 'FAILURE', 1, 2, 2);



CREATE TABLE tb_audit_log (
    audit_id INT AUTO_INCREMENT PRIMARY KEY,

    audit_activity INT NOT NULL,
    audit_status INT NOT NULL, -- 1 for success, 2 for failure

    audit_customer_id VARCHAR(30) NULL,
    audit_user_id INT NULL,

    audit_cookie_id BIGINT NULL,

   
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
        FOREIGN KEY (audit_user_id)
        REFERENCES tb_user (user_id),

    CONSTRAINT fk_audit_login_cookie
        FOREIGN KEY (audit_cookie_id)
        REFERENCES tb_login_cookie (login_id),

    CONSTRAINT fk_audit_org
        FOREIGN KEY (audit_org_id)
        REFERENCES tb_organization (org_id)
);


CREATE TABLE tb_login_cookie (
    login_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Customer reference (nullable for failed login)
    login_customer_id VARCHAR(30) NULL,

   
    -- Login attempt tracking
    login_attempt_count INT NOT NULL DEFAULT 0,
    login_last_login_status INT NOT NULL,
    login_last_login_at DATETIME NULL,

    login_org_id INT NOT NULL,

    -- Cookie lifecycle
    login_cookie_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    login_cookie_updated_at DATETIME NULL,

    /* =========================
       FOREIGN KEY CONSTRAINTS
       ========================= */

    CONSTRAINT fk_login_customer
        FOREIGN KEY (login_customer_id)
        REFERENCES tb_customer_mtr (cus_id),

    CONSTRAINT fk_login_status
        FOREIGN KEY (login_last_login_status)
        REFERENCES tb_code_list (cl_id),

    CONSTRAINT fk_login_org
        FOREIGN KEY (login_org_id)
        REFERENCES tb_organization (org_id)
);



INSERT INTO tb_code_list VALUES
(1, 'LOGIN_STATUS', 'SUCCESS', 1, 1, 1),
(2, 'LOGIN_STATUS', 'FAILURE', 1, 1, 1),
(3, 'LOGIN_STATUS', 'LOCKED',  1, 1, 1),
(4, 'LOGIN_STATUS', 'EXPIRED', 1, 1, 1);


--Fully updated code list for all groups

INSERT INTO tb_code_list (cl_id, cl_group, cl_label, cl_status, cl_order, cl_value) VALUES
(1,'AUDIT_ACTIVITY','SIGNUP',1,1,1),
(2,'AUDIT_ACTIVITY','SIGNIN',1,2,2),
(3,'AUDIT_ACTIVITY','LOGOUT',1,3,3),

(1,'AUDIT_OPERATION','SUCCESS',1,1,1),
(2,'AUDIT_OPERATION','FAILURE',1,2,2),

(1,'CART_STATUS','ACTIVE',1,1,1),
(2,'CART_STATUS','CHECKED_OUT',2,2,2),
(3,'CART_STATUS','CLOSED',3,3,3),
(4,'CART_STATUS','ABANDONED',4,4,4),

(1,'GST_CALCULATION_TYPE','INCLUSIVE',1,1,1),
(2,'GST_CALCULATION_TYPE','EXCLUSIVE',0,2,2),

(1,'ITEM_CATEGORY','BEVERAGES',1,1,1),
(2,'ITEM_CATEGORY','SNACKS',1,2,2),
(3,'ITEM_CATEGORY','CANDIES',1,3,3),
(4,'ITEM_CATEGORY','HEALTHY',1,4,4),

(1,'LOGIN_STATUS','SUCCESS',1,1,1),
(2,'LOGIN_STATUS','FAILURE',1,1,1),
(3,'LOGIN_STATUS','LOCKED',1,1,1),
(4,'LOGIN_STATUS','EXPIRED',1,1,1),

(1,'ORDER_STATUS','CREATED',1,1,1),
(2,'ORDER_STATUS','PAID',1,2,2),
(3,'ORDER_STATUS','VEND_REQUESTED',1,3,3),
(4,'ORDER_STATUS','VENDING_IN_PROGRESS',1,4,4),
(5,'ORDER_STATUS','VEND_SUCCESS',1,5,5),
(6,'ORDER_STATUS','PARTIAL_SUCCESS',1,6,6),
(7,'ORDER_STATUS','VEND_FAILED',1,7,7),
(8,'ORDER_STATUS','CANCELLED',1,8,8),

(1,'PAYMENT_MODE','CASH',1,1,1),
(2,'PAYMENT_MODE','CARD',1,2,2),
(3,'PAYMENT_MODE','UPI',1,3,3),

(1,'PAYMENT_STATUS','INITIATED',1,1,1),
(2,'PAYMENT_STATUS','PENDING',1,2,2),
(3,'PAYMENT_STATUS','PAID',1,3,3),
(4,'PAYMENT_STATUS','FAILED',1,4,4),
(5,'PAYMENT_STATUS','CANCELLED',1,5,5),
(6,'PAYMENT_STATUS','REFUND_INITIATED',1,6,6),
(7,'PAYMENT_STATUS','REFUNDED',1,6,7),

(1,'PERSON_TYPE','ADMIN',1,1,1),
(2,'PERSON_TYPE','OPERATOR',1,2,2),
(3,'PERSON_TYPE','CUSTOMER',1,3,3),

(1,'PERSON_STATUS','ACTIVE',1,1,1),
(2,'PERSON_STATUS','INACTIVE',1,2,0),

(1,'LOC_NAME','CHENNAI',1,1,1),
(2,'LOC_NAME','BENGALORE',1,2,2),
(3,'LOC_NAME','MUMBAI',1,3,3),
(4,'LOC_NAME','DELHI',1,4,4),

(1,'CUSTOMER_STATUS','ACTIVE',1,1,1),
(2,'CUSTOMER_STATUS','INACTIVE',1,2,0);
