package com.example.keylogger;

/**
 * Example Database Configuration
 * Copy this to DatabaseConfig.java and update with your actual values
 */
public class DatabaseConfig_Example {
    
    // MySQL Server Configuration Examples
    
    // For local development with XAMPP/WAMP:
    public static final String DB_HOST_LOCAL = "192.168.1.100"; // Your computer's IP address
    public static final String DB_PORT = "3306";
    public static final String DB_NAME = "keylogger_db";
    public static final String DB_USER = "keylogger_user";
    public static final String DB_PASSWORD = "your_secure_password";
    
    // For Android Emulator connecting to host machine:
    public static final String DB_HOST_EMULATOR = "10.0.2.2"; // Special IP for emulator
    
    // For remote server:
    public static final String DB_HOST_REMOTE = "your-server.com";
    
    // Example configurations for different scenarios:
    
    // Scenario 1: Local XAMPP on Windows/Mac
    // DB_HOST = "192.168.1.100" (find your IP with ipconfig/ifconfig)
    // DB_PORT = "3306"
    // DB_NAME = "keylogger_db"
    // DB_USER = "root" (or create a new user)
    // DB_PASSWORD = "your_xampp_password"
    
    // Scenario 2: Android Emulator to Host
    // DB_HOST = "10.0.2.2"
    // DB_PORT = "3306"
    // DB_NAME = "keylogger_db"
    // DB_USER = "keylogger_user"
    // DB_PASSWORD = "your_password"
    
    // Scenario 3: Remote MySQL Server
    // DB_HOST = "your-server.com"
    // DB_PORT = "3306"
    // DB_NAME = "keylogger_db"
    // DB_USER = "keylogger_user"
    // DB_PASSWORD = "your_secure_password"
    
    // Scenario 4: Cloud Database (AWS RDS, Google Cloud SQL)
    // DB_HOST = "your-instance.region.rds.amazonaws.com"
    // DB_PORT = "3306"
    // DB_NAME = "keylogger_db"
    // DB_USER = "admin"
    // DB_PASSWORD = "your_cloud_password"
}
