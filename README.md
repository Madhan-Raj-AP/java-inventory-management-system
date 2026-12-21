
# Java Inventory Management System

A console-based Inventory Management System developed using Java, JDBC, and MariaDB. This application helps manage products, monitor stock levels, and track stock movements.

## Project Overview

The Java Inventory Management System is designed to simplify basic inventory operations. Users can add, view, search, update, and delete products, manage stock quantities, and view stock movement history.

## Technologies Used

- Java 17
- JDBC
- MariaDB
- Maven
- Eclipse IDE
- Git and GitHub

## Features

### Product Management
- Add new products
- View all products
- Search products by ID
- Update product price and minimum stock
- Delete products

### Stock Management
- Stock In
- Stock Out
- Prevent stock from becoming negative
- Validate stock quantities
- Display low-stock products

### Stock Movement History
- Record Stock In and Stock Out operations
- Store movement quantities
- Automatically record movement date and time
- View stock movement history

### Input Validation
- Handle invalid numeric inputs
- Validate product names and categories
- Prevent invalid prices
- Prevent negative quantities
- Validate product IDs

### Database Transactions
- Use JDBC transactions for Stock In and Stock Out
- Commit successful operations
- Roll back failed operations

## Project Structure

```text
inventory-management-system
│
├── src/main/java
│   └── com.inventory
│       ├── Main.java
│       ├── ProductTest.java
│       │
│       ├── dao
│       │   ├── ProductDAO.java
│       │   └── StockMovementDAO.java
│       │
│       ├── model
│       │   ├── Product.java
│       │   └── StockMovement.java
│       │
│       ├── service
│       │   └── InventoryService.java
│       │
│       └── util
│           └── DBConnection.java
│
├── src/main/resources
├── pom.xml
└── README.md
```

## Database Configuration

This project uses MariaDB as its database.

1. Install MariaDB.
2. Create a database named `inventory_db`.
3. Configure the database connection in `DBConnection.java`.
4. Update the database URL, username, and password according to your local setup.

Example database URL:

```java
jdbc:mariadb://localhost:3306/inventory_db
```

Make sure the required database tables are created before running the application.

## How to Run

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project as an Existing Maven Project.
4. Configure MariaDB connection details.
5. Allow Maven to download the required dependencies.
6. Open `Main.java`.
7. Run the application as a Java Application.

## Application Menu

```text
====================================
   INVENTORY MANAGEMENT SYSTEM
====================================

1. Add Product
2. View All Products
3. Search Product
4. Update Product
5. Delete Product
6. Stock In
7. Stock Out
8. View Low Stock Products
9. View Stock Movement History
0. Exit
```

## Learning Outcomes

Through this project, I gained practical experience in:

- Java programming and OOP concepts
- JDBC database connectivity
- SQL and MariaDB
- CRUD operations
- DAO and Service layer architecture
- Exception handling and input validation
- Database transaction management
- Maven project management

## Author

**Madhan Raj A P**

Electronics and Communication Engineering Graduate

---

This project was developed as a practical Java application to improve my backend development and database programming skills.
