# Customer Management System

A RESTful Customer Management System developed using Java 21, Spring Boot 4.2.0, Spring Data JPA, Hibernate, MySQL, and Spring Security.

This project performs CRUD operations and includes custom exception handling, input validation, automated integration testing, and Role-Based Access Control (RBAC).

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Web
- Spring Data JPA
- Spring Security
- Hibernate
- MySQL
- H2 Database
- Maven
- JUnit 5
- RestTestClient
- BCrypt Password Encoder
- Postman
- IntelliJ IDEA

## Features

- Add a new customer
- Retrieve all customers
- Retrieve a customer by ID
- Update customer details
- Delete a customer
- Custom exception handling
- Centralized error responses
- Input validation
- Automated integration testing
- H2 in-memory database for testing
- HTTP Basic Authentication
- Role-Based Access Control (RBAC)
- BCrypt password encryption

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/customermanagement/
│   │   ├── config/
│   │   │   └── SecurityConfig.java
│   │   ├── controller/
│   │   │   └── CustomerController.java
│   │   ├── entity/
│   │   │   └── Customer.java
│   │   ├── repository/
│   │   │   └── CustomerRepository.java
│   │   ├── service/
│   │   │   └── CustomerService.java
│   │   ├── exception/
│   │   │   ├── CustomerNotFoundException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── CustomermanagementApplication.java
│   └── resources/
│       └── application.properties
│
└── test/
    ├── java/com/example/customermanagement/
    │   └── CustomermanagementApplicationTests.java
    └── resources/
        └── application.properties
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE customer_management;
```

Configure your database connection in:

`src/main/resources/application.properties`

Use your own local database credentials. Do not publish passwords or other secrets on GitHub.

### Test Database

Integration tests use an H2 in-memory database instead of the main MySQL database.

Test configuration is stored separately in:

`src/test/resources/application.properties`

This allows tests to run without modifying your main MySQL database.

## API Endpoints

Base URL:

`http://localhost:8080/api/customers`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Add customer |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get customer by ID |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |

## Role-Based Access Control (RBAC)

The application uses Spring Security to implement role-based authorization.

HTTP Basic Authentication is required to access the customer APIs.

### User Roles

The application currently supports two roles:

**USER**
- Can retrieve all customers.
- Can retrieve a customer by ID.
- Can create new customers.
- Can update customer details.
- Cannot delete customers.

**ADMIN**
- Can retrieve all customers.
- Can retrieve a customer by ID.
- Can create new customers.
- Can update customer details.
- Can delete customers.

### Access Control Matrix

| Operation | USER | ADMIN |
|---|---|---|
| GET all customers | Allowed | Allowed |
| GET customer by ID | Allowed | Allowed |
| POST customer | Allowed | Allowed |
| PUT customer | Allowed | Allowed |
| DELETE customer | Denied | Allowed |

### Security Implementation

- Spring Security protects all API endpoints.
- HTTP Basic Authentication is used for authentication.
- `@EnableMethodSecurity` enables method-level security.
- `@PreAuthorize` restricts access based on user roles.
- `BCryptPasswordEncoder` encrypts passwords.
- `SecurityFilterChain` configures HTTP security.
- CSRF is disabled for this API testing setup.

### Demo Credentials

The current implementation uses in-memory authentication.

| Role | Username | Password |
|---|---|---|
| USER | `user` | `user123` |
| ADMIN | `admin` | `admin123` |

These credentials are for local development and testing only. Do not use these demo credentials in production.

### Postman Security Testing

The following access-control scenarios were verified using Postman:

| Test | Expected Result | Verified Result |
|---|---|---|
| USER GET customers | 200 OK | 200 OK |
| USER DELETE customer | 403 Forbidden | 403 Forbidden |
| ADMIN DELETE customer | 200 OK | 200 OK |

## Sample Request

**POST** `/api/customers`

```json
{
  "name": "Ubaid",
  "email": "ubaid@example.com"
}
```

## Input Validation

The project uses Jakarta Bean Validation.

- Customer name cannot be blank.
- Email cannot be blank.
- Email must have a valid format.

Invalid input returns HTTP `400 Bad Request`.

## Custom Exception Handling

The project uses:

- `CustomerNotFoundException` for customers that do not exist.
- `GlobalExceptionHandler` using `@RestControllerAdvice` to handle exceptions centrally.

### Sample Error Response

```json
{
  "error": "Customer Not Found",
  "message": "Customer not found with id: 100"
}
```

### HTTP Status Codes

| Status Code | Description |
|---|---|
| 200 | OK |
| 400 | Bad Request – Validation Failed |
| 401 | Unauthorized – Authentication Required |
| 403 | Forbidden – Insufficient Permissions |
| 404 | Not Found – Customer Not Found |
| 500 | Internal Server Error |

## Integration Testing

The project includes automated integration tests for the `CustomerController`.

Testing technologies:

- `@SpringBootTest` with `RANDOM_PORT`
- `RestTestClient` for HTTP requests
- JUnit 5 for test execution
- H2 in-memory database for test isolation

### Test Cases

The existing integration test class verifies:

1. Creating a customer using POST.
2. Retrieving all customers using GET.
3. Retrieving a customer by ID.
4. Updating customer details using PUT.
5. Deleting a customer using DELETE.
6. Verifying that a deleted customer returns HTTP 404.

The tests also verify HTTP status codes and response body values.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/MohammadUbaid4/customer-management-system.git
```

2. Open the project in IntelliJ IDEA.
3. Configure your MySQL database.
4. Run the Spring Boot application.
5. Test the APIs using Postman.
6. Select Basic Auth in Postman and provide the appropriate demo credentials.

### Run Integration Tests

Using IntelliJ IDEA:

- Open `CustomermanagementApplicationTests.java`.
- Click the Run icon beside the test class.

Or use Maven:

```bash
mvn test
```

Note: After enabling Spring Security, the existing integration tests may need authentication configuration before they pass again.

## Author

**Mohammad Ubaid**

GitHub: https://github.com/MohammadUbaid4

## GitHub Repository

https://github.com/MohammadUbaid4/customer-management-system
