# Customer Management System

A full-stack Customer Management System built with Java, Spring Boot, Spring Security, MySQL, HTML, CSS, and JavaScript. It provides REST APIs for managing customers and a browser-based dashboard for creating, viewing, and deleting customer records.

## Features

- Create and view customer records from the dashboard.
- Update and delete customer records through REST endpoints.
- Client-side form validation for required name and email fields.
- Server-side validation and centralized exception handling.
- Role-Based Access Control (RBAC) with Spring Security.
- BCrypt password encoding.
- Integration tests for customer API operations.
- Static frontend served by Spring Boot.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Backend language |
| Spring Boot | Application framework |
| Spring Web | REST API |
| Spring Data JPA / Hibernate | Persistence and ORM |
| Spring Security | Authentication and authorization |
| MySQL | Main database |
| HTML, CSS, JavaScript | Dashboard frontend |
| Maven | Build and dependency management |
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
│   │   │   ├── entity/           # JPA entities
│   │   │   ├── exception/        # Custom exceptions and global handler
│   │   │   ├── repository/      # Spring Data repositories
│   │   │   └── service/         # Business logic
│   │   └── resources/
│   │       ├── static/           # index.html, CSS and JavaScript
│   │       └── application.properties
│   └── test/                     # Integration tests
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

Configure your local MySQL connection in `src/main/resources/application.properties`. Keep actual usernames and passwords private; use environment variables or an untracked local configuration for secrets.

## Run the Application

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

## Testing

- REST endpoints can be tested with Postman using HTTP Basic Authentication.
- The USER role should receive `403 Forbidden` when attempting to delete a customer.
- The ADMIN role is authorized to delete customers.
- Integration tests are included under `src/test`.

## Author

**Mohammad Ubaid**  
GitHub: [MohammadUbaid4](https://github.com/MohammadUbaid4)
