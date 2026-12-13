# ChatApp (`com.vois:chatapp`)

A Spring Boot chat application designed with role-based views for **Admin**, **Agent**, and **Customer** workflows.

## Overview

The application models user accounts with three distinct roles to support separate operational views:

- **Admin (`ROLE_ADMIN`)** – Administrative view for managing users, agents, and system oversight.
- **Agent (`ROLE_AGENT`)** – Support agent view for handling and responding to customer conversations.
- **Customer (`ROLE_CUSTOMER`)** – Customer view for initiating and participating in chat sessions.

> **Current Project Status:** The project currently contains the Spring Boot application entry point, MySQL/JPA configuration, and the `User` entity (`users` table). Repositories, services, security configuration, controllers, and UI/API views are still to be implemented.

## Tech Stack

- **Java:** 17
- **Framework:** Spring Boot `4.2.0`
  - Spring Web MVC (`spring-boot-starter-webmvc`)
  - Spring Data JPA (`spring-boot-starter-data-jpa`)
  - Spring Security (`spring-boot-starter-security`)
  - Jakarta Bean Validation (`spring-boot-starter-validation`)
- **Database:** MySQL (`mysql-connector-j`)
- **Build Tool:** Maven (via included Maven Wrapper `mvnw` / `mvnw.cmd`)

## Project Structure

```text
chatapp/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/vois/chatapp/
    │   │   ├── ChatappApplication.java      # Spring Boot entry point
    │   │   └── entities/
    │   │       └── User.java                # JPA entity mapped to "users" table
    │   └── resources/
    │       └── application.properties       # MySQL & JPA configuration
    └── test/
        └── java/com/vois/chatapp/
            └── ChatappApplicationTests.java # Spring Boot context test
```

## Data Model

### `User` (`users` table)

Defined in `src/main/java/com/vois/chatapp/entities/User.java`:

| Field | Type | Constraints / Notes |
| --- | --- | --- |
| `id` | `Long` | Primary key, auto-generated (`GenerationType.IDENTITY`) |
| `username` | `String` | Unique, `@NotBlank` |
| `password` | `String` | `@NotBlank` |
| `role` | `String` | Expected values: `ROLE_CUSTOMER`, `ROLE_AGENT`, `ROLE_ADMIN` |

## Prerequisites

- **JDK 17** (or newer, with `JAVA_HOME` set)
- **MySQL** running on `localhost:3306`

## Configuration

1. Create the MySQL database if it does not exist:

   ```sql
   CREATE DATABASE IF NOT EXISTS chatdb;
   ```

2. Review and update database credentials in `src/main/resources/application.properties` for your environment:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/chatdb
   spring.datasource.username=<your-mysql-username>
   spring.datasource.password=<your-mysql-password>
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

## Running the Application

Use the Maven Wrapper from the project root:

- **Windows (PowerShell / CMD):**
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```

- **macOS / Linux:**
  ```bash
  ./mvnw spring-boot:run
  ```

## Running Tests

- **Windows (PowerShell / CMD):**
  ```powershell
  .\mvnw.cmd test
  ```

- **macOS / Linux:**
  ```bash
  ./mvnw test
  ```
