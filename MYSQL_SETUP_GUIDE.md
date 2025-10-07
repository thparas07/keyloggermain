# MySQL Setup Guide for Android Keylogger

## 🔧 **Quick Fix for Connection Issues**

### **Step 1: Start MySQL Server**

**For XAMPP:**
1. Open XAMPP Control Panel
2. Start **Apache** and **MySQL** services
3. Make sure both show "Running" status

**For WAMP:**
1. Open WAMP Server
2. Wait for all services to turn green
3. Ensure MySQL is running

**For Standalone MySQL:**
```bash
# Windows
net start mysql

# macOS
brew services start mysql

# Linux
sudo systemctl start mysql
```

### **Step 2: Create Database and User**

Open MySQL command line or phpMyAdmin and run:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS keylogger_db;

-- Create user (if not exists)
CREATE USER IF NOT EXISTS 'root'@'%' IDENTIFIED BY 'paras123';

-- Grant all privileges
GRANT ALL PRIVILEGES ON keylogger_db.* TO 'root'@'%';

-- For localhost access
GRANT ALL PRIVILEGES ON keylogger_db.* TO 'root'@'localhost';

-- Flush privileges
FLUSH PRIVILEGES;

-- Use the database
USE keylogger_db;

-- Create the table
CREATE TABLE IF NOT EXISTS key_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    log_content TEXT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    device_id VARCHAR(255),
    app_name VARCHAR(255)
);
```

### **Step 3: Configure MySQL for Remote Access**

**Edit MySQL Configuration:**

**For XAMPP:**
1. Open `xampp/mysql/bin/my.ini`
2. Find `[mysqld]` section
3. Add or uncomment:
```ini
[mysqld]
bind-address = 0.0.0.0
port = 3306
```

**For WAMP:**
1. Open `wamp/bin/mysql/mysql8.x.x/my.ini`
2. Find `[mysqld]` section
3. Add or uncomment:
```ini
[mysqld]
bind-address = 0.0.0.0
port = 3306
```

**For Standalone MySQL:**
1. Edit `/etc/mysql/mysql.conf.d/mysqld.cnf` (Linux)
2. Edit `my.ini` (Windows)
3. Add:
```ini
[mysqld]
bind-address = 0.0.0.0
port = 3306
```

### **Step 4: Restart MySQL Service**

After making configuration changes:
- **XAMPP/WAMP**: Restart MySQL service from control panel
- **Standalone**: Restart MySQL service

### **Step 5: Test Connection**

**Test from Command Line:**
```bash
mysql -h 127.0.0.1 -u root -p
# Enter password: paras123
```

**Test from Android App:**
1. Build and install the app
2. Click "CHECK DB" button
3. Should show "Database connected successfully"

## 🚨 **Troubleshooting Common Issues**

### **Issue 1: "Communications link failure"**
**Solutions:**
- ✅ Use `10.0.2.2` instead of `127.0.0.1` (already fixed in code)
- ✅ Ensure MySQL is running
- ✅ Check firewall settings
- ✅ Verify MySQL is listening on port 3306

### **Issue 2: "Access denied for user"**
**Solutions:**
```sql
-- Grant privileges again
GRANT ALL PRIVILEGES ON keylogger_db.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON keylogger_db.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### **Issue 3: "Can't connect to MySQL server"**
**Solutions:**
- Check if MySQL service is running
- Verify port 3306 is not blocked
- Check `bind-address` in MySQL config

### **Issue 4: "Unknown database"**
**Solutions:**
```sql
-- Create database
CREATE DATABASE keylogger_db;
USE keylogger_db;
```

## 📱 **Android-Specific Configuration**

### **For Android Emulator:**
- Use `10.0.2.2` as host (already configured)
- This maps to `127.0.0.1` on your host machine

### **For Physical Device:**
- Find your computer's IP address:
  - **Windows**: `ipconfig`
  - **macOS/Linux**: `ifconfig` or `ip addr`
- Use that IP instead of `10.0.2.2`

### **Example IP Addresses:**
```java
// For emulator
DB_HOST = "10.0.2.2";

// For physical device (replace with your actual IP)
DB_HOST = "192.168.1.100";
```

## 🔍 **Verification Steps**

1. **Check MySQL Status:**
   ```bash
   # Windows
   netstat -an | findstr 3306
   
   # macOS/Linux
   netstat -an | grep 3306
   ```

2. **Test Database Connection:**
   ```bash
   mysql -h 127.0.0.1 -P 3306 -u root -p keylogger_db
   ```

3. **Check Android App:**
   - Install app
   - Click "CHECK DB"
   - Should show success message

## 📝 **Current Configuration**

Your current settings in `DatabaseConfig.java`:
```java
DB_HOST = "10.0.2.2"        // For Android emulator
DB_PORT = "3306"
DB_NAME = "keylogger_db"
DB_USER = "root"
DB_PASSWORD = "paras123"
```

## 🎯 **Next Steps**

1. **Start MySQL server** (XAMPP/WAMP)
2. **Create database and table** (run SQL commands above)
3. **Test connection** in Android app
4. **If still failing**, try using your computer's actual IP address instead of `10.0.2.2`

The connection should work now with these fixes! 🚀

