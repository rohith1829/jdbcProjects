# JDBC Projects Repository

This repository hosts a collection of distinct Java projects demonstrating **Java Database Connectivity (JDBC)**, organized into separate modules for clarity and maintainability. Each module focuses on a different domain and implements core functionalities using the DAO (Data Access Object) pattern.

***

## Project Structure Overview

The project follows a standard Java/Maven structure, separating application code (`src/main/java`) from unit tests (`src/test/java`).

### Detailed File Structure
````
JDBC_Projects/
├── src/main/java
│   ├── employee_management_system/
│   │   ├── Employee.java
│   │   ├── EmployeeDao.java
│   │   └── EmployeeDaoImpl.java
│   ├── library_management_system/
│   │   ├── Book.java
│   │   ├── Issue.java
│   │   ├── LibraryDAO.java
│   │   ├── LibraryService.java
│   │   └── Student.java
│   └── online_order_system/
│       ├── CustomerTotal.java
│       ├── Order.java
│       ├── OrderDao.java
│       └── OrderDaoImpl.java
├── src/main/resources
└── src/test/java
├── employee_management_system/
│   └── EmployeeDaoTest.java
├── library_management_system/
│   └── LibraryDAOTest.java
└── online_order_system/
└── OrderDaoTest.java

````

## Modules and Key Components

### 1. Employee Management System
A basic system for managing employee records.
* **Data Access:** `EmployeeDao.java` (Interface) and **`EmployeeDaoImpl.java`** (JDBC implementation).
* **Testing:** `EmployeeDaoTest.java` verifies CRUD operations.

### 2. Library Management System
A system to manage books, student registrations, and book issuance.
* **Models:** `Book.java`, `Issue.java`, `Student.java`.
* **Service Layer (Business Logic):** `LibraryService.java`.
* **Testing:** `LibraryDAOTest.java`.

### 3. Online Order System
A system to handle customer orders and related information.
* **Data Access:** `OrderDao.java` (Interface) and **`OrderDaoImpl.java`** (JDBC implementation).
* **Testing:** `OrderDaoTest.java`.

***

## Getting Started

### Prerequisites

* **Java Development Kit (JDK):** Version 8 or newer.
* **Database:** (Specify your database, e.g., MySQL, PostgreSQL, etc.)
* **Build Tool:** (e.g., Maven or Gradle)

### Setup Instructions

1.  **Clone the repository:**
    ```bash
    git clone [YOUR_REPOSITORY_URL]
    ```

2.  **Database Configuration:**
    * Set up your database and ensure the necessary schemas/tables are created.
    * Update the database connection details (URL, username, password) inside the respective DAO implementation classes (e.g., `*DaoImpl.java`).

3.  **Dependencies:**
    * The project requires the **JDBC Driver** for your chosen database.

4.  **Run Tests:**
    * Execute the unit tests in `src/test/java` to verify database connectivity and core functionalities.

    ```bash
    # Example command using Maven
    mvn clean install
    ```

***
