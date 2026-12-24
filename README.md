# Hibernate Student Management System

A simple Java console-based Student Management System built using **Hibernate ORM** and **PostgreSQL**. This project demonstrates how to perform CRUD (Create, Read, Update, Delete) operations using Hibernate.

## Features

- Add new student records
- View all students
- Update existing student details
- Delete student records
- Connect Java with PostgreSQL using Hibernate
- Automatically create or update the database table using Hibernate configuration

## Technologies Used

- Java 21
- Hibernate ORM 7
- PostgreSQL
- PostgreSQL JDBC Driver
- Maven
- IntelliJ IDEA

## Project Structure

```text
HibernateStudentApp/
├── src/
│   └── main/
│       ├── java/
│       │   └── org/example/
│       │       ├── Student.java
│       │       ├── HibernateUtil.java
│       │       └── Main.java
│       └── resources/
│           └── hibernate.cfg.xml
├── screenshots/
├── pom.xml
└── README.md
```

## Database Setup

1. Start your PostgreSQL server.
2. Create a database:

```sql
CREATE DATABASE hibernate_db;
```

3. Update your database credentials in `hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.url">
    jdbc:postgresql://localhost:5432/hibernate_db
</property>
<property name="hibernate.connection.username">your_username</property>
<property name="hibernate.connection.password">your_password</property>
```

Hibernate automatically creates the `students` table when the application runs, using the configured schema-generation setting.

## Screenshots

This section shows the application running and performing CRUD operations.

### 1. Main Menu

![Main Menu](Imgs/img.png)

### 2. Add Student

![Add Student](Imgs/img_1.png)

### 3. View Students

![View Students](Imgs/img_2.png)

### 4. Update Student

![Update Student](Imgs/img_3.png)
![View Students](Imgs/img_4.png)

### 5. Delete Student

![Delete Student](Imgs/img_5.png)
![View Students](Imgs/img_6.png)

### 6. Postgres Student Entry

![postgresql database entry](Imgs/img_7.png)

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21 and Maven are configured.
4. Update PostgreSQL credentials in `hibernate.cfg.xml`.
5. Start PostgreSQL.
6. Reload the Maven project to download dependencies.
7. Run `Main.java`.
8. Select an option from the console menu.

## CRUD Operations

| Operation | Hibernate Method |
|---|---|
| Create | `session.persist()` |
| Read | `session.get()` / `createSelectionQuery()` |
| Update | Setters and automatic dirty checking |
| Delete | `session.remove()` |

## Application Menu

```text
===== STUDENT MANAGEMENT SYSTEM =====
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit
Enter your choice:
```

## Learning Outcomes

- Understanding Hibernate ORM
- Mapping Java classes to database tables
- Connecting Java applications with PostgreSQL
- Performing CRUD operations
- Working with Hibernate Sessions and Transactions
- Managing dependencies using Maven

## Future Improvements

- Add a graphical user interface
- Implement student search functionality
- Add input validation
- Add user authentication
- Integrate with JSP, Servlets, or Spring Boot

## Author

**Dheeraj Kumar**

- GitHub: https://github.com/Dheeraj2002kumar
- LinkedIn: https://linkedin.com/in/dheeraj73

---

Developed for learning Java, Hibernate ORM, and PostgreSQL.