# Payment System API

Backend application for managing users and transactions.
Built with Java and Spring Boot, using PostgreSQL and Docker.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA (Hibernate)
* PostgreSQL
* Docker and Docker Compose
* JUnit and Mockito

---

## Features

* Create users
* Execute transactions
* Transaction status handling (SUCCESS / FAILED / FLAGGED)
* Pagination and filtering (by userId)
* Global exception handling
* Persistent database using Docker volumes
* Unit tests for service layer

---

## How to run

Run the application using Docker:

```bash
docker compose up -d --build
```

Application will be available at:

```
http://localhost:8080
```

Stop the application:

```bash
docker compose down
```

View logs:

```bash
docker compose logs -f
```

Reset database (remove data):

```bash
docker compose down -v
```

---

## Example endpoints

### Create user

```http
POST /users
```

```json
{
  "name": "Natalia",
  "balance": 300000,
  "currency": "EUR"
}
```

---

### Create transaction

```http
POST /transactions
```

```json
{
  "userId": "1",
  "amount": 100,
  "currency": "EUR"
}
```

```json
{
  "userId": "1",
  "amount": 300,
  "currency": "EUR"
}
```

```json
{
  "userId": "1",
  "amount": 15000,
  "currency": "EUR"
}
```

---

### Get transactions (pagination)

```http
GET /transactions?page=0&size=5
```

---

### Filter by user

```http
GET /transactions?userId=1&page=0&size=5
```

---

### Get transaction by id

```http
GET /transactions/{id}
```

---

## Currency handling

Transactions are allowed only in the same currency as the user account.

This prevents incorrect balance calculations (e.g. PLN vs EUR).

---

## Architecture

* Controller – HTTP layer
* Service – business logic
* Repository – database access
* DTO – request/response separation

---

## Notes

* The application is containerized using Docker
* PostgreSQL runs in a Docker container
* Data is persisted using Docker volumes
* The system is ready to be deployed using Docker Compose

---
