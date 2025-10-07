# Keylogger Android App with MySQL Database

This Android application captures keystrokes using the Accessibility Service and stores them in a MySQL database.

## Features

- **Keystroke Capture**: Uses Android Accessibility Service to capture text input
- **MySQL Integration**: Direct connection to MySQL database for data storage
- **Configurable Key Limit**: Set how many keystrokes to capture before saving
- **Real-time Logging**: View captured keystrokes in real-time
- **Database Connection Testing**: Test MySQL connection before saving data

## Prerequisites

1. **MySQL Server**: You need a running MySQL server (local or remote)
2. **Android Studio**: For building and running the app
3. **Android Device/Emulator**: With API level 24 or higher

## Setup Instructions

### 1. MySQL Database Setup

1. **Install MySQL Server** (if not already installed):
   - Windows: Download from [MySQL Official Website](https://dev.mysql.com/downloads/mysql/)
   - macOS: Use Homebrew: `brew install mysql`
   - Linux: `sudo apt-get install mysql-server` (Ubuntu/Debian)

2. **Create Database and User**:
   ```sql
   CREATE DATABASE keylogger_db;
   CREATE USER 'keylogger_user'@'%' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON keylogger_db.* TO 'keylogger_user'@'%';
   FLUSH PRIVILEGES;
   ```

3. **Run the Schema Script**:
   ```bash
   mysql -u keylogger_user -p keylogger_db < database_schema.sql
   ```

### 2. Android App Configuration

1. **Update Database Configuration**:
   Edit `app/src/main/java/com/example/keylogger/DatabaseConfig.java`:
   ```java
   public static final String DB_HOST = "YOUR_MYSQL_HOST"; // e.g., "192.168.1.100"
   public static final String DB_NAME = "keylogger_db";
   public static final String DB_USER = "keylogger_user";
   public static final String DB_PASSWORD = "your_password";
   ```

2. **Network Configuration**:
   - For **local development**: Use your computer's IP address (e.g., `192.168.1.100`)
   - For **Android emulator**: Use `10.0.2.2` to connect to host machine
   - For **remote server**: Use your server's IP or domain name

### 3. Build and Install

1. **Open Project in Android Studio**
2. **Sync Gradle Files**
3. **Build the APK**: `Build > Build Bundle(s) / APK(s) > Build APK(s)`
4. **Install on Device**: Transfer and install the APK

### 4. Enable Accessibility Service

1. **Open Android Settings**
2. **Go to Accessibility**
3. **Find "KeyCap" service**
4. **Enable the service**
5. **Grant necessary permissions**

## Usage

1. **Launch the App**
2. **Enter Key Limit**: Set how many keystrokes to capture (default: 10)
3. **Test Database Connection**: Click "CHECK DB" to verify MySQL connection
4. **Start Logging**: Click "Start" to begin capturing keystrokes
5. **View Logs**: Captured keystrokes appear in the text area
6. **Save to Database**: Click "Save" to store logs in MySQL
7. **Stop Logging**: Click "Stop" to end capture session

## Database Schema

### key_logs Table
- `id`: Auto-increment primary key
- `log_content`: The captured keystroke data
- `timestamp`: When the log was created
- `device_id`: Device identifier
- `app_name`: Application name
- `session_id`: Session identifier (optional)

### devices Table (Optional)
- `id`: Auto-increment primary key
- `device_id`: Unique device identifier
- `device_model`: Device model information
- `android_version`: Android version
- `app_version`: App version

## Troubleshooting

### Common Issues

1. **Database Connection Failed**:
   - Check MySQL server is running
   - Verify host, port, username, and password
   - Ensure MySQL allows remote connections
   - Check firewall settings

2. **Accessibility Service Not Working**:
   - Ensure service is enabled in Settings > Accessibility
   - Grant all required permissions
   - Restart the app after enabling service

3. **Network Security Error**:
   - For HTTP connections, ensure `android:usesCleartextTraffic="true"` in AndroidManifest.xml
   - For HTTPS, ensure proper SSL certificates

4. **Build Errors**:
   - Clean and rebuild project
   - Check Gradle sync
   - Verify all dependencies are properly added

### Network Configuration Examples

**Local Development (XAMPP/WAMP)**:
```java
DB_HOST = "192.168.1.100"; // Your computer's IP
DB_PORT = "3306";
```

**Android Emulator to Host**:
```java
DB_HOST = "10.0.2.2"; // Special IP for emulator
DB_PORT = "3306";
```

**Remote Server**:
```java
DB_HOST = "your-server.com";
DB_PORT = "3306";
```

## Security Considerations

⚠️ **Important Security Notes**:

1. **This app is for educational purposes only**
2. **Always obtain proper consent before using on devices**
3. **Use secure passwords for database connections**
4. **Consider using SSL/TLS for database connections**
5. **Implement proper authentication and authorization**
6. **Follow local laws and regulations regarding data collection**

## File Structure

```
app/
├── src/main/java/com/example/keylogger/
│   ├── MainActivity.java              # Main activity with UI
│   ├── MyAccessibilityService.java    # Accessibility service for key capture
│   ├── DatabaseHelper.java            # MySQL database operations
│   └── DatabaseConfig.java            # Database configuration
├── src/main/res/
│   ├── layout/activity_main.xml       # Main UI layout
│   └── xml/accessibility_service_config.xml
└── database_schema.sql                # MySQL database schema
```

## Dependencies

- **MySQL Connector/J**: For MySQL database connectivity
- **Volley**: For HTTP requests (legacy, can be removed)
- **AndroidX Libraries**: For modern Android development

## License

This project is for educational purposes only. Use responsibly and in accordance with applicable laws and regulations.
