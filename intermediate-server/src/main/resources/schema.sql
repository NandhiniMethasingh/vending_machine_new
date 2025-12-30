-- Initialize gateway database
CREATE DATABASE IF NOT EXISTS gatewaydb;
USE gatewaydb;

-- Create gateway_routes table
CREATE TABLE IF NOT EXISTS gateway_routes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    route_id VARCHAR(100) NOT NULL UNIQUE,
    path_pattern VARCHAR(500) NOT NULL,
    target_uri VARCHAR(500) NOT NULL,
    strip_prefix_count INT NOT NULL DEFAULT 1,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    description VARCHAR(1000),
    http_method VARCHAR(50) DEFAULT 'ALL'
);

-- Insert default routes
INSERT INTO gateway_routes (route_id, path_pattern, target_uri, description) VALUES
('vending-backend', '/api/**', 'http://localhost:8080', 'Route to vending machine backend'),
('frontend-proxy', '/**', 'http://localhost:4200', 'Route to Angular frontend');

-- Create a test table for MySQL integration testing
CREATE TABLE IF NOT EXISTS test_data (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO test_data (name) VALUES ('Test Record 1'), ('Test Record 2');
