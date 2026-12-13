# KEYSTONE – Field Service Management Platform

Java full-stack internship project. This repository contains the Spring Boot backend source code and related project files.

## Technology stack
- Java 21
- Spring Boot (see `pom.xml` for the exact version)
- Spring Data JPA / Hibernate
- PostgreSQL
- Spring Security and JWT
- Maven

## Prerequisites
- JDK 21
- PostgreSQL
- Maven (or use the included Maven wrapper)

## Configure before running
Create a PostgreSQL database named `key_stone`, then set these environment variables in your operating system or IDE run configuration:

- `DB_URL` – for example `jdbc:postgresql://localhost:5432/key_stone`
- `DB_USERNAME` – your PostgreSQL username
- `DB_PASSWORD` – your PostgreSQL password
- `JWT_SECRET` – a randomly generated secret of at least 32 bytes for HS256
- `MAIL_USERNAME` – optional email account used by password-reset email functionality
- `MAIL_PASSWORD` – optional email app password (never commit it)

Do not put real passwords, API keys, tokens, or private credentials in source files.

## Run the application
From this directory, run:

```bash
./mvnw spring-boot:run
```

On Windows Command Prompt or PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application is configured to use port 8080 by default. API endpoints are defined in the controller classes under `src/main/java/com/key_stone/Controller`.

## Current implementation note
This repository reflects the code currently available in the submitted project archive. Some modules and end-to-end functionality may be incomplete; please refer to the project report and demonstration for the features that were actually implemented and tested.
