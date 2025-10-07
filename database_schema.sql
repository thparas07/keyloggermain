-- Keylogger Database Schema
-- Run this script in your MySQL database to create the required tables

-- Create database (optional - you can create this manually)
CREATE DATABASE IF NOT EXISTS keylogger_db;
USE keylogger_db;

-- Create the main key_logs table
CREATE TABLE IF NOT EXISTS key_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    log_content TEXT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    device_id VARCHAR(255),
    app_name VARCHAR(255),
    session_id VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create an index on timestamp for better query performance
CREATE INDEX idx_timestamp ON key_logs(timestamp);

-- Create an index on device_id for filtering by device
CREATE INDEX idx_device_id ON key_logs(device_id);

-- Create a table for device information (optional)
CREATE TABLE IF NOT EXISTS devices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    device_id VARCHAR(255) UNIQUE NOT NULL,
    device_model VARCHAR(255),
    android_version VARCHAR(50),
    app_version VARCHAR(50),
    first_seen TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_seen TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create a table for sessions (optional)
CREATE TABLE IF NOT EXISTS sessions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    session_id VARCHAR(255) UNIQUE NOT NULL,
    device_id VARCHAR(255),
    start_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    end_time TIMESTAMP NULL,
    total_keys INT DEFAULT 0,
    FOREIGN KEY (device_id) REFERENCES devices(device_id) ON DELETE CASCADE
);

-- Insert sample data (optional)
-- INSERT INTO devices (device_id, device_model, android_version, app_version) 
-- VALUES ('sample_device_001', 'Samsung Galaxy S21', 'Android 12', '1.0');

-- Show table structure
DESCRIBE key_logs;
DESCRIBE devices;
DESCRIBE sessions;

-- Show sample queries
-- SELECT * FROM key_logs ORDER BY timestamp DESC LIMIT 10;
-- SELECT device_id, COUNT(*) as log_count FROM key_logs GROUP BY device_id;
-- SELECT DATE(timestamp) as date, COUNT(*) as daily_logs FROM key_logs GROUP BY DATE(timestamp);
