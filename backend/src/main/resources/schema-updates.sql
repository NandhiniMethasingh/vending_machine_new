-- Schema Updates for Session-based Cart and Order Management
-- This script updates the existing schema to use sessionId instead of userId

-- Update tb_cart table
ALTER TABLE tb_cart 
ADD COLUMN crt_session_id VARCHAR(64) NOT NULL DEFAULT '' AFTER crt_id;

-- Update tb_orders table  
ALTER TABLE tb_orders
ADD COLUMN ord_session_id VARCHAR(64) NOT NULL DEFAULT '' AFTER ord_id;

-- Migrate existing data (if any)
-- This is a simplified migration - in production, you'd need proper session mapping
UPDATE tb_cart SET crt_session_id = CONCAT('session_', crt_id) WHERE crt_session_id = '';
UPDATE tb_orders SET ord_session_id = CONCAT('session_', ord_id) WHERE ord_session_id = '';

-- Drop old foreign key constraints if they exist
-- Note: Adjust constraint names based on your actual schema
-- ALTER TABLE tb_cart DROP FOREIGN KEY fk_cart_user;
-- ALTER TABLE tb_orders DROP FOREIGN KEY fk_orders_user;

-- Drop old user_id columns
ALTER TABLE tb_cart DROP COLUMN crt_user_id;
ALTER TABLE tb_orders DROP COLUMN ord_user_id;

-- Add new indexes for performance
CREATE INDEX idx_cart_session_id ON tb_cart(crt_session_id);
CREATE INDEX idx_cart_session_machine ON tb_cart(crt_session_id, crt_machine_id);
CREATE INDEX idx_orders_session_id ON tb_orders(ord_session_id);
