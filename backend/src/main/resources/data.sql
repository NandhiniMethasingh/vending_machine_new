-- Insert sample users (password is 'password123' hashed with BCrypt)
INSERT INTO users_tb (user_id_usr, email_usr, password_hash_usr, full_name_usr, phone_usr, role_usr, created_at_usr) VALUES
    (UNHEX(REPLACE('11111111-1111-1111-1111-111111111111', '-', '')), 'admin@vending.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Admin User', '1234567890', 'ADMIN', NOW() - INTERVAL 30 DAY),
    (UNHEX(REPLACE('22222222-2222-2222-2222-222222222222', '-', '')), 'customer1@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'John Doe', '1234567891', 'CUSTOMER', NOW() - INTERVAL 15 DAY),
    (UNHEX(REPLACE('33333333-3333-3333-3333-333333333333', '-', '')), 'customer2@example.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Jane Smith', '1234567892', 'CUSTOMER', NOW() - INTERVAL 7 DAY);

-- Insert sample products
INSERT INTO products_tb (product_id_prd, name_prd, description_prd, price_prd, quantity_prd, image_url_prd, is_available_prd) VALUES
    (UNHEX(REPLACE('44444444-4444-4444-4444-444444444444', '-', '')), 'Mineral Water', '500ml bottle of natural mineral water', 1.50, 100, 'https://example.com/water.jpg', true),
    (UNHEX(REPLACE('55555555-5555-5555-5555-555555555555', '-', '')), 'Energy Drink', '250ml can of energy drink', 2.50, 50, 'https://example.com/energy.jpg', true),
    (UNHEX(REPLACE('66666666-6666-6666-6666-666666666666', '-', '')), 'Chocolate Bar', '100g milk chocolate bar', 1.80, 75, 'https://example.com/chocolate.jpg', true),
    (UNHEX(REPLACE('77777777-7777-7777-7777-777777777777', '-', '')), 'Potato Chips', '150g bag of salted chips', 2.00, 60, 'https://example.com/chips.jpg', true),
    (UNHEX(REPLACE('88888888-8888-8888-8888-888888888888', '-', '')), 'Fruit Juice', '330ml carton of orange juice', 2.20, 40, 'https://example.com/juice.jpg', true),
    (UNHEX(REPLACE('99999999-9999-9999-9999-999999999999', '-', '')), 'Granola Bar', 'Oats and honey granola bar', 1.20, 30, 'https://example.com/granola.jpg', false);

-- Insert sample orders
INSERT INTO orders_tb (order_id_ord, user_id_ord, total_amount_ord, status_ord, created_at_ord) VALUES
    (UNHEX(REPLACE('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '-', '')), UNHEX(REPLACE('22222222-2222-2222-2222-222222222222', '-', '')), 5.80, 'COMPLETED', NOW() - INTERVAL 5 DAY),
    (UNHEX(REPLACE('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', '-', '')), UNHEX(REPLACE('22222222-2222-2222-2222-222222222222', '-', '')), 3.30, 'COMPLETED', NOW() - INTERVAL 2 DAY),
    (UNHEX(REPLACE('cccccccc-cccc-cccc-cccc-cccccccccccc', '-', '')), UNHEX(REPLACE('33333333-3333-3333-3333-333333333333', '-', '')), 4.00, 'PENDING', NOW() - INTERVAL 1 HOUR);

-- Insert sample order items
INSERT INTO order_items_tb (order_item_id_oit, order_id_oit, product_id_oit, quantity_oit, price_oit) VALUES
    (UNHEX(REPLACE('dddddddd-dddd-dddd-dddd-dddddddddddd', '-', '')), UNHEX(REPLACE('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '-', '')), UNHEX(REPLACE('44444444-4444-4444-4444-444444444444', '-', '')), 2, 1.50),
    (UNHEX(REPLACE('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', '-', '')), UNHEX(REPLACE('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '-', '')), UNHEX(REPLACE('66666666-6666-6666-6666-666666666666', '-', '')), 1, 1.80),
    (UNHEX(REPLACE('ffffffff-ffff-ffff-ffff-ffffffffffff', '-', '')), UNHEX(REPLACE('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '-', '')), UNHEX(REPLACE('77777777-7777-7777-7777-777777777777', '-', '')), 1, 2.00),
    (UNHEX(REPLACE('11111111-1111-1111-1111-111111111112', '-', '')), UNHEX(REPLACE('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', '-', '')), UNHEX(REPLACE('55555555-5555-5555-5555-555555555555', '-', '')), 1, 2.50),
    (UNHEX(REPLACE('22222222-2222-2222-2222-222222222223', '-', '')), UNHEX(REPLACE('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', '-', '')), UNHEX(REPLACE('88888888-8888-8888-8888-888888888888', '-', '')), 1, 2.20),
    (UNHEX(REPLACE('33333333-3333-3333-3333-333333333334', '-', '')), UNHEX(REPLACE('cccccccc-cccc-cccc-cccc-cccccccccccc', '-', '')), UNHEX(REPLACE('77777777-7777-7777-7777-777777777777', '-', '')), 2, 2.00);
