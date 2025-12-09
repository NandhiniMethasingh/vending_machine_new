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
CREATE TABLE IF NOT EXISTS tb_products (
    prd_id BINARY(16) PRIMARY KEY,
    prd_name VARCHAR(255) NOT NULL,
    prd_description TEXT,
    prd_image_url VARCHAR(500),
    prd_category INT,
    prd_price DECIMAL(10, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name_prd (prd_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create vending machines table
CREATE TABLE IF NOT EXISTS tb_vending_machines (
    mch_id BINARY(16) PRIMARY KEY,
    mch_secret VARCHAR(128) NOT NULL UNIQUE,
    mch_location VARCHAR(255),
    mch_status INT NOT NULL DEFAULT 1,
    mch_last_restocked TIMESTAMP NULL,
    mch_last_maintained TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_secret_mch (mch_secret)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create machine slots table
CREATE TABLE IF NOT EXISTS tb_machine_slots (
    slt_id BINARY(16) PRIMARY KEY,
    slt_machine_id BINARY(16) NOT NULL,
    slt_product_id BINARY(16),
    slt_slot_number INT NOT NULL,
    slt_quantity INT NOT NULL DEFAULT 0,
    slt_max_capacity INT NOT NULL DEFAULT 10,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (slt_machine_id) REFERENCES tb_vending_machines(mch_id) ON DELETE CASCADE,
    FOREIGN KEY (slt_product_id) REFERENCES tb_products(prd_id) ON DELETE SET NULL,
    INDEX idx_machine_slt (slt_machine_id),
    INDEX idx_product_slt (slt_product_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create orders table
CREATE TABLE IF NOT EXISTS tb_orders (
    ord_id BINARY(16) PRIMARY KEY,
    ord_user_id BINARY(16) NOT NULL,
    ord_machine_id BINARY(16) NOT NULL,
    ord_total_amount DECIMAL(10, 2) NOT NULL,
    ord_status INT NOT NULL DEFAULT 1,
    ord_payment_reference VARCHAR(255),
    ord_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ord_updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (ord_user_id) REFERENCES users_tb(user_id_usr) ON DELETE CASCADE,
    FOREIGN KEY (ord_machine_id) REFERENCES tb_vending_machines(mch_id) ON DELETE CASCADE,
    INDEX idx_user_ord (ord_user_id),
    INDEX idx_machine_ord (ord_machine_id),
    INDEX idx_status_ord (ord_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
