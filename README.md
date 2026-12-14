# Customer Management System

A full-stack Customer Management System built with Java, Spring Boot, Spring Security, MySQL, HTML, CSS, and JavaScript. It provides REST APIs for managing customers and a browser-based dashboard for creating, viewing, and deleting customer records.

The application also supports Docker-based deployment using Docker Compose.

## Features

- Create and view customer records from the dashboard.
- Update and delete customer records through REST endpoints.
- Client-side form validation for required name and email fields.
- Server-side validation and centralized exception handling.
- Role-Based Access Control (RBAC) with Spring Security.
- BCrypt password encoding.
- Integration tests for customer API operations.
- Static frontend served by Spring Boot.
- Docker containerization.
- MySQL database running in a Docker container.
- Docker Compose for managing multiple services.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Backend language |
| Spring Boot | Application framework |
| Spring Web | REST API |
| Spring Data JPA / Hibernate | Persistence and ORM |
| Spring Security | Authentication and authorization |
| MySQL 8.0 | Main database |
| HTML, CSS, JavaScript | Dashboard frontend |
| Maven | Build and dependency management |
| Docker | Application containerization |
| Docker Compose | Multi-container orchestration |
| Postman | API testing |

## Dashboard Preview

![Customer Management Dashboard](screenshots/customer-dashboard.png)

## Project Structure

```text
customer-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/example/customermanagement/
│   │   │   ├── config/          # Spring Security configuration
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── entity/          # JPA entities
│   │   │   ├── exception/       # Custom exceptions and global handler
│   │   │   ├── repository/      # Spring Data repositories
│   │   │   └── service/         # Business logic
│   │   └── resources/
│   │       ├── static/          # Dashboard HTML, CSS and JavaScript
│   │       └── application.properties
│   └── test/                    # Integration tests
├── screenshots/
│   └── customer-dashboard.png
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

## REST API Endpoints

Base URL: `http://localhost:8080/api/customers`

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get a customer by ID |
| POST | `/api/customers` | Create a customer |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |

### Sample request body

```json
{
  "name": "John Doe",
  "email": "john@gmail.com"
}
```

## Role-Based Access Control

The application uses Spring Security method-level authorization.

| Operation | USER | ADMIN |
|---|---:|---:|
| View customers | Allowed | Allowed |
| Add customers | Allowed | Allowed |
| Update customers | Allowed | Allowed |
| Delete customers | Denied | Allowed |

### Local demonstration accounts

- USER: username `user`, password `user123`
- ADMIN: username `admin`, password `admin123`

These are in-memory demonstration accounts configured for local testing. They are not production credentials. Do not deploy the demo passwords or commit real database credentials to a public repository.

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE customer_management;
```

Configure your local MySQL connection in `src/main/resources/application.properties`.

Keep actual usernames and passwords private; use environment variables or an untracked local configuration for secrets.

## Docker Deployment

The project uses Docker to containerize the Spring Boot application and MySQL database.

### Docker Services

| Service | Container Name | Port |
|---|---|---|
| Spring Boot Application | customer-api | 8080 |
| MySQL Database | customer-mysql | 3307 (host), 3306 (container) |

A Docker volume named `mysql_data` is used to persist MySQL database data.

### Run Using Docker Compose

**Prerequisites:**
- Docker Desktop installed and running.
- Docker Compose available.

Build and start the containers:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs app
```

Stop containers:

```bash
docker compose down
```

The MySQL data volume is retained when using the above command.

### Environment Variables

The Spring Boot application uses environment variables for database configuration:

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

For Docker Compose, the application connects to MySQL through the Docker service hostname `mysql`.

Keep database credentials in a local `.env` file and add `.env` to `.gitignore` before pushing the project to GitHub.

## Testing

REST endpoints can be tested with Postman or cURL using HTTP Basic Authentication.

### Docker API Testing

Get all customers:

```bash
curl -u user:user123 http://localhost:8080/api/customers
```

Create a customer:

```bash
curl -u user:user123 -X POST http://localhost:8080/api/customers \
-H "Content-Type: application/json" \
-d '{"name":"Docker Test","email":"docker@example.com"}'
```

USER DELETE restriction:

```bash
curl -i -u user:user123 -X DELETE http://localhost:8080/api/customers/1
```

Expected response: `403 Forbidden`

ADMIN DELETE:

```bash
curl -i -u admin:admin123 -X DELETE http://localhost:8080/api/customers/1
```

Expected response: `200 OK`

### Verified Test Results

| Test | Result |
|---|---|
| Docker image build | Successful |
| MySQL container | Healthy |
| Spring Boot container | Running |
| GET customers | Successful |
| POST customer | Successful |
| USER DELETE | 403 Forbidden |
| ADMIN DELETE | 200 OK |

Integration tests are included under `src/test`.

## Run the Application Locally

1. Clone the repository:

```bash
git clone https://github.com/MohammadUbaid4/customer-management-system.git
```

2. Open the project in IntelliJ IDEA.
3. Create the `customer_management` database in MySQL.
4. Configure the local database connection without exposing credentials.
5. Reload Maven dependencies.
6. Run `CustomermanagementApplication`.
7. Open the dashboard at `http://localhost:8080/`.

## GitHub Repository

[Customer Management System](https://github.com/MohammadUbaid4/customer-management-system)

## Author

**Mohammad Ubaid**

GitHub: [MohammadUbaid4](https://github.com/MohammadUbaid4)

---

Developed as a practical project to learn Spring Boot REST API development, database integration, Spring Security, and Docker containerization.