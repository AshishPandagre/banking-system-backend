# 🏦 Banking System Backend

A robust, transactional banking REST API built with **Java**, **Spring Boot**, and **PostgreSQL**. This project demonstrates production-grade practices including **Flyway** for database migrations, **DTO-based** data handling, global exception management, and **ACID-compliant** financial transactions.

## Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.4.1
* **Database:** PostgreSQL
* **ORM:** Hibernate / Spring Data JPA
* **Migration:** Flyway
* **Security:** Spring Security
* **Build Tool:** Maven

## Key Features

* **User Management:** Secure user registration with email unique validation.
* **Account Management:** Create multiple bank accounts (Savings/Checking) for users.
* **Money Transfers:** Transactional fund transfers between accounts.
    * *ACID Compliance:* Ensures money is never lost; if a credit fails, the debit rolls back.
* **Database Migrations:** Version-controlled database schema using Flyway.
* **Global Error Handling:** Centralized exception handling (`@ControllerAdvice`) for clean API responses.
* **Input Validation:** Strict DTO validation using Jakarta Validation (`@NotNull`, `@DecimalMin`, etc.).