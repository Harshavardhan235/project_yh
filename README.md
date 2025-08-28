# Smart Inventory Management System

A comprehensive inventory management system built with Spring Boot 3.x, Java 17, MySQL, Redis, JWT authentication, and OpenAPI docs.

## Tech Stack
- Java 17+
- Spring Boot 3.x: Web, Security, Data JPA, Validation, Cache (Redis)
- MySQL, Redis
- JWT for authentication and role-based authorization
- Springdoc OpenAPI for API docs
- Maven, JUnit 5

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+ (or install via Chocolatey: `choco install maven` or Winget: `winget install Apache.Maven`)
- MySQL running locally with a database `smart_inventory`
- Redis running locally on 6379

### Configuration
Update `src/main/resources/application.yml` as needed:
- MySQL: `spring.datasource.*`
- Redis: `spring.data.redis.*`
- JWT: `jwt.secret`, `jwt.issuer`, `jwt.expiration-minutes`

### Build & Run
```bash
mvn spring-boot:run
```

If Maven is not installed, install it (Windows):
- Chocolatey: `choco install maven`
- Winget: `winget install Apache.Maven`

App runs at `http://localhost:8080`.

OpenAPI docs at `http://localhost:8080/swagger-ui.html`.

## Authentication
- Register: `POST /api/auth/register`
- Login: `POST /api/auth/login`
- Use `Authorization: Bearer <token>` header for protected endpoints

## Modules
- User Management: users with roles `ADMIN`, `MANAGER`, `STAFF`
- Product Management: products, categories, SKU, pricing, reorder levels
- Inventory Tracking: stock quantity, movements (IN/OUT)
- Supplier Management: CRUD, purchase orders
- Sales & Analytics: basic reporting endpoints

## Package Structure
- `config` – security and OpenAPI configuration
- `controller` – REST controllers
- `service` – business logic
- `repository` – Spring Data JPA repositories
- `entity` – JPA entities
- `dto` – request/response DTOs
- `security` – JWT services & filters
- `exception` – global exception handling

## Notes
- Default schema auto-updates via `spring.jpa.hibernate.ddl-auto=update` for development.
- Replace `jwt.secret` with a strong key in production.
- Add migrations (Flyway/Liquibase) and extend tests for production readiness.

