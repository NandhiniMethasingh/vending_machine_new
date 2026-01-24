-- user_id added 26-01-14
ALTER TABLE `tb_cart` 
ADD COLUMN `crt_user_id` INT NULL DEFAULT 0 AFTER `crt_timestamp`;

ALTER TABLE `tb_orders` 
ADD COLUMN `ord_user_id` INT NULL DEFAULT 0 AFTER `ord_timestamp`;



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

