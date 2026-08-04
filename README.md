# Library Management System

## About

Library Management System is a REST API developed with Spring Boot.
The project allows managing books, authors, members, and user authentication through secure REST endpoints.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- BCrypt Password Encoder
- PostgreSQL
- Hibernate
- Gradle
- Swagger / OpenAPI
- Unit Tests (Spock Framework)
- Service Layer Unit Tests (Spock Framework)
- EntityGraph
- Transaction Management (@Transactional)

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.example.mslibrarymanagementsystem
│   │       ├── auth
│   │       ├── config
│   │       ├── constants
│   │       ├── controller
│   │       ├── criteria
│   │       ├── dao
│   │       │   ├── entity
│   │       │   └── repository
│   │       ├── dto
│   │       ├── enums
│   │       ├── exception
│   │       ├── mapper
│   │       ├── response
│   │       ├── security
│   │       ├── service
│   │       └── Application
│   └── resources
│       ├── db.changelog
│       └── application.yml
└── test
```

## Installation

1. Clone the repository

```bash
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA.

3. Create a PostgreSQL database.

4. Configure the `application.yml` file.

5. Run the application.

## application.yml Example

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/postgres
    username: postgres
    password: your_password

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

## Swagger

After starting the application, open:

```text
http://localhost:8888/swagger-ui/index.html
```

## Testing

The service layer is tested using the **Spock Framework** with Groovy.

Implemented unit tests for:

- BookService
- AuthorService
- MemberService
- Transaction Rollback Scenario

## Features

### Core Features

- CRUD operations for Books
- CRUD operations for Authors
- CRUD operations for Members
- DTO Mapping
- Entity Relationships
- Validation
- Global Exception Handling
- Pagination
- Sorting
- Swagger / OpenAPI Documentation
- Dynamic Search by Book Title
- Dynamic Search by Author Name
- @Transactional Multi-Entity Operations
- N+1 Query Optimization using @EntityGraph
- Transaction Rollback Test (Spock)

### Security Features

- User Registration
- User Login
- JWT Authentication
- JWT Token Generation and Validation
- JWT Expiration Handling
- Role-Based Authorization (USER / ADMIN)
- Protected REST Endpoints
- Password Encryption using BCryptPasswordEncoder
- Custom Authentication Error Handling (401 Unauthorized)
- Custom Authorization Error Handling (403 Forbidden)
- JWT Secret and Expiration Configuration via Environment Variables

## Author

**Elvin Malikov**