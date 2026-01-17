# E-Commerce Microservices

Inventory and Order services with FIFO batch processing.

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Running Tests

Run all tests for both services:

```bash
cd inventory-service
mvn clean test

cd ../order-service
mvn clean test
```

## Running the Application

**Step 1: Start Inventory Service**
```bash
cd inventory-service
mvn spring-boot:run
```
Service will start on `http://localhost:8081`

**Step 2: Start Order Service (in a new terminal)**
```bash
cd order-service
mvn spring-boot:run
```
Service will start on `http://localhost:8080`

## Endpoints

**Inventory Service (8081):**
- `GET /inventory/{productId}` - Get batches by product
- `POST /inventory/update` - Update inventory
- Swagger UI: `http://localhost:8081/swagger-ui.html`

**Order Service (8080):**
- `POST /order` - Create order
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Architecture

- **Factory Pattern**: Extensible inventory processing (FIFO)
- **Liquibase**: Database migrations with CSV data loading
- **H2 Database**: In-memory database (auto-configured)
- **Layered Architecture**: Controller → Service → Repository

## Tech Stack

Java 17, Spring Boot, JPA, H2, Liquibase, RestTemplate, Lombok, Swagger/OpenAPI
