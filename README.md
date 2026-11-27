# Stock Tracker API

A RESTful CRUD API for managing products, categories, and stock movements, built with Spring Boot and MySQL.

## Overview

This project implements the core functionality of a basic inventory management system:

- Full CRUD operations for products and categories
- Recording stock movements (stock in / stock out)
- Automatic product quantity updates based on stock movements
- Business rule validation (e.g. preventing stock-out operations when insufficient stock is available)
- Input validation and centralized error handling

## Tech Stack

- Java 17
- Spring Boot 4.2 (Spring Web, Spring Data JPA, Validation)
- MySQL 8
- Maven
- Swagger / OpenAPI for API documentation

## Architecture

The project follows a standard layered architecture:

```
controller   → Handles incoming HTTP requests
service      → Contains business logic
repository   → Handles database access
entity       → Represents database tables
exception    → Centralized exception handling
```

## API Endpoints

### Products

| Method | Endpoint             | Description          |
|--------|----------------------|-----------------------|
| GET    | `/api/products`      | List all products    |
| GET    | `/api/products/{id}` | Get a single product  |
| POST   | `/api/products`      | Create a new product  |
| PUT    | `/api/products/{id}` | Update a product      |
| DELETE | `/api/products/{id}` | Delete a product      |

### Categories

| Method | Endpoint               | Description             |
|--------|------------------------|---------------------------|
| GET    | `/api/categories`      | List all categories      |
| GET    | `/api/categories/{id}` | Get a single category    |
| POST   | `/api/categories`      | Create a new category    |
| PUT    | `/api/categories/{id}` | Update a category        |
| DELETE | `/api/categories/{id}` | Delete a category        |

### Stock Movements

| Method | Endpoint                                   | Description                       |
|--------|---------------------------------------------|-------------------------------------|
| GET    | `/api/stock-movements`                      | List all stock movements          |
| GET    | `/api/stock-movements/product/{productId}`  | List movements for a product      |
| POST   | `/api/stock-movements/product/{productId}`  | Create a new stock movement       |

## Setup

### Requirements

- Java 17+
- MySQL 8+
- Maven (bundled via `mvnw`)

### Steps

1. Clone the repository:
   ```bash
   git clone <your-repo-link>
   ```

2. Create a database in MySQL:
   ```sql
   CREATE DATABASE stock_tracker;
   ```

3. Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/stock_tracker
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

4. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

5. Access the API documentation:
   ```
   http://localhost:8080/swagger-ui.html
   ```

## Notes

Beyond basic CRUD, this project also demonstrates:

- Transactional consistency with `@Transactional`
- Centralized exception handling with `@ControllerAdvice`
- Relational entity modeling (`@ManyToOne` / `@OneToMany`)
- Input validation with `@Valid`, `@NotBlank`, `@Min`

## Author

Yiğit Özel