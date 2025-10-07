package com.example.keylogger;

/**
 * Database configuration class
 * Update these values with your MySQL server details
 */
public class DatabaseConfig {
    
    // MySQL Server Configuration
    // Replace these with your actual MySQL server details
    public static final String DB_HOST = "10.0.2.2"; // For Android emulator to connect to host machine
    public static final String DB_PORT = "3306";
    public static final String DB_NAME = "keylogger_db"; // e.g., "keylogger_db"
    public static final String DB_USER = "root"; // e.g., "keylogger_user"
    public static final String DB_PASSWORD = "paras123"; // e.g., "your_password"
    
    // Construct the full JDBC URL
    public static final String DB_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME + 
            "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    
    // Table configuration
    public static final String TABLE_NAME = "key_logs";
    
    // Connection settings
    public static final int CONNECTION_TIMEOUT = 30000; // 30 seconds
    public static final int SOCKET_TIMEOUT = 30000; // 30 seconds
    
    // Example configurations for different environments:
    
    // For local development (XAMPP/WAMP):
    // DB_HOST = "10.0.2.2" (Android emulator to host machine)
    // DB_HOST = "192.168.1.100" (Your local IP address)
    
    // For remote server:
    // DB_HOST = "your-server.com"
    // DB_PORT = "3306" (or your custom port)
    
    // For cloud database (AWS RDS, Google Cloud SQL, etc.):
    // DB_HOST = "your-instance.region.rds.amazonaws.com"
    // DB_PORT = "3306"
}
