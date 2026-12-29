# Student Management System

A Java console application for managing student records, course assignments and fee transactions. The project demonstrates a layered persistence architecture using Spring, Hibernate and MySQL.

## Features

- Create, view, update and delete student records.
- Create courses and assign them to students.
- Record fee payments and refunds, with student balances maintained by the service layer.
- Persist student, course and payment records in a relational database.
- Navigate operations through a menu-driven console.

## Technology Stack

| Layer | Technology |
| --- | --- |
| Application | Java |
| Dependency injection and transactions | Spring Framework |
| Persistence | Hibernate ORM, Jakarta Persistence |
| Database | MySQL |
| Build | Maven |

## Architecture

```text
Console (MainApp)
       |
StudentService / FeeService
       |
StudentDAO
       |
Hibernate ORM
       |
MySQL
```

The source bundle contains `AppConfig.java`, the Student/Course/Payment model classes, `StudentDAO.java`, both service classes, `MainApp.java` and the Maven `pom.xml`.

## Local Setup

1. Clone this repository.
   ```bash
   git clone https://github.com/MastiNai/Student-Management-System.git
   cd Student-Management-System
   ```
2. Install JDK 17 or newer, Maven and MySQL.
3. The current repository stores the Java and XML snippets together in the file [Auto Engager](Auto%20Engager). Extract each code block into its matching Java source file under `src/main/java`, following its package declaration, and place `pom.xml` in the project root.
4. Create a local MySQL database named `studentdb`. Configure the database URL and credentials in `AppConfig.java` using local credentials. Do not commit real passwords.
5. Import the extracted Maven project in your IDE, resolve dependencies, and run `com.example.studentmgmt.MainApp`.

## Project Status

This is an educational persistence and service-layer project. The repository is a source bundle rather than a ready-to-build Maven directory; extraction and dependency compatibility checks are required before running it. No production deployment or successful build is claimed.

## Learning Outcomes

Object-relational mapping, DAO and service patterns, dependency injection, database relationships, transaction management and console-based application design.
