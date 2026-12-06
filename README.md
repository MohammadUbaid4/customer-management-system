# Customer Management System

A RESTful Customer Management System developed using Java, Spring Boot, Spring Data JPA, and MySQL. This project performs CRUD operations and includes custom exception handling and input validation.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Features

- Add a new customer
- Retrieve all customers
- Retrieve a customer by ID
- Update customer details
- Delete a customer
- Custom exception handling
- Input validation
- Structured error responses

## Project Structure

```text
src/main/java/com/example/customermanagement/
│
├── controller/
│   └── CustomerController.java
│
├── entity/
│   └── Customer.java
│
├── repository/
│   └── CustomerRepository.java
│
├── service/
│   └── CustomerService.java
│
├── exception/
│   ├── CustomerNotFoundException.java
│   └── GlobalExceptionHandler.java
│
└── CustomermanagementApplication.java
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE customer_management;
```

Configure your database connection in:

`src/main/resources/application.properties`

Use your own local database credentials. Do not publish passwords or other secrets in GitHub.

## API Endpoints

Base URL:

```text
http://localhost:8080/api/customers
```

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Add customer |
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get customer by ID |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |

## Sample Request

**POST** `/api/customers`

```json
{
  "name": "Ubaid",
  "email": "ubaid@example.com"
}
```

## Input Validation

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
| 201 | Created |
| 400 | Bad Request – Validation Failed |
| 404 | Not Found – Customer Not Found |
| 500 | Internal Server Error |

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/MohammadUbaid4/customer-management-system.git
```

2. Open the project in IntelliJ IDEA.
3. Configure your MySQL database.
4. Run the Spring Boot application.
5. Test the APIs using Postman.

## Testing

The REST APIs can be tested using Postman.

Test cases include:
- Creating a customer
- Retrieving customers
- Updating customer details
- Deleting a customer
- Testing invalid input
- Testing customer not found errors

## Author

Mohammad Ubaid

GitHub: https://github.com/MohammadUbaid4