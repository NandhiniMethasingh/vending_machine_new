-- Create users table
CREATE TABLE IF NOT EXISTS users_tb (
    user_id_usr BINARY(16) PRIMARY KEY,
    email_usr VARCHAR(255) NOT NULL UNIQUE,
    password_hash_usr VARCHAR(255) NOT NULL,
    full_name_usr VARCHAR(255),
    phone_usr VARCHAR(50),
    role_usr VARCHAR(20) NOT NULL DEFAULT 'CUSTOMER',
    created_at_usr TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login_usr TIMESTAMP NULL,
    INDEX idx_email_usr (email_usr)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create products table
CREATE TABLE IF NOT EXISTS products_tb (
    product_id_prd BINARY(16) PRIMARY KEY,
    name_prd VARCHAR(255) NOT NULL,
    description_prd TEXT,
    price_prd DECIMAL(10, 2) NOT NULL,
    quantity_prd INT NOT NULL DEFAULT 0,
    image_url_prd VARCHAR(512),
    is_available_prd BOOLEAN DEFAULT true,
    created_at_prd TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at_prd TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name_prd (name_prd),
    INDEX idx_available_prd (is_available_prd)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create orders table
CREATE TABLE IF NOT EXISTS orders_tb (
    order_id_ord BINARY(16) PRIMARY KEY,
    user_id_ord BINARY(16) NOT NULL,
    total_amount_ord DECIMAL(10, 2) NOT NULL,
    status_ord VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at_ord TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at_ord TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id_ord) REFERENCES users_tb(user_id_usr) ON DELETE CASCADE,
    INDEX idx_user_ord (user_id_ord),
    INDEX idx_status_ord (status_ord)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create order_items table
CREATE TABLE IF NOT EXISTS order_items_tb (
    order_item_id_oit BINARY(16) PRIMARY KEY,
    order_id_oit BINARY(16) NOT NULL,
    product_id_oit BINARY(16) NOT NULL,
    quantity_oit INT NOT NULL,
    price_oit DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id_oit) REFERENCES orders_tb(order_id_ord) ON DELETE CASCADE,
    FOREIGN KEY (product_id_oit) REFERENCES products_tb(product_id_prd) ON DELETE CASCADE,
    INDEX idx_order_oit (order_id_oit)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
