# Finance Tracker API

A Spring Boot backend application for tracking personal income and expenses.

## Features

- Add income and expense transactions
- View all transactions
- Calculate current balance
- Get expense summary by category

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Git & GitHub

---

## Project Structure

src/main/java/com/aditi/finance_tracker_api

├── controller

├── service

├── repository

├── model

├── dto

└── FinanceTrackerApiApplication.java

---

## API Endpoints

### Add Transaction

POST /api/transactions

Request Body:

```json
{
  "amount": 5000,
  "type": "INCOME",
  "category": "Saving"
}
```

---

### Get All Transactions

GET /api/transactions

---

### Get Balance

GET /api/transactions/balance

---

### Get Expense Summary

GET /api/transactions/summary

---

## Database

This project uses H2 in-memory database.

H2 Console URL:

http://localhost:8080/h2-console

Credentials:

JDBC URL: jdbc:h2:mem:testdb

Username: sa

Password:

---

## How to Run the Project

### Clone Repository

```bash
git clone https://github.com/aditiii001/finance-tracker-api
```

### Open in IntelliJ IDEA

Open the project folder in IntelliJ IDEA.

### Run Application

Run:

FinanceTrackerApiApplication.java

Application will start on:

http://localhost:8080

---

## Testing APIs

Use Postman to test APIs.

Example:

POST http://localhost:8080/api/transactions

---

## Future Improvements

- MySQL Integration
- Swagger/OpenAPI
- Validation
- Exception Handling
- JWT Authentication
- Docker Deployment

---

## Author

Aditi Tripathi