# Student Management System

Java console application for student records, course assignment and fee transactions, with Spring Boot, JPA/Hibernate and relational persistence.

## Run locally

Requires JDK 17+ and Maven 3.9+.

```bash
mvn clean test
mvn spring-boot:run
```

Choose a menu option. By default, H2 stores local development data in `data/studentdb`; no database installation is needed.

To use MySQL, create the database `studentdb` and set `STUDENT_DB_URL`, `STUDENT_DB_USER` and `STUDENT_DB_PASSWORD` in your local environment. Example URL: `jdbc:mysql://localhost:3306/studentdb`. Never commit secrets.

## Features

- Add, list, update and delete students.
- Add and assign courses.
- Process fee payments and refunds transactionally.
- Validate payment amounts and console input.

## Structure

`src/main/java/com/example/studentmgmt/` contains the console, configuration, entities, DAO and services. `src/main/resources/` contains database defaults. `src/test/` contains integration tests.

The H2 database is intended for local development. MySQL deployment requires a separately configured database and production migration/security review.
