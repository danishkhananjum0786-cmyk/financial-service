# 📘 Account Service

A Spring Boot 3 (Java 17+) REST service to manage **Accounts** and their **Transactions**.
Implements CRUD-style APIs for accounts, and atomic transaction handling (credit/debit).

---

## ⚡ Tech Stack

* Java 17+
* Spring Boot 3.x
* Maven
* H2 (in-memory DB, easy to run)
* JPA/Hibernate
* JUnit + Mockito (tests)

---

## 🏗️ Setup Instructions

### Prerequisites

* Java 17+ installed
* Maven installed (comes with most IDEs like IntelliJ/Eclipse)

### Run the Service

```bash
mvn spring-boot:run
```

The service starts at: `http://localhost:8080`

### Database

* Uses **H2 in-memory database** (no setup needed).
* H2 Console available at:
  `http://localhost:8080/h2-console`

    * JDBC URL: `jdbc:h2:mem:testdb`
    * User: `sa`
    * Password: *(empty)*

---

## 🔗 API Endpoints

### 1. Create Account

**POST** `/api/v1/accounts`

**Request Body**

```json
{
  "accountName": "Savings Account",
  "currency": "USD",
  "balance": 1000
}
```

**Response**

```json
{
  "accountId": "2d53d3e3-06ad-4b19-b502-23f93cd342c9",
  "accountName": "Savings Account",
  "balance": 1000,
  "currency": "USD"
}
```

---

### 2. Get Account Details

**GET** `/api/v1/accounts/{accountId}`

**Response**

```json
{
  "accountId": "2d53d3e3-06ad-4b19-b502-23f93cd342c9",
  "accountName": "Savings Account",
  "balance": 1000,
  "currency": "USD"
}
```

---

### 3. Perform Transaction

**POST** `/api/v1/accounts/{accountId}/transactions`

**Request Body**

```json
{
  "type": "DEBIT",
  "amount": 200,
  "description": "Groceries"
}
```

**Response**

```json
{
  "transactionId": "45f0db1c-9f68-4c39-8d64-7853d53a1d2a",
  "accountId": "2d53d3e3-06ad-4b19-b502-23f93cd342c9",
  "type": "DEBIT",
  "amount": 200,
  "timestamp": "2025-08-25T13:30:00",
  "description": "Groceries",
  "updatedBalance": 800
}
```

If balance is insufficient for DEBIT → returns **400 Bad Request**.

---

### 4. Get Account Transactions

**GET** `/api/v1/accounts/{accountId}/transactions`

**Optional Query Params**

* `startDate` (ISO 8601 datetime, e.g. `2025-08-01T00:00:00`)
* `endDate` (ISO 8601 datetime, e.g. `2025-08-31T23:59:59`)

**Response**

```json
[
  {
    "transactionId": "45f0db1c-9f68-4c39-8d64-7853d53a1d2a",
    "accountId": "2d53d3e3-06ad-4b19-b502-23f93cd342c9",
    "type": "DEBIT",
    "amount": 200,
    "timestamp": "2025-08-25T13:30:00",
    "description": "Groceries",
    "updatedBalance": 800
  },
  {
    "transactionId": "bf11a84a-1111-4cc3-9a45-111f1d2c88f7",
    "accountId": "2d53d3e3-06ad-4b19-b502-23f93cd342c9",
    "type": "CREDIT",
    "amount": 500,
    "timestamp": "2025-08-25T15:00:00",
    "description": "Salary",
    "updatedBalance": 1300
  }
]

## 🧪 Running Tests

Run all unit + integration tests:

```bash
mvn test
```

* **Unit Tests** → Services (business logic, balance updates, validation).
* **Integration Tests** → Controllers (API endpoint behavior, H2 DB persistence).
* Target: **80%+ coverage**.

---

## Assumptions

* Account balance cannot go negative.
* AccountId and TransactionId are UUID strings.
* Supported currencies are free-form strings (e.g., "USD", "INR").
  (In real-world, we’d validate against ISO 4217 codes.)
* Transactions are atomic & ACID (using Spring’s `@Transactional`).

---

##Trade-offs & Design Decisions

* **H2 in-memory DB** chosen for simplicity (no external setup). Easily replaceable with PostgreSQL/MySQL by changing `application.properties`.
* Used **DTOs** (`AccountRequest`, `AccountResponse`, `TransactionRequest`, `TransactionResponse`) to decouple persistence layer from API.
* **Error handling** via `GlobalExceptionHandler`, returning structured JSON errors:

  ```json
  { "error": "Insufficient balance" }
  ```
* Kept the project minimal to fit in \~4 hours, but structured in layered architecture (`controller`, `service`, `repository`).

---

## Project Structure (summary)

```
account-service/
 ├── controller/        # REST controllers
 ├── dto/               # Request/response DTOs
 ├── entity/            # JPA entities
 ├── repository/        # Spring Data JPA repositories
 ├── service/           # Business logic
 ├── exception/         # Custom exceptions + handler
 ├── test/              # Unit & integration tests
 └── pom.xml            # Maven build
```

---

Would you like me to also write the **`GlobalExceptionHandler.java`** so your API returns clean JSON error messages (instead of raw stack traces)?
