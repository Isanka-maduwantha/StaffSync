
# Employee Management System (Java OOP)

## 📌 Project Overview

A standalone Java application developed using **Object-Oriented Programming (OOP)** principles to manage employee records efficiently.
The system supports core employee operations such as adding, updating, viewing, and deleting employee data through a user-friendly interface.

---

## 🧠 Problem Domain

Managing employee records manually is inefficient and error-prone.
This system digitalizes employee management by storing, updating, and retrieving employee information securely and efficiently.

**Real-world objects identified:**

* Employee
* Database
* User Interface

---

## ⚙️ Features

* Add new employees
* View all employees
* Update employee details
* Delete employee records
* Database persistence
* Basic input validation & error handling(Soon)

---

## 🏗️ System Design

* **Architecture:** MVC-based / Layered Architecture
* **Design Approach:** Object-Oriented
* **UI:** Java Swing (JFrame)
* **Database:** PostgreSQL (JDBC)

### OOP Concepts Used

* Encapsulation (private fields, getters/setters)
* Inheritance (base classes where applicable)
* Polymorphism (method overriding)
* Abstraction (separating logic layers)

---

## 🗂️ Project Structure

```
EmployeeManagementSystem/
│
├── src/
│   │
│   ├── DBConnection/
│   │   └── DBConnection.java
│   │
│   ├── ui/
│   │   ├── Dashboard.java
│   │   └── AddEmployeeForm.java
│   │   ├── card.java
│   │   └── UpdateEmployee.java
│   │
│   ├── model/
│   │   └── Employee.java
|   |
│   ├── controller/
│   │   └── EmployeeController.java
|   |
│   ├── dao/
│   │   └── EmployeeDAO.java
│   │
│   └── Main.java
│
├── sql/
│   ├── insertingData.sql
│   └── Schema
│
├── docs/
│   ├── ER_Diagram.png
│   └── Class_Diagram.png
│
├── screenshots/
│   └── dashboard.png
│
└── README.md
```

---

## 🧪 Testing

* Manual testing of all CRUD operations
* Database connection error handling
* UI interaction testing

---

## 🛠️ Technologies Used

* Java (JDK 8+)
* Java Swing
* PostgreSQL
* JDBC
* NetBeans IDE

---

## ▶️ How to Run

1. Clone the repository
2. Import the project into NetBeans
3. Configure PostgreSQL database
4. Update database credentials in `DBConnection.java`
5. Run `StaffSync.java`

---

## 📸 Screenshots

(Add screenshots of your UI here)
![1](screenshots/Screenshot%20from%202026-02-07%2016-32-07.png)
![2](screenshots/Screenshot%20from%202026-02-07%2016-32-34.png)
![3](screenshots/Screenshot%20from%202026-02-07%2016-32-49.png)
---

## 📄 Documentation

* ER Diagram
* Class Diagram
* OOP usage explanation
* Testing evidence

(All included in the `docs/` folder)

---

## 👤 Author

* Name: *D.M Isanka Maduwantha*
* Batch: 25.2
* Module: Object Oriented Programming
* Institute: National Institute of Business Management

---

## 📜 License

This project is created for academic purposes only.

