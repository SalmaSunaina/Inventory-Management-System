# Inventory Management System - Comprehensive Project Report

## Content's Abstract
The **Inventory Management System** is a robust, Java-based desktop application designed to modernize and automate the inventory tracking processes of small to medium-sized enterprises. By replacing traditional manual record-keeping with a digital solution, this system ensures real-time accuracy in stock levels, streamlines sales and purchase transactions, and provides actionable insights through detailed reporting. The application leverages a **MySQL** relational database for secure and structured data storage, while the **Java Swing** framework delivers a responsive and user-friendly Graphical User Interface (GUI). Key features include role-based access control, automated low-stock alerts, supplier and customer management, and dynamic sales tracking.

## Introduction
In the dynamic environment of modern commerce, efficient inventory management is the backbone of operational success. The **Inventory Management System** developed in this project serves as a centralized platform for monitoring the flow of goods. It addresses critical business challenges such as stockouts, overstocking, and data discrepancies caused by human error.

This project is not merely a data entry tool but a comprehensive management solution. It allows administrators to maintain a master list of products, suppliers, and customers, while standard users can process daily transactions. The system's architecture ensures that every sale or purchase is immediately reflected in the current stock levels, providing a "single source of truth" for the business inventory.

## Background, Motivation and Scope

### Background
Many businesses still rely on fragmented methods for inventory control, such as manual ledgers or disconnected spreadsheet files. These methods are labor-intensive, prone to errors, and lack the ability to provide real-time data analysis. As a business grows, the inability to track inventory accurately can lead to significant financial losses and customer dissatisfaction.

### Motivation
The primary motivation behind this project was to bridge the gap between complex, expensive enterprise resource planning (ERP) systems and manual methods. We aimed to create a solution that is:
*   **Accessible**: Easy to install and use on standard hardware.
*   **Affordable**: Built using open-source technologies (Java, MySQL).
*   **Scalable**: Capable of handling a growing database of products and transactions.
*   **Educational**: To apply theoretical concepts of Software Engineering, Database Design, and Object-Oriented Programming in a practical scenario.

### Scope
The project scope encompasses the entire lifecycle of inventory management:
1.  **Authentication & Security**: Secure login mechanisms with distinct roles (Administrator vs. User) to control access to sensitive features.
2.  **Master Data Management**: CRUD (Create, Read, Update, Delete) operations for Products, Suppliers, and Customers.
3.  **Transaction Management**: Real-time processing of Sales (outward flow) and Purchases (inward flow).
4.  **Inventory Control**: Automatic updates to stock levels upon transaction completion and "Low Stock" notifications.
5.  **Reporting & Analytics**: Generation of daily summaries, sales logs, and purchase history for decision support.

## Methodology
The development of this system followed the **Waterfall Model**, a linear and structured approach ideal for projects with well-defined requirements.

1.  **Requirement Analysis**: We gathered detailed requirements, identifying the need for a system that handles multiple user roles and real-time stock updates.
2.  **System Design**: We created Entity-Relationship (ER) diagrams and Data Flow Diagrams (DFD) to model the system's architecture and database structure.
3.  **Implementation**: The system was coded using **Java Standard Edition (SE)**. The frontend was built with **Swing** components for a native look and feel, while **JDBC** was used for database connectivity.
4.  **Testing**: We performed unit testing on individual modules (DAO classes) and integration testing to ensure seamless data flow between the UI and the database.
5.  **Deployment & Maintenance**: The application is packaged as a JAR file for easy deployment.

## Requirements

### Hardware Requirements
*   **Processor**: Minimum Intel Core i3 or AMD Ryzen 3 (Recommended: i5 or higher).
*   **RAM**: 4 GB (Recommended: 8 GB for smooth multitasking).
*   **Storage**: 500 MB of free disk space for application and database.
*   **Monitor**: Resolution of 1280x720 or higher.

### Software Requirements
*   **Operating System**: Windows 10/11, macOS, or Linux.
*   **Java Runtime**: JDK/JRE 8 or higher.
*   **Database Server**: MySQL Server 5.7 or 8.0.
*   **Development Tools**: NetBeans IDE / Eclipse / IntelliJ IDEA.

## E-R Diagram
The Entity-Relationship Diagram visualizes the logical structure of the database.
*   **Entities**: User, Product, Customer, Supplier, Sales, Purchase.
*   **Relationships**:
    *   **User** *manages* **Products** (1:N).
    *   **Supplier** *supplies* **Products** (1:N).
    *   **Customer** *buys* **Products** (M:N via Sales).
    *   **Product** *has* **Stock** (1:1).

*(Note: In your final Word document, insert the visual ER Diagram image here.)*

## Relational Database Design
The database schema is robust, ensuring data integrity through Primary Keys (PK) and Foreign Keys (FK).

### Schema Overview
The database consists of interconnected tables. The central entity is the **Product**, which links to **Sales**, **Purchases**, and **Stock**.

| Table Name | Description | Primary Key | Foreign Keys |
| :--- | :--- | :--- | :--- |
| **users** | Stores system users (Admin/Staff). | `id` | None |
| **suppliers** | Stores vendor details. | `sid` | None |
| **customers** | Stores client details. | `cid` | None |
| **products** | Main product catalog. | `pid` | None |
| **currentstock** | Tracks live quantity of products. | `productcode` | `productcode` (Ref: `products`) |
| **salesinfo** | Records sales transactions. | `salesid` (Auto) | `productcode` (Ref: `products`), `customercode` (Ref: `customers`) |
| **purchaseinfo** | Records purchase transactions. | `purchaseid` (Auto) | `productcode` (Ref: `products`), `suppliercode` (Ref: `suppliers`) |
| **userlogs** | Tracks user login/logout times. | `logid` (Auto) | `username` (Ref: `users`) |

## Database Normalization
To ensure efficiency and reduce redundancy, the database is normalized:
*   **1NF**: All table cells contain atomic values. For example, the `location` field in `customers` stores a single address string.
*   **2NF**: All non-key attributes are fully dependent on the primary key. For instance, `productname` depends entirely on `productcode`.
*   **3NF**: Transitive dependencies are removed. Customer details are stored in the `customers` table and referenced in `salesinfo` only by `customercode`, preventing data duplication.

## Data Directory

### 1. Table: `users`
| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | INT | PK, Auto Increment | Unique ID for the user. |
| `fullname` | VARCHAR(45) | Not Null | Full name of the staff member. |
| `username` | VARCHAR(45) | Unique, Not Null | System login username. |
| `password` | VARCHAR(45) | Not Null | Encrypted login password. |
| `usertype` | VARCHAR(45) | Not Null | Role: 'ADMINISTRATOR' or 'EMPLOYEE'. |
| `phone` | VARCHAR(45) | Not Null | Contact number. |
| `location` | VARCHAR(45) | Not Null | User's address/location. |

### 2. Table: `products`
| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `pid` | INT | PK, Auto Increment | Unique internal ID. |
| `productcode` | VARCHAR(45) | Unique, Not Null | Business code for the product (e.g., 'P001'). |
| `productname` | VARCHAR(45) | Not Null | Name of the product. |
| `costprice` | DOUBLE | Not Null | Purchase cost per unit. |
| `sellprice` | DOUBLE | Not Null | Selling price per unit. |
| `brand` | VARCHAR(45) | Not Null | Brand manufacturer. |

### 3. Table: `currentstock`
| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `productcode` | VARCHAR(45) | PK, FK -> products | Links to the product definition. |
| `quantity` | INT | Not Null | Current available quantity. |

### 4. Table: `salesinfo`
| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `salesid` | INT | PK, Auto Increment | Unique transaction ID. |
| `date` | DATE | Not Null | Date of sale. |
| `productcode` | VARCHAR(45) | FK -> products | Item sold. |
| `customercode` | VARCHAR(45) | FK -> customers | Buyer. |
| `quantity` | INT | Not Null | Quantity sold. |
| `revenue` | DOUBLE | Not Null | Total sale value (Qty * SellPrice). |
| `soldby` | VARCHAR(45) | FK -> users | User who processed the sale. |

### 5. Table: `purchaseinfo`
| Field | Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `purchaseid` | INT | PK, Auto Increment | Unique transaction ID. |
| `suppliercode` | VARCHAR(45) | FK -> suppliers | Vendor. |
| `productcode` | VARCHAR(45) | FK -> products | Item purchased. |
| `date` | DATE | Not Null | Date of purchase. |
| `quantity` | INT | Not Null | Quantity purchased. |
| `totalcost` | DOUBLE | Not Null | Total cost (Qty * CostPrice). |

## Graphical User Interface
The GUI is the bridge between the user and the system logic.

### Login Page
The secure gateway to the system. It validates user credentials against the `users` table.
*   **Features**: Username/Password fields, Role selection (implicitly handled or explicit), and clear error messages for invalid logins.

### Dashboard (Home Page)
The main control center, designed for quick insights.
*   **Daily Summary Card**: A prominent, color-coded panel showing critical daily metrics:
    *   *Low Stock*: Items below the reorder threshold.
    *   *Pending Deliveries*: Orders waiting to be shipped.
    *   *New Deliveries/Consignments*: Today's transaction counts.
*   **Navigation**: An intuitive menu or button grid linking to Products, Suppliers, Customers, and Sales modules.
*   **Visuals**: Includes a scrolling banner of trusted supplier logos and a professional background.

### Product Management
A dedicated module for inventory control.
*   **Input Form**: Fields to enter Product Code, Name, Cost/Sell Price, and Brand.
*   **Table View**: A sortable list of all products showing current details.
*   **Actions**: Add, Edit, and Delete buttons to modify records.

### Sales Interface
Streamlines the checkout process.
*   **Cart System**: Users can add multiple products to a temporary cart before finalizing the sale.
*   **Auto-Calculation**: Automatically computes the total bill amount based on quantity and selling price.
*   **Stock Check**: Prevents selling more items than are currently available in stock.

## Source Code
The application follows a modular package structure:
*   **`com.inventory.Database`**: Handles the JDBC connection setup (`ConnectionFactory`).
*   **`com.inventory.DAO`**: Contains Data Access Objects (e.g., `UserDAO`, `ProductDAO`) that execute SQL queries. This layer abstracts database complexity from the UI.
*   **`com.inventory.DTO`**: Contains Data Transfer Objects (POJOs) like `ProductDTO` that hold data as it moves between the database and the UI.
*   **`com.inventory.UI`**: Contains the Swing forms (JFrames/JPanels) like `HomePageModern` and `SalesPage`.

## Conclusion
The **Inventory Management System** is a testament to the power of software in optimizing business operations. By automating inventory tracking, the system minimizes human error, provides real-time visibility into stock levels, and generates valuable financial insights. The modular design allows for future scalability, such as adding barcode scanning support or cloud synchronization. This project successfully meets its objectives of creating a reliable, user-friendly, and efficient tool for inventory management.
