-- user_id added 26-01-14
ALTER TABLE `tb_cart` 
ADD COLUMN `crt_user_id` INT NULL DEFAULT 0 AFTER `crt_timestamp`;

ALTER TABLE `tb_orders` 
ADD COLUMN `ord_user_id` INT NULL DEFAULT 0 AFTER `ord_timestamp`
