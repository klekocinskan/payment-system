## Payment System API

Simple backend application for handling users and transactions.
Built with Java and Spring Boot, using PostgreSQL and Docker.


###Tech Stack
Java 17
Spring Boot
Spring Data JPA (Hibernate)
PostgreSQL
Docker & Docker Compose
JUnit & Mockito

### Features
Create users
Execute transactions
Transaction status handling (SUCCESS / FAILED / FLAGGED)
Pagination and filtering (by userId)
Global exception handling
Persistent database using Docker volumes
Unit tests for service layer

### ▶️ How to run
🐳 Run with Docker 
docker compose up --build

Application will be available at:

http://localhost:8080

Stop application

docker compose down

View logs

docker compose logs -f

Reset database (remove data)

docker compose down -v

### Example endpoints

####Create user
POST /users

{
"name": "Natalia",
"balance": 300000,
"currency": "EUR"
}

####Create transaction
POST /transactions

{
"userId": "USER_ID",
"amount": 100,
"currency": "EUR"
}

{
"userId": "1",
"amount": 300,
"currency": "EUR"
}

{
"userId": "1",
"amount": 15000,
"currency": "EUR"
}

{
"userId": "2",
"amount": 100,
"currency": "EUR"
}

🟡 Large transaction (may be flagged)

{
"userId": "USER_ID",
"amount": 15000,
"currency": "PLN"
}


####Get transactions (pagination)

GET /transactions?page=0&size=5

####Filter by user
GET /transactions?userId={userId}&page=0&size=5

####Get transaction by id

GET /transactions/{id}

###Currency handling

Transactions are allowed only in the same currency as the user account.

This prevents incorrect balance calculations (e.g. PLN vs EUR).

###Architecture

Controller → HTTP layer

Service → business logic

Repository → database access

DTO → request/response separation

###Notes

The application is fully containerized using Docker

PostgreSQL runs in a Docker container

Data is persisted using Docker volumes

The system is ready to be deployed on any server using Docker Compose

