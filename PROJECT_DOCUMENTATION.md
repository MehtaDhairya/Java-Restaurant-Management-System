# Restaurant Management System - Project Documentation

## 1. Project Overview

### 1.1 Title
**Restaurant Management System**

### 1.2 Introduction
This is a console-based Restaurant Management System developed in Java. The system provides functionality for both customers and administrators to manage restaurant operations including menu viewing, order placement, and menu management.

### 1.3 Objectives
- Provide a user-friendly interface for restaurant operations
- Implement role-based access control (Admin and Customer)
- Enable menu management (CRUD operations)
- Allow customers to view menu and place orders
- Maintain data persistence using MySQL database

---

## 2. System Requirements

### 2.1 Software Requirements
- **Programming Language**: Java (JDK 8 or higher)
- **Database**: MySQL Server
- **JDBC Driver**: MySQL Connector/J (mysql-connector-j-9.5.0.jar)
- **IDE**: Any Java IDE (Eclipse, IntelliJ IDEA, VS Code, etc.)

### 2.2 Hardware Requirements
- Minimum 2GB RAM
- 500MB free disk space
- Internet connection (for initial setup)

### 2.3 Database Requirements
- MySQL Server installed and running
- Database name: `restaurant`
- Required tables:
  - `user` table (username, password, role)
  - `menu` table (id, item_name, price)

---

## 3. Database Design

### 3.1 Database Schema

#### Table: `user`
| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| username | VARCHAR | PRIMARY KEY | Unique username for login |
| password | VARCHAR | NOT NULL | User password (currently plain text) |
| role | VARCHAR | NOT NULL | User role: 'admin' or 'customer' |

#### Table: `menu`
| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| id | INT | PRIMARY KEY, AUTO_INCREMENT | Unique menu item identifier |
| item_name | VARCHAR | NOT NULL | Name of the menu item |
| price | INT | NOT NULL | Price of the menu item |

### 3.2 Database Connection
- **Host**: localhost
- **Port**: 3306
- **Database**: restaurant
- **Connection URL**: `jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=UTC`

---

## 4. System Architecture

### 4.1 Class Structure

```
Restaurant Management System
│
├── RestaurantSystem.java (Main Application)
│   └── Handles user interface and menu navigation
│
├── DBConnection.java (Database Connection Manager)
│   └── Manages database connections
│
├── UserDAO.java (User Data Access Object)
│   └── Handles user authentication
│
└── MenuDAO.java (Menu Data Access Object)
    └── Handles menu CRUD operations
```

### 4.2 Class Descriptions

#### 4.2.1 RestaurantSystem.java
**Purpose**: Main entry point of the application. Manages the user interface and coordinates between different components.

**Key Methods**:
- `main(String[] args)`: Entry point, handles login and main menu
- `adminLoop(Scanner sc, MenuDAO menuDAO)`: Handles admin-specific operations

**Features**:
- User authentication
- Role-based menu display
- Order placement (for customers)
- Admin menu management

#### 4.2.2 DBConnection.java
**Purpose**: Centralized database connection management using Singleton pattern.

**Key Methods**:
- `getConnection()`: Returns a database connection instance

**Configuration**:
- Static initialization block loads MySQL JDBC driver
- Connection parameters: URL, USER, PASSWORD

#### 4.2.3 UserDAO.java
**Purpose**: Data Access Object for user-related database operations.

**Key Methods**:
- `login(String username, String password)`: Authenticates user and returns role

**Security Note**: Currently uses plain text passwords. For production, implement password hashing.

#### 4.2.4 MenuDAO.java
**Purpose**: Data Access Object for menu-related database operations.

**Key Methods**:
- `displayMenu()`: Displays all menu items
- `addItem(String itemName, int price)`: Adds a new menu item
- `removeItemById(int id)`: Removes a menu item by ID
- `updateItem(int id, String newName, int newPrice)`: Updates menu item details
- `exists(int id)`: Checks if a menu item exists

---

## 5. System Flow

### 5.1 User Flow Diagram

```
Start
  │
  ├─→ Login (Username & Password)
  │
  ├─→ Authentication Check
  │   ├─→ Invalid → Exit
  │   └─→ Valid → Determine Role
  │
  ├─→ Main Menu
  │   ├─→ View Menu (All users)
  │   ├─→ Place Order (Customer only)
  │   ├─→ Admin Options (Admin only)
  │   └─→ Exit
  │
  └─→ Admin Menu (if Admin)
      ├─→ Add Item
      ├─→ Remove Item
      ├─→ Update Item
      └─→ Back to Main Menu
```

### 5.2 Use Cases

#### Use Case 1: Customer Login and Order
1. Customer enters username and password
2. System validates credentials
3. Customer views menu
4. Customer selects item ID to place order
5. System confirms order placement

#### Use Case 2: Admin Menu Management
1. Admin logs in
2. Admin accesses Admin Options
3. Admin can:
   - Add new menu items
   - Remove existing items
   - Update item details (name/price)
4. Changes are reflected in the database

---

## 6. Implementation Details

### 6.1 Key Features

#### 6.1.1 Authentication System
- Username and password-based authentication
- Role-based access control (Admin/Customer)
- Secure SQL queries using PreparedStatement

#### 6.1.2 Menu Management
- **View Menu**: Displays all available items with ID, name, and price
- **Add Item**: Admin can add new items with name and price
- **Update Item**: Admin can modify existing item details
- **Remove Item**: Admin can delete items from menu

#### 6.1.3 Order Placement
- Customers can view menu and place orders by item ID
- System validates item existence before order confirmation

### 6.2 Error Handling
- Input validation for numeric inputs
- Database connection error handling
- SQL exception handling with user-friendly messages
- Invalid option handling

### 6.3 Security Features
- PreparedStatement usage prevents SQL injection
- Try-with-resources ensures proper resource management
- Connection pooling through DBConnection class

---

## 7. Code Structure

### 7.1 Package Organization
```
Java Project/
│
├── DBConnection.java          (Database connection utility)
├── RestaurantSystem.java    (Main application)
├── UserDAO.java            (User data access)
├── MenuDAO.java            (Menu data access)
├── TestConnection1.java    (Database connection test)
│
└── lib/
    └── mysql-connector-j-9.5.0.jar  (MySQL JDBC driver)
```

### 7.2 Dependencies
- **mysql-connector-j-9.5.0.jar**: MySQL JDBC driver for database connectivity

---

## 8. Setup and Installation

### 8.1 Prerequisites
1. Install Java JDK (8 or higher)
2. Install MySQL Server
3. Download MySQL Connector/J driver

### 8.2 Database Setup

#### Step 1: Create Database
```sql
CREATE DATABASE restaurant;
USE restaurant;
```

#### Step 2: Create Tables
```sql
-- Create user table
CREATE TABLE user (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Create menu table
CREATE TABLE menu (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL,
    price INT NOT NULL
);
```

#### Step 3: Insert Sample Data
```sql
-- Insert sample users
INSERT INTO user (username, password, role) VALUES
('admin', 'admin123', 'admin'),
('customer1', 'pass123', 'customer');

-- Insert sample menu items
INSERT INTO menu (item_name, price) VALUES
('Pizza', 250),
('Burger', 150),
('Pasta', 200),
('Salad', 100);
```

### 8.3 Application Setup

1. **Configure Database Connection**
   - Open `DBConnection.java`
   - Update URL, USER, and PASSWORD constants to match your MySQL configuration

2. **Add JDBC Driver**
   - Ensure `mysql-connector-j-9.5.0.jar` is in the `lib/` folder
   - Add it to your project's classpath

3. **Compile and Run**
   ```bash
   javac -cp "lib/mysql-connector-j-9.5.0.jar" *.java
   java -cp ".;lib/mysql-connector-j-9.5.0.jar" RestaurantSystem
   ```

---

## 9. Testing

### 9.1 Test Connection
Run `TestConnection1.java` to verify database connectivity:
```bash
java -cp ".;lib/mysql-connector-j-9.5.0.jar" TestConnection1
```

Expected Output:
```
Database Connected Successfully!
```

### 9.2 Functional Testing

#### Test Case 1: Customer Login
- **Input**: Valid customer credentials
- **Expected**: Successful login, customer menu displayed

#### Test Case 2: Admin Login
- **Input**: Valid admin credentials
- **Expected**: Successful login, admin menu with management options

#### Test Case 3: Add Menu Item
- **Input**: Item name and price
- **Expected**: Item added to database, confirmation message

#### Test Case 4: Place Order
- **Input**: Valid item ID
- **Expected**: Order confirmation message

---

## 10. Sample Output

### 10.1 Login Screen
```
=== Welcome to Java Restaurant ===
Username: customer1
Password: pass123
Logged in as: customer
```

### 10.2 Main Menu (Customer)
```
===== Main Menu =====
1. View Menu
2. Place Order
4. Exit
Choose: 1
```

### 10.3 Menu Display
```
======= MENU =======
1. Pizza -- 250rs
2. Burger -- 150rs
3. Pasta -- 200rs
4. Salad -- 100rs
```

### 10.4 Admin Menu
```
--- Admin Options ---
a. Add Item
b. Remove Item
c. Update Item
d. Back to Main Menu
Choose: a
```

---

## 11. Limitations and Future Enhancements

### 11.1 Current Limitations
1. **Security**: Passwords stored in plain text (should use hashing)
2. **Order Management**: Orders are not stored in database
3. **User Interface**: Console-based only (no GUI)
4. **Payment**: No payment processing
5. **Order History**: No order tracking or history

### 11.2 Future Enhancements
1. Implement password hashing (BCrypt/SHA-256)
2. Add order management system with order storage
3. Develop GUI using Java Swing or JavaFX
4. Implement payment gateway integration
5. Add order history and tracking
6. Implement inventory management
7. Add reporting and analytics features
8. Multi-user concurrent access support
9. Email notifications for orders
10. Menu item categories and search functionality

---

## 12. Conclusion

This Restaurant Management System demonstrates the implementation of a basic CRUD application using Java and MySQL. The system successfully implements:
- Database connectivity
- User authentication and authorization
- Menu management operations
- Role-based access control

The project follows object-oriented principles with clear separation of concerns through DAO pattern. While the current implementation is functional, there is significant scope for enhancement in terms of security, features, and user interface.

---

## 13. References

- Java JDBC Documentation: https://docs.oracle.com/javase/tutorial/jdbc/
- MySQL Documentation: https://dev.mysql.com/doc/
- MySQL Connector/J: https://dev.mysql.com/doc/connector-j/

---

## 14. Appendix

### 14.1 SQL Scripts

#### Complete Database Setup Script
```sql
-- Create database
CREATE DATABASE IF NOT EXISTS restaurant;
USE restaurant;

-- Create user table
CREATE TABLE IF NOT EXISTS user (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK (role IN ('admin', 'customer'))
);

-- Create menu table
CREATE TABLE IF NOT EXISTS menu (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL,
    price INT NOT NULL CHECK (price > 0)
);

-- Insert default admin user
INSERT INTO user (username, password, role) 
VALUES ('admin', 'admin123', 'admin')
ON DUPLICATE KEY UPDATE username=username;

-- Insert sample customer
INSERT INTO user (username, password, role) 
VALUES ('customer1', 'pass123', 'customer')
ON DUPLICATE KEY UPDATE username=username;

-- Insert sample menu items
INSERT INTO menu (item_name, price) VALUES
('Pizza', 250),
('Burger', 150),
('Pasta', 200),
('Salad', 100),
('Soup', 120),
('Sandwich', 180);
```

### 14.2 Troubleshooting

#### Common Issues

**Issue 1: ClassNotFoundException**
- **Solution**: Ensure MySQL Connector/J is in classpath

**Issue 2: Connection Refused**
- **Solution**: Verify MySQL server is running and credentials are correct

**Issue 3: Access Denied**
- **Solution**: Check MySQL user permissions and password

**Issue 4: Table Not Found**
- **Solution**: Run database setup scripts to create tables

---

**Document Version**: 1.0  
**Last Updated**: [Current Date]  
**Author**: [Your Name]  
**Project**: Restaurant Management System

