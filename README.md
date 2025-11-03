# Bakery Management API - Spring Boot Project

## Overview

A complete Spring Boot REST API for managing a bakery business, including bakeries, products, customers, and orders. Built with Spring Boot 3, Spring Data JPA, and MySQL 8.

## Domain & Business Logic

**Entities:**
- **Bakery**: A bakery store that sells products
- **Product**: Items sold by the bakery (name, price, stock)
- **Customer**: People who place orders (name, email - unique)
- **Order**: Orders created by customers
- **OrderItem**: Individual items within an order (product, quantity, price at order time)

**Relationships:**
- Bakery → Product: OneToMany (one bakery has many products)
- Customer → Order: OneToMany (one customer has many orders)
- Order → OrderItem: OneToMany (one order has many items)
- OrderItem → Product: ManyToOne (each item references a product)

**Business Rules:**
- When an order is created, `priceAtOrder` is saved from the product's current price (price snapshot)
- Product stock is automatically decreased by the ordered quantity
- Customer email must be unique (duplicate email returns "Email already used" error)

## Technologies

- Spring Boot 3.5.7
- Spring Data JPA
- MySQL 8
- Bean Validation (Jakarta Validation)
- Maven

## Project Structure

```
src/
├─ main/java/adamandcyrine/example/project/
│ ├─ model/          # JPA entities
│ ├─ repository/     # JPA repositories
│ ├─ service/        # Business logic layer
│ ├─ controller/     # REST API endpoints
│ ├─ exception/      # Global exception handler
│ └─ ProjectApplication.java
├─ resources/
│ └─ application.properties
└─ test/
```

## Prerequisites

- Java 21
- Maven 3.6+
- MySQL 8.0+
- Postman (for testing)

## Setup Instructions

### 1. Create MySQL Database

Connect to MySQL and run:

```sql
CREATE DATABASE IF NOT EXISTS bakerydb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties` and update the MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bakerydb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password_here
```

### 3. Run the Application

Using Windows PowerShell:

```powershell
./mvnw.cmd clean package
./mvnw.cmd spring-boot:run
```

The API will start on **http://localhost:8081**

## API Endpoints

### Base URL
```
http://localhost:8081
```

### Bakeries

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/bakeries?page=0&size=10` | List all bakeries (paginated) |
| GET | `/api/bakeries/list` | List all bakeries (array only) |
| GET | `/api/bakeries/{id}` | Get bakery by ID |
| POST | `/api/bakeries` | Create a new bakery |
| PUT | `/api/bakeries/{id}` | Update bakery |
| DELETE | `/api/bakeries/{id}` | Delete bakery |

### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products?page=0&size=10` | List all products (paginated) |
| GET | `/api/products/list` | List all products (array only) |
| GET | `/api/products/{id}` | Get product by ID |
| GET | `/api/products/bakery/{bakeryId}` | Get products by bakery ID |
| POST | `/api/products` | Create a new product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

### Customers

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/customers?page=0&size=10` | List all customers (paginated) |
| GET | `/api/customers/list` | List all customers (array only) |
| GET | `/api/customers/{id}` | Get customer by ID |
| POST | `/api/customers` | Create a new customer |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |

### Orders

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/orders?page=0&size=10` | List all orders (paginated) |
| GET | `/api/orders/list` | List all orders (array only) |
| GET | `/api/orders/{id}` | Get order by ID |
| POST | `/api/orders` | Create a new order |
| DELETE | `/api/orders/{id}` | Delete order |

## Postman Examples

### 1. Create a Bakery

**POST** `/api/bakeries`

```json
{
  "name": "Sunrise Bakery",
  "address": "42 River Road"
}
```

**Response:** `201 Created` with bakery object including `id`

### 2. Create Products

**POST** `/api/products`

```json
{
  "name": "Sourdough Loaf",
  "price": 4.5,
  "stock": 80,
  "bakery": { "id": 1 }
}
```

**Response:** `201 Created` with product object including bakery details

### 3. Create a Customer

**POST** `/api/customers`

```json
{
  "name": "Alice",
  "email": "alice@example.com"
}
```

**Response:** `201 Created` with customer object

**Note:** Attempting to create a customer with an existing email returns `400 Bad Request`:
```json
{
  "error": "Email already used"
}
```

### 4. Create an Order

**POST** `/api/orders`

```json
{
  "customer": { "id": 1 },
  "items": [
    { "product": { "id": 1 }, "quantity": 3 },
    { "product": { "id": 2 }, "quantity": 2 }
  ]
}
```

**Response:** `201 Created` with order object including:
- Customer details
- Order items with `priceAtOrder` (snapshot of product price at order time)
- Product stock automatically decreased

### 5. Delete Operations

**DELETE** `/api/bakeries/{id}` (or products/customers/orders)

**Response:** `200 OK`
```json
{
  "message": "Bakery deleted successfully"
}
```

## Features

### Validation
- Names cannot be blank
- Prices and stock must be >= 0
- Email must be valid format and unique per customer
- Order item quantity must be >= 1

### Error Handling
- **404 Not Found**: Resource doesn't exist
- **400 Bad Request**: Validation errors or business rule violations (e.g., duplicate email)
- **500 Internal Server Error**: Server-side errors

All errors return JSON:
```json
{
  "error": "Error message here"
}
```

### HTTP Status Codes
- `200 OK`: Successful GET, PUT, DELETE
- `201 Created`: Successful POST
- `400 Bad Request`: Validation or business rule errors
- `404 Not Found`: Resource not found
- `500 Internal Server Error`: Server errors

## Deliverables Checklist

- [x] Complete code in GitHub repository
- [x] Clean package structure (model, repository, service, controller, exception)
- [x] README.md with context, entities, endpoints, and instructions
- [x] Postman screenshots in `postman_screenshots/` folder
- [ ] Add teacher as collaborator: `awadi.hatem@gmail.com`

## Notes

- Tables are auto-created by Hibernate on first run (`spring.jpa.hibernate.ddl-auto=update`)
- To reset the database, drop and recreate it, then restart the application
- The project uses MySQL 8 (not H2 in-memory)
- Port 8081 is configured in `application.properties` (changeable via `server.port`)

## Authors

Adam & Cyrine
