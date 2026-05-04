# IT Issue Management System

## Overview

This project is a Java-based desktop application developed using Swing for managing IT-related issues in an organization. It provides a structured workflow where users can report problems, IT staff can assign tasks, and technicians can resolve them.

The system demonstrates the transformation of software design concepts into a working GUI-based implementation.

---

## Objectives

* Implement a role-based IT issue tracking system
* Map software design (UML, use cases) into code
* Apply basic software design principles (SOLID, GRASP)
* Provide persistent storage using CSV file handling

---

## Features

### 1. Authentication System

* Role-based login
* Supports multiple users:

  * Student
  * Teacher
  * IT Staff
  * Technician
  * Admin

---

### 2. Issue Reporting

* Students and teachers can submit issues
* Input validation for empty descriptions
* Issues stored in system and CSV file

---

### 3. Issue Management (IT Staff)

* View all reported issues
* Assign technicians to issues
* Monitor issue status

---

### 4. Technician Panel

* View assigned issues
* Update issue status:

  * Pending
  * In Progress
  * Resolved

---

### 5. Admin Panel

* View all issues
* Delete issues from system

---

### 6. Data Persistence

* Issues stored in `issues.csv`
* Data is loaded automatically on system start
* Ensures no data loss after restart

---

## Technologies Used

* Java (Core Programming)
* Java Swing (GUI)
* File Handling (CSV)
* ArrayList (Data Storage)

---

## Project Structure

```
ITSystem/
│
├── main/
│   └── Main.java
│
├── gui/
│   ├── MainFrame.java
│   ├── LoginPanel.java
│   ├── ReportIssuePanel.java
│   ├── ITStaffPanel.java
│   ├── TechnicianPanel.java
│   └── AdminPanel.java
│
├── model/
│   ├── User.java
│   └── Issue.java
│
├── service/
│   ├── DataStore.java
│   ├── AuthService.java
│   ├── IssueService.java
│   └── CSVStorage.java
│
└── issues.csv
```

---

## Design Principles Applied

* **Separation of Concerns**

  * GUI, logic, and data are separated

* **Single Responsibility Principle**

  * Each class has a specific responsibility

* **GRASP (Controller & Information Expert)**

  * Service classes handle logic
  * Models hold data

* **MVC-like Structure**

  * Model → Data classes
  * View → GUI panels
  * Controller → Service layer

---

## How to Run

1. Open project in VS Code or IntelliJ
2. Compile all Java files
3. Run `Main.java`
4. Login using default credentials

---

## Default Users

| Role       | Username | Password |
| ---------- | -------- | -------- |
| Student    | student1 | 123      |
| Teacher    | teacher1 | 123      |
| IT Staff   | it1      | 123      |
| Technician | tech1    | 123      |
| Admin      | admin1   | 123      |

---

## Example Workflow

1. Student logs in and reports an issue
2. IT Staff assigns the issue to a technician
3. Technician updates status to "In Progress" or "Resolved"
4. Admin monitors or deletes issues if needed

---

## Error Handling

* Empty input validation
* Invalid login handling
* Safe CSV read/write operations

---

## Limitations

* Uses CSV instead of a database
* Basic GUI (Swing)
* No concurrency handling

---

## Future Improvements

* Replace CSV with MySQL database
* Add priority system for issues
* Improve UI using JavaFX or web technologies
* Add notifications and search functionality

---

## Author

SDA Project – Software Design & Analysis
Developed as part of academic coursework

---
![alt text](image.png)
![alt text](image-1.png)


