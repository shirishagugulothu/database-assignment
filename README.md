# Student Management System

A simple, robust Student Course Management application built with Spring Boot, Spring Data JPA, and JSP. This application allows you to manage a list of students, add new students, edit existing students, and map them to their respective courses using an inner join relationship.

## Features

- **View Students:** View a comprehensive list of all students and their associated course details.
- **Add Student:** Enroll a new student and assign them to an existing course.
- **Edit Student:** Update an existing student's details and modify their course mappings.
- **Database Integration:** Full integration with MySQL using Hibernate/JPA for data persistence.

## Technologies Used

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Web MVC**
- **Jakarta Server Pages (JSP)** & **JSTL**
- **MySQL Database**
- **Maven**

## Screenshots

### 1. Student List
View the list of all students in the system.
![Student List](public/student-course-list.png)

### 2. Add New Student
Form to register a new student and map them to a course.
![Add Student](public/Add-student.png)

### 3. Update Existing Student
Edit details of a student currently enrolled in the system.
![Update Student](public/updatingexistingone.png)

### 4. Data Updated
View the updated records after a successful edit operation.
![Data Updated](public/data-updated.png)

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven installed
- MySQL Server running on `localhost:3306`

### Database Setup

1. Open your MySQL client.
2. Create the database: `CREATE DATABASE student;`
3. The application uses `ddl-auto=update` so the `student` and `course` tables will be generated automatically upon starting the application for the first time.

### Running the Application

1. Clone or download this repository.
2. Navigate to the project root directory.
3. Run the following command:

```bash
mvn spring-boot:run
```
*(Or use `.\mvnw spring-boot:run` if you are using the Maven Wrapper).*

4. The application will start on `http://localhost:8080`.

## Project Structure

- `com.project.management.controller`: Handles routing and web requests.
- `com.project.management.service`: Contains business logic and interacts with the repository layer.
- `com.project.management.repository`: Spring Data JPA interfaces for database queries.
- `com.project.management.entity`: JPA Entities representing database tables (`Student`, `Course`).
- `src/main/webapp/WEB-INF/jsp`: Contains the JSP view files for rendering the frontend pages.
