# Customer Management System

A full-stack Customer Management System built with Java, Spring Boot, Spring Security, MySQL, HTML, CSS, and JavaScript. It provides REST APIs for managing customers and a browser-based dashboard for creating, viewing, updating, and deleting customer records.

The application also supports Docker-based deployment using Docker Compose, application monitoring through Spring Boot Actuator, asynchronous task execution, in-memory caching, interactive API documentation using Swagger UI, and automated CI/CD using GitHub Actions.

## Features

- Create, view, update, and delete customer records.
- Retrieve customers created within the last 7 days.
- Insert multiple customer records using JDBC batch processing.
- Configurable HikariCP database connection pooling.
- Database index on the customer creation timestamp.
- Hibernate SQL logging and statistics configuration for query diagnostics.
- Automatic customer creation timestamp tracking.
- RESTful API architecture.
- Interactive API documentation using Swagger UI and OpenAPI.
- API endpoint descriptions using `@Tag`, `@Operation`, and `@Parameter`.
- Client-side form validation.
- Server-side validation and centralized exception handling.
- Role-Based Access Control (RBAC) with Spring Security.
- BCrypt password encoding.
- Integration tests for customer API operations.
- Static frontend served by Spring Boot.
- Docker containerization.
- MySQL database running in a Docker container.
- Docker Compose for managing multiple services.
- Spring Boot Actuator for application health monitoring.
- ADMIN-only access to Actuator endpoints.
- Asynchronous mock welcome email task after customer creation.
- Custom thread pool using Spring's `ThreadPoolTaskExecutor`.
- Configurable task rejection handling using `CallerRunsPolicy`.
- In-memory caching for customer lookups using Spring Cache.
- Automated application build and test using GitHub Actions.
- Docker image publishing to GitHub Container Registry (GHCR) on published GitHub Releases.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Backend language |
| Spring Boot | Application framework |
| Spring Web | REST API |
| Spring Data JPA / Hibernate | Persistence and ORM |
| Spring Security | Authentication and authorization |
| Spring Boot Actuator | Application monitoring |
| Springdoc OpenAPI | API documentation |
| Swagger UI | Interactive API testing |
| Spring Task Execution | Asynchronous task processing and thread pool management |
| Spring Cache | In-memory caching |
| MySQL 8.0 | Main database |
| HTML, CSS, JavaScript | Dashboard frontend |
| Maven | Build and dependency management |
| Docker | Application containerization |
| Docker Compose | Multi-container orchestration |
| GitHub Actions | CI/CD automation |
| GitHub Container Registry (GHCR) | Docker image hosting |
| Postman | API testing |

## Dashboard Preview

![Customer Management Dashboard](screenshots/customer-dashboard.png)

## Project Structure

```text
customer-management-system/
├── .github/
│   └── workflows/
│       └── ci-cd.yml          # GitHub Actions CI/CD pipeline
├── src/
│   ├── main/
│   │   ├── java/com/example/customermanagement/
│   │   │   ├── config/          # Security, OpenAPI, cache and async configuration
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── entity/          # JPA entities
│   │   │   ├── exception/       # Custom exceptions and global handler
│   │   │   ├── repository/      # Spring Data repositories
│   │   │   └── service/         # Business logic, customer and email services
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
| GET | `/api/customers/recent` | Get customers created within the last 7 days |
| GET | `/api/customers/{id}` | Get a customer by ID |
| POST | `/api/customers` | Create a customer |
| POST | `/api/customers/batch` | Insert multiple customers using JDBC batch processing |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |

### Sample Request Body

```json
{
  "name": "John Doe",
  "email": "john@gmail.com"
}
```

### Recent Customers API

Retrieves customers created within the last 7 days.

**Endpoint:**

```http
GET /api/customers/recent
```

**Authentication:** HTTP Basic Authentication

**Access:** USER and ADMIN

**Implementation:**

- A `createdAt` field tracks when each customer is created.
- The timestamp is automatically generated using JPA's `@PrePersist` lifecycle callback.
- A native SQL query filters customers created within the last 7 days.
- Results are sorted by creation date in descending order.

**SQL Query:**

```sql
SELECT *
FROM customers
WHERE created_at >= DATE_SUB(NOW(), INTERVAL 7 DAY)
ORDER BY created_at DESC;
```

**Sample Response:**

```json
[
  {
    "id": 2,
    "name": "Rahul Sharma",
    "email": "rahul@example.com",
    "createdAt": "2026-12-16T14:00:45.516"
  }
]
```

### Batch Customer Insert API

Inserts multiple customer records using `JdbcTemplate.batchUpdate()`.

**Endpoint:**

```http
POST /api/customers/batch
```

**Authentication:** HTTP Basic Authentication

**Access:** USER and ADMIN

**Sample Request Body:**

```json
[
  {
    "name": "Aarav Sharma",
    "email": "aarav@example.com"
  },
  {
    "name": "Priya Patel",
    "email": "priya@example.com"
  }
]
```

The endpoint validates the submitted customer list and returns the number of inserted records. An empty list is rejected.

**Implementation note:** The entity uses `GenerationType.IDENTITY`. JDBC batch processing is therefore implemented explicitly with `JdbcTemplate.batchUpdate()` rather than relying on Hibernate entity-insert batching.

## Swagger UI and OpenAPI Documentation

The application integrates Springdoc OpenAPI to automatically generate API documentation from the Spring Boot REST controllers.

Swagger UI provides an interactive interface to explore and test the customer management endpoints directly from a browser.

### Swagger UI

Open the following URL after starting the application:

```text
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON Documentation

The generated OpenAPI specification is available at:

```text
http://localhost:8080/v3/api-docs
```

### Documentation Annotations

The `CustomerController` uses the following OpenAPI annotations:

| Annotation | Purpose |
|---|---|
| `@Tag` | Groups customer-related API endpoints |
| `@Operation` | Provides endpoint summaries and descriptions |
| `@Parameter` | Documents path variables such as customer ID |
| `@Schema` | Describes the Customer request and response model |
| `@RequestBody` | Documents request body details |

### API Metadata

OpenAPI metadata is configured through `OpenApiConfig.java`.

The documentation includes:

- API title: Customer Management API
- API version: 1.0.0
- Description: REST API documentation for Customer Management System

### Swagger Testing

The following operations were tested through Swagger UI:

| Operation | Endpoint | Result |
|---|---|---|
| Get customer by ID | `GET /api/customers/{id}` | Successful for an existing customer |
| Get all customers | `GET /api/customers` | Successful |
| Create customer | `POST /api/customers` | Successful |
| Update customer | `PUT /api/customers/{id}` | Successful |
| Delete customer | `DELETE /api/customers/{id}` | Successful |
| Get recent customers | `GET /api/customers/recent` | Successful |

**Testing Notes:**

- A request for a non-existing customer ID returned `404 Not Found`, as expected.
- A request for an existing customer returned `200 OK`.
- Customer creation returned the saved customer details.
- Customer update returned the updated customer details.
- Customer deletion returned a successful deletion message.
- The recent customers endpoint returned customer records created within the last seven days.

## Role-Based Access Control

The application uses Spring Security method-level authorization.

| Operation | USER | ADMIN |
|---|---|---|
| View customers | Allowed | Allowed |
| Add customers | Allowed | Allowed |
| Update customers | Allowed | Allowed |
| Delete customers | Denied | Allowed |

### Local Demonstration Accounts

- USER: username `user`, password `user123`
- ADMIN: username `admin`, password `admin123`

These are in-memory demonstration accounts configured for local testing. They are not production credentials.

Do not deploy demo passwords or commit real database credentials to a public repository.

## Spring Boot Actuator

Spring Boot Actuator is integrated into the application for monitoring application health and displaying application information.

### Available Endpoints

| Endpoint | Description | Access |
|---|---|---|
| `/actuator/health` | Application health status | ADMIN |
| `/actuator/info` | Application information | ADMIN |

### Health Monitoring

The health endpoint provides information about:

- Application status
- MySQL database connectivity
- Disk space
- Liveness state
- Readiness state

### Security Configuration

- Actuator endpoints are protected using Spring Security.
- ADMIN users can access Actuator endpoints.
- USER access is restricted with HTTP 403 Forbidden.
- Health endpoint details are configured to be shown only to authorized users.

### Application Information

The Info endpoint provides:

- Application name
- Application description
- Application version

### Actuator Testing

Check application health:

```bash
curl -u admin:admin123 http://localhost:8080/actuator/health
```

Check application information:

```bash
curl -u admin:admin123 http://localhost:8080/actuator/info
```

Check liveness:

```bash
curl -u admin:admin123 http://localhost:8080/actuator/health/liveness
```

Test USER access restriction:

```bash
curl -i -u user:user123 http://localhost:8080/actuator/health
```

Expected response: `403 Forbidden`

### Verified Actuator Results

| Test | Result |
|---|---|
| Admin Health Endpoint | Successful |
| Admin Info Endpoint | Successful |
| USER Access Restriction | 403 Forbidden |
| MySQL Health Indicator | UP |
| Application Health | UP |

Note: Micrometer request metrics are not configured in the current implementation.

## Spring Cache

The application uses Spring's caching abstraction with an in-memory `ConcurrentMapCache` managed by `SimpleCacheManager` to reduce repeated database reads when retrieving an individual customer.

### Cache Configuration

- `@EnableCaching` enables annotation-driven caching.
- `SimpleCacheManager` registers a cache named `customers`.
- `ConcurrentMapCache` stores customer records in memory.
- `@Cacheable(value = "customers", key = "#id")` caches the result of `getCustomerById(id)`. A cache hit can return the stored customer without another database query.
- `@CacheEvict(value = "customers", allEntries = true)` on customer update and delete operations clears the cache so later reads can retrieve current data from the database.

### Cache Verification

Call the same customer endpoint twice after starting the application:

```bash
curl -u user:user123 http://localhost:8080/api/customers/2
curl -u user:user123 http://localhost:8080/api/customers/2
```

The first read should fetch the customer from MySQL and populate the cache. The second read should be served from the cache. In the Hibernate SQL console, the repeated read should therefore produce only one `SELECT` query, provided the cache has not been cleared or evicted between requests.

A simple PowerShell timing comparison can also be used:

```powershell
$first = Measure-Command {
    curl.exe -s -u user:user123 http://localhost:8080/api/customers/2 | Out-Null
}
$second = Measure-Command {
    curl.exe -s -u user:user123 http://localhost:8080/api/customers/2 | Out-Null
}
Write-Host "First Read (Cache Miss): $($first.TotalMilliseconds) ms"
Write-Host "Second Read (Cache Hit): $($second.TotalMilliseconds) ms"
```

The timing values are approximate end-to-end request times and can vary because they include HTTP and application overhead; they are not a controlled performance benchmark.

**Note:** This is an in-memory cache. Its contents are lost when the application restarts, and it is not a distributed cache shared between application instances. Cache hit/miss log messages should only be documented as verified after they appear in the application console.

## Asynchronous Welcome Email

The application demonstrates asynchronous task execution using Spring's `@Async` annotation.

When a customer is created, `CustomerService` saves the customer and triggers a mock welcome email task through `EmailService`. The API response does not wait for the simulated five-second email task to finish.

### Implementation

- `@EnableAsync` enables asynchronous method execution in `AsyncConfig`.
- `EmailService` contains the mock welcome email task.
- `CustomerService` triggers the task after saving a customer.
- `@Async("taskExecutor")` runs the task using the configured custom executor.

### Custom Thread Pool Configuration

The application uses Spring's `ThreadPoolTaskExecutor` with these settings:

| Configuration | Value | Purpose |
|---|---:|---|
| Core pool size | 2 | Core worker threads |
| Maximum pool size | 5 | Maximum worker threads |
| Queue capacity | 100 | Pending tasks held in the queue |
| Thread name prefix | `Customer-Async-` | Identifies async worker threads |
| Rejection policy | `CallerRunsPolicy` | Runs a submitted task in the caller thread if the executor and queue cannot accept more work |

### Execution Flow

1. The client sends a `POST` request to `/api/customers`.
2. `CustomerService` saves the customer in MySQL.
3. `CustomerService` invokes `EmailService`.
4. The async task runs on a `Customer-Async-` worker thread.
5. The API returns the saved customer without waiting for the mock email task to finish.

### Testing

Create a customer using `POST /api/customers`, then check the Spring Boot console for log messages similar to:

```text
Welcome email task started for: customer@example.com
Welcome email sent successfully to: Test Customer (customer@example.com)
```

The mock task includes a five-second delay to demonstrate that it runs asynchronously.

**Note:** This is a simulated email task. It writes log messages only; no actual email is sent. The configured rejection policy is documented, but its full-queue behavior has not been load-tested.

## GitHub Actions CI/CD

The project includes a GitHub Actions workflow located at:

```text
.github/workflows/ci-cd.yml
```

This workflow automates the Maven build, test execution, and Docker image publishing process.

### Workflow Triggers

The workflow runs automatically when:

- Code is pushed to the `main` branch.
- A pull request targeting the `main` branch is opened or updated.
- A GitHub Release is published.

### CI/CD Pipeline

The workflow contains three jobs:

| Job | Description |
|---|---|
| Build Maven Application | Sets up Java 21 and builds the application using Maven. |
| Run Maven Tests | Sets up Java 21 and executes the Maven test suite. |
| Build and Publish Docker Image | Builds and publishes the Docker image to GHCR after successful build and test jobs when a GitHub Release is published. |

### Maven Build

The build job uses:

```bash
mvn -B -DskipTests package
```

This generates the application JAR file.

### Automated Testing

The test job executes:

```bash
mvn -B test
```

This runs the project's Maven test suite.

The Docker publishing job depends on both the build and test jobs succeeding.

### Docker Image Publishing

When a GitHub Release is published, GitHub Actions builds the Docker image and pushes it to GitHub Container Registry (GHCR).

**Published Docker image:**

```text
ghcr.io/mohammadubaid4/customer-management-system
```

**Published image tags:**

```text
ghcr.io/mohammadubaid4/customer-management-system:latest

ghcr.io/mohammadubaid4/customer-management-system:v1.0.0
```

### GitHub Release v1.0.0

The first official project release has been published successfully.

- Release version: `v1.0.0`
- Release title: Customer Management System v1.0.0
- Release branch: `main`
- Release status: Published
- Latest release: Yes
- Docker image publishing: Successful

**Release link:**

https://github.com/MohammadUbaid4/customer-management-system/releases/tag/v1.0.0

**GitHub Packages:**

https://github.com/MohammadUbaid4/customer-management-system/packages

**GitHub Actions:**

https://github.com/MohammadUbaid4/customer-management-system/actions

### GitHub Actions Configuration

The workflow uses:

- `actions/checkout` to check out the source code.
- `actions/setup-java` to configure Java 21.
- Maven dependency caching.
- Docker Buildx to build the Docker image.
- Docker Login Action to authenticate with GHCR.
- Docker Build Push Action to publish the image.
- GitHub's `GITHUB_TOKEN` with `packages: write` permission for registry authentication.

No separate personal access token is required by the configured workflow.

### How to Monitor the Workflow

1. Open the GitHub repository.
2. Navigate to the **Actions** tab.
3. Select the latest workflow run.
4. Review the build, test, and Docker publishing job results.
5. Open GitHub Packages to verify the published Docker image.

**Important Notes:**

- Normal pushes and pull requests run the build and test jobs.
- Docker image publishing runs only when a GitHub Release is published.
- The workflow automates CI and Docker image publishing; it does not deploy the application to a hosting server.
- A successful workflow run should be verified in the GitHub Actions tab.

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE customer_management;
```

Configure your local MySQL connection in `src/main/resources/application.properties`.

Keep actual usernames and passwords private. Use environment variables or an untracked local configuration for secrets.

## Docker Deployment

The project uses Docker to containerize the Spring Boot application and MySQL database.

### Docker Services

| Service | Container Name | Port |
|---|---|---|
| Spring Boot Application | customer-api | 8080 |
| MySQL Database | customer-mysql | 3307 (host), 3306 (container) |

A Docker volume named `mysql_data` is used to persist MySQL database data.

### Prerequisites

- Docker Desktop installed and running.
- Docker Compose available.

### Run Using Docker Compose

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

### Run the Published Docker Image

The published application image is available from GHCR:

```bash
docker pull ghcr.io/mohammadubaid4/customer-management-system:v1.0.0
```

The image contains the Spring Boot application. It requires a reachable MySQL database and correctly configured datasource environment variables to run.

For example, when a MySQL service is available on the same Docker network:

```bash
docker run -d \
  --name customer-api \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/customer_management \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=your_database_password \
  ghcr.io/mohammadubaid4/customer-management-system:v1.0.0
```

Replace the example database password and connection details with your own secure configuration. The hostname `mysql` must resolve to the MySQL service on the same Docker network.

### Environment Variables

The Spring Boot application uses environment variables for database configuration:

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

For Docker Compose, the application connects to MySQL through the Docker service hostname `mysql`.

Keep database credentials in a local `.env` file and add `.env` to `.gitignore` before pushing the project to GitHub.

## Database and API Performance Optimization

### HikariCP Connection Pool

The application uses HikariCP as its JDBC connection pool. The following settings are configured:

| Setting | Value |
|---|---:|
| Pool name | `CustomerHikariPool` |
| Maximum pool size | 10 |
| Minimum idle connections | 5 |
| Connection timeout | 30,000 ms |
| Idle timeout | 600,000 ms (10 minutes) |
| Maximum connection lifetime | 1,800,000 ms (30 minutes) |

The pool was verified through Spring Boot Actuator metrics. During verification, the pool reported 5 idle connections, a maximum size of 10, and 0 pending connection requests.

Example metric endpoints (ADMIN authentication required):

```text
/actuator/metrics/hikaricp.connections.active
/actuator/metrics/hikaricp.connections.idle
/actuator/metrics/hikaricp.connections.max
/actuator/metrics/hikaricp.connections.pending
```

### Hibernate Query Diagnostics

Hibernate SQL logging and Hibernate statistics generation are configured to assist with development-time query diagnostics. SQL statements can be inspected in the application console. These diagnostics are not a substitute for a production-grade query profiler or a controlled performance benchmark.

### Database Index

An index was added to the `created_at` column of the `customers` table:

```sql
CREATE INDEX idx_customers_created_at
ON customers(created_at);
```

This index is intended to support date-based filtering used by the recent-customers query. The index was verified with `SHOW INDEX FROM customers`.

### JDBC Batch Insert

The batch endpoint uses `JdbcTemplate.batchUpdate()` to submit multiple customer inserts through JDBC batch processing:

```http
POST /api/customers/batch
```

The batch endpoint was tested with three customer records and returned a successful insertion response.

### Concurrent API Load Test

A local concurrent request test was performed against:

```http
GET http://localhost:8080/api/customers
```

The test used 10 PowerShell background workers, with 10 requests per worker.

| Metric | Result |
|---|---:|
| Concurrent workers | 10 |
| Requests per worker | 10 |
| Total requests | 100 |
| Successful requests (HTTP 200) | 100 |
| Failed requests | 0 |
| Success rate | 100% |

All 100 requests completed successfully in this test.

**Benchmark limitations:**

- This was a PowerShell-based concurrent request test, not an Apache Bench (`ab`) benchmark.
- The recorded worker timings are accumulated request times per worker, not a single overall elapsed duration.
- Throughput (requests per second), average latency, and percentile latency were not calculated.
- Results are from a local development environment and should not be treated as production capacity measurements.

## Testing

REST endpoints can be tested with Swagger UI, Postman, or cURL using HTTP Basic Authentication where required by the security configuration.

### Docker API Testing

Get all customers:

```bash
curl -u user:user123 http://localhost:8080/api/customers
```

Get recent customers:

```bash
curl -u user:user123 http://localhost:8080/api/customers/recent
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
| GET recent customers | Successful |
| Recent customer timestamp | Successfully generated |
| USER DELETE | 403 Forbidden |
| ADMIN DELETE | 200 OK |
| Actuator Health | UP |
| Actuator Info | Successful |
| Actuator USER restriction | 403 Forbidden |
| Swagger UI | Successfully opened |
| OpenAPI JSON | Successfully generated |
| Swagger POST | 200 OK |
| Swagger GET existing customer | 200 OK |
| Swagger GET missing customer | 404 Not Found |
| Swagger PUT | 200 OK |
| Swagger DELETE | 200 OK |
| Swagger recent customers | 200 OK |
| GitHub Actions build | Successful |
| GitHub Actions tests | Successful |
| Release-triggered Docker publishing | Successful |
| GHCR package publication | Successful |

Integration tests are included under `src/test`.

## Latest Docker Compose Verification (January 2, 2027)

The application was rebuilt and started locally using Docker Compose from the project root. The following results were observed during the latest verification:

| Check | Observed result |
|---|---|
| Docker image build | Successful |
| `customer-mysql` container | Running and healthy |
| `customer-api` container | Running; host port `8080` mapped to container port `8080` |
| MySQL host port | `3307` mapped to container port `3306` |
| Actuator health endpoint | Overall status `UP` |
| Database health indicator | `UP` (MySQL) |
| Disk space, liveness and readiness indicators | `UP` |
| Swagger UI | Opened successfully; all seven customer endpoints were visible |
| Swagger authentication | User login completed successfully |
| Git synchronization | `git push origin main` reported `Everything up-to-date`; working tree was clean |

Health check command (ADMIN credentials required):

```powershell
curl.exe -u admin:admin123 http://localhost:8080/actuator/health
```

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

The Docker Compose build and local runtime checks above were completed successfully. The GitHub Actions workflow had passed in an earlier run, but a new workflow run specifically for the latest documentation/performance commit was not separately confirmed during this verification.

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
8. Open Swagger UI at `http://localhost:8080/swagger-ui/index.html`.

## GitHub Repository

[Customer Management System](https://github.com/MohammadUbaid4/customer-management-system)

## Author

**Mohammad Ubaid**

GitHub: [MohammadUbaid4](https://github.com/MohammadUbaid4)

---

Developed as a practical project to learn Spring Boot REST API development, database integration, Spring Security, application monitoring, API documentation, caching, asynchronous processing, Docker containerization, and CI/CD automation using GitHub Actions.