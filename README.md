# Fitness Monolith Backend

A Spring Boot based REST API for tracking user fitness activities and generating personalized recommendations.
This project demonstrates secure backend development using JWT authentication, layered architecture, and PostgreSQL.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Security (JWT)
* Spring Data JPA / Hibernate
* PostgreSQL / MySQL
* Maven
* Swagger (OpenAPI)

---

## Features

* User Registration and Login
* JWT-based Authentication and Authorization
* Track fitness activities (running, cycling, etc.)
* Store additional activity metrics (JSON support)
* Generate fitness recommendations
* Role-based access (User / Admin)
* Global Exception Handling
* API documentation using Swagger

---

## Project Architecture

Layered architecture:

Controller → Service → Repository → Database

* **Controller** – Handles HTTP requests
* **Service** – Business logic
* **Repository** – Database operations
* **DTOs** – Request/Response separation
* **Security** – JWT authentication filter

---

## API Documentation

After running the application:

http://localhost:8080/swagger-ui/index.html

---

## Database Configuration

Update `application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/fitness_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

Supports:

* PostgreSQL
* MySQL

---

## How to Run the Project

1. Clone the repository

```
git clone https://github.com/Shivctrl/fitness-monolith.git
```

2. Navigate to project folder

```
cd fitness-monolith
```

3. Run using Maven

```
mvn spring-boot:run
```

Application will start at:

http://localhost:8080

---

## Security Flow (JWT)

1. Register user → `/api/auth/register`
2. Login → `/api/auth/login`
3. Receive JWT token
4. Add token in header:

```
Authorization: Bearer <token>
```

---

## Key Concepts Demonstrated

* Spring Boot REST API development
* JWT authentication
* Password encryption using BCrypt
* Entity relationships (OneToMany / ManyToOne)
* DTO pattern
* JSON column mapping
* Global exception handling

---

## Future Improvements

* Pagination for activities
* Docker deployment
* Flyway database migration
* Unit and integration tests

---

## Author

Shivam Bharti
GitHub: https://github.com/Shivctrl
