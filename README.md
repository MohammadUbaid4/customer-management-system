# Customer Management System

A simple RESTful CRUD application built using **Spring Boot, Spring Data JPA, and MySQL** to manage customer records.

## Project Overview

The Customer Management System allows users to create, retrieve, update, and delete customer records through REST APIs.

This project demonstrates the implementation of layered architecture in Spring Boot and database integration using Spring Data JPA.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- IntelliJ IDEA

## Project Structure

```text
src/main/java/com/example/customermanagement/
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
├── controller/
│   └── CustomerController.java
│
└── CustomermanagementApplication.java
```

## Database Configuration

Database Name: `customer_management`

Table Name: `customers`

| Column | Data Type |
|---|---|
| id | BIGINT (Primary Key) |
| name | VARCHAR |
| email | VARCHAR |

## REST API Endpoints

Base URL: `http://localhost:8080/api/customers`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customers` | Add a new customer |
| GET | `/api/customers` | Retrieve all customers |
| GET | `/api/customers/{id}` | Retrieve customer by ID |
| PUT | `/api/customers/{id}` | Update customer details |
| DELETE | `/api/customers/{id}` | Delete a customer |

## Sample JSON Request

```json
{
  "name": "Rahul",
  "email": "rahul@gmail.com"
}
```

## How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Create a MySQL database named `customer_management`.
4. Configure your MySQL username and password in `application.properties`.
5. Run `CustomermanagementApplication.java`.
6. Use Postman to test the REST API endpoints.

## Application Configuration

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/customer_management
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Note:** Replace the password placeholder with your local MySQL password. Do not commit real database credentials to GitHub.

## Features

- Create customer records
- Retrieve all customers
- Retrieve customers by ID
- Update existing customer information
- Delete customer records
- MySQL database integration
- RESTful API architecture

## Testing

All five CRUD operations were tested successfully using Postman.

## Author

**Mohammad Ubaid**

GitHub: https://github.com/MohammadUbaid4

---

*This project was developed as a practical learning project to understand Spring Boot REST API development and database integration.*