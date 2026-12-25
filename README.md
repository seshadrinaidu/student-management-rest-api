# Student Management REST API

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

## 📌 Project Overview

A Student Management REST API developed using Java, Spring Boot,
Spring Data JPA, and MySQL.

The application provides CRUD operations to manage student records
through RESTful endpoints. It follows a layered architecture to
ensure separation of concerns, maintainability, and reusability.

## 🚀 Features

- Create new student records
- Retrieve all students
- Retrieve a specific student by ID
- Update existing student information
- Delete student records
- Automatic primary key generation
- Persistent data storage using MySQL
- REST API testing using Postman

## 🛠️ Technology Stack

| Technology | Purpose |
|------------|---------|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| MySQL | Relational database |
| Maven | Dependency management |
| Postman | API testing |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## 🏗️ Application Architecture

```mermaid
flowchart TD
    A[Client / Postman] --> B[REST Controller]
    B --> C[Service Interface]
    C --> D[Service Implementation]
    D --> E[JPA Repository]
    E --> F[(MySQL Database)]
```

### Layer Responsibilities

- **Controller Layer:** Handles HTTP requests and responses.
- **Service Layer:** Defines business operations.
- **Service Implementation:** Implements business logic.
- **Repository Layer:** Performs database operations.
- **Entity Layer:** Maps Java objects to database tables.

## 📂 Project Structure

```text
student-management-rest-api/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/msn/studentmanagement/
│       │       ├── controller/
│       │       │   └── StudentController.java
│       │       ├── entity/
│       │       │   └── StudentEntity.java
│       │       ├── repository/
│       │       │   └── StudentRepo.java
│       │       └── service/
│       │           ├── StudentService.java
│       │           └── StudentServiceImpl.java
│       └── resources/
│           └── application.properties
├── pom.xml
├── .gitignore
└── README.md
```

## 🔗 REST API Endpoints

**Base URL:** `http://localhost:8431`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/students` | Create a student |
| GET | `/students/getAllStudents` | Retrieve all students |
| GET | `/students/getStudentById/{id}` | Retrieve student by ID |
| PUT | `/students/updateById/{id}` | Update student by ID |
| DELETE | `/students/deleteById/{id}` | Delete student by ID |

## 📬 Sample API Requests

### 1. Create Student

**POST** `http://localhost:8431/students`

```json
{
    "studentName": "Arjun Reddy",
    "rollNumber": 101,
    "className": "10th",
    "gender": "Male",
    "section": "A"
}
```

### 2. Get All Students

**GET** `http://localhost:8431/students/getAllStudents`

### 3. Get Student by ID

**GET** `http://localhost:8431/students/getStudentById/1`

### 4. Update Student

**PUT** `http://localhost:8431/students/updateById/1`

```json
{
    "studentName": "Arjun Reddy",
    "rollNumber": 101,
    "className": "11th",
    "gender": "Male",
    "section": "B"
}
```

### 5. Delete Student

**DELETE** `http://localhost:8431/students/deleteById/1`

Expected response:

```text
Student Deleted Successfully
```

## 🗄️ Database Schema

**Table Name:** `students`

| Field | Data Type | Description |
|-------|-----------|-------------|
| studentId | BIGINT | Primary key, auto-generated |
| studentName | VARCHAR | Student name |
| rollNumber | INT | Student roll number |
| className | VARCHAR | Student class |
| gender | VARCHAR | Student gender |
| section | VARCHAR | Student section |

## ⚙️ Getting Started

### Prerequisites

- Java JDK
- Maven
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Postman

### Step 1: Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/student-management-rest-api.git
```

### Step 2: Navigate to the Project

```bash
cd student-management-rest-api
```

### Step 3: Create the Database

```sql
CREATE DATABASE student_management;
```

### Step 4: Configure Database Connection

Update `src/main/resources/application.properties`.

```properties
spring.application.name=student-management

server.port=8431

spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set the `DB_USERNAME` and `DB_PASSWORD` environment variables
before running the application.

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

The application will be available at:

http://localhost:8431

## 🧠 Key Learning Outcomes

Through this project, I strengthened my understanding of:

- RESTful API design and HTTP methods
- Spring Boot application development
- Layered backend architecture
- Dependency injection and IoC
- Java interfaces and implementation classes
- Object-oriented programming principles
- Spring Data JPA and Hibernate
- Entity mapping and primary key generation
- Request body and path variable handling
- Database persistence and CRUD operations
- API testing using Postman
- Git and GitHub version control

## 🔮 Future Enhancements

- Global exception handling
- Request validation using Jakarta Validation
- DTO-based request and response models
- Pagination and sorting
- Search and filtering functionality
- Swagger / OpenAPI documentation
- Spring Security and JWT authentication
- Unit and integration testing
- Docker containerization

## 👨‍💻 Author

**Seshadri Naidu**

Aspiring Java Backend Developer | Spring Boot | REST APIs |
MySQL | Data Structures & Algorithms

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/seshadrinaidu)

---

⭐ If you find this project useful, consider starring the repository.

**Built with Java, Spring Boot, and a passion for backend engineering.**
