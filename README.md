# Online Banking Management System – Backend

A RESTful backend application for an Online Banking Management System developed using Java, Spring Boot, Spring Data JPA, and MySQL.

It manages customer accounts, authentication, deposits, withdrawals, and transaction records.

## Features

- Customer registration
- Customer login with BCrypt password hashing
- Automatic account number generation
- Account details management
- Balance inquiry
- Deposit money
- Withdraw money
- Transaction history
- Input validation
- Global exception handling
- Admin dashboard APIs
- Customer search
- Block and activate customer accounts

## Technologies Used

- Java
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- BCrypt
- Jakarta Validation
- REST API

## Database Configuration

Create a MySQL database:

`CREATE DATABASE online_banking_db;`

Configure these environment variables before running the application:

- `DB_URL` – JDBC database URL
- `DB_USERNAME` – MySQL username
- `DB_PASSWORD` – MySQL password

Default database URL:

`jdbc:mysql://localhost:3306/online_banking_db`

## Run Locally

1. Clone the repository:

   `git clone https://github.com/pratikdhone086-dev/online-banking-backend.git`

2. Open the project:

   `cd online-banking-backend`

3. Configure the database environment variables.

4. Run the application using Windows:

   `.\mvnw.cmd spring-boot:run`

5. The backend starts at:

   `http://localhost:8080`

## API Base URL

`http://localhost:8080/api`

## Frontend Integration

Frontend repository:

https://github.com/pratikdhone086-dev/online-banking-frontend

## Developer

Pratik Vijay Dhone

GitHub: https://github.com/pratikdhone086-dev

## Disclaimer

This is an educational banking simulation project, not a real banking application. It is not intended for real financial transactions or real customer information.