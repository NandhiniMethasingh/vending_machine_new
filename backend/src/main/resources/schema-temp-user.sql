-- Temporary Users Table for Vending Machine Access (No Expiry)
CREATE TABLE tb_temp_users (
  temp_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  temp_session_id VARCHAR(64) NOT NULL UNIQUE,
  temp_name VARCHAR(100) NOT NULL,
  temp_email VARCHAR(255),
  temp_mobile VARCHAR(10),
  temp_device_id VARCHAR(64),
  temp_created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  
  INDEX idx_session_id (temp_session_id),
  INDEX idx_device_id (temp_device_id),
  INDEX idx_email (temp_email)
) ENGINE=InnoDB;