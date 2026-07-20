# Library Management System

## About

Library Management System is a REST API developed with Spring Boot.  
The project allows managing books, authors, and members through CRUD operations.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Hibernate
- Gradle
- Swagger / OpenAPI
- Unit Tests (Spock Framework)
- Service Layer Unit Tests (Spock Framework)

## Project Structure

```
src
├── controller
├── service
├── dao
│   ├── entity
│   └── repository
├── dto
├── mapper
├── response
├── criteria
├── constants
├── exception
└── resources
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

```
http://localhost:8888/swagger-ui/index.html
```

## Testing

The service layer is tested using the **Spock Framework** with Groovy.

## Features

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

## Author

**Elvin Malikov**