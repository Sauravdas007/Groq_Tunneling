# Groq_Tunneling

# TunnelShare Backend Server

TunnelShare is a backend server for creating secure tunnels to expose local services over the internet. This project implements **user authentication** with JWT tokens and **tunnel management** APIs. It is designed as a learning and practical project to understand secure tunneling, REST APIs, and authentication workflows.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Setup & Run](#setup--run)
- [Authentication Process](#authentication-process)
- [Tunneling Process](#tunneling-process)
- [API Endpoints](#api-endpoints)
- [PowerShell Automation](#powershell-automation)
- [Security Considerations](#security-considerations)
- [License](#license)

---

## Project Overview

TunnelShare allows users to:

1. Register and login securely.
2. Create, list, and delete tunnels to expose local ports to the internet.
3. Authenticate all requests with JWT tokens to ensure secure access.

This project demonstrates **backend REST APIs, Spring Security, JWT, and tunneling concepts**.

---

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.3.4
- **Security:** Spring Security, JWT (JSON Web Token)
- **Database:** PostgreSQL
- **ORM:** Spring Data JPA
- **Build Tool:** Maven
- **Script Automation:** PowerShell

---

## Architecture

```
[User/Client] <--HTTP--> [TunnelShare Backend] <--JPA--> [PostgreSQL DB]
                                    |
                                    +--> JWT Auth & Token Management
                                    |
                                    +--> Tunnel Management (Create/List/Delete)
```

**Components:**

1. **AuthService:** Handles registration, login, and JWT token generation.
2. **JwtUtils:** Utility class for creating and validating JWT tokens.
3. **TunnelController:** Manages tunnel creation, listing, and deletion.
4. **Database:** Stores user credentials and tunnel metadata securely.
5. **PowerShell Script:** Automates API calls to backend for tunneling operations.

---

## Setup & Run

### 1. Clone Repository

```powershell
cd C:\Users\saura
git clone <your-repo-url> tunnelshare
cd tunnelshare\server
```

### 2. Configure Database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tunnelshare
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password

jwt.secret=your_jwt_secret
jwt.expiration=3600000  # 1 hour in milliseconds
```

### 3. Build Project

```powershell
mvn clean install
```

### 4. Run Server

```powershell
mvn spring-boot:run
```

Server runs at `http://localhost:8080`.

---

## Authentication Process

TunnelShare uses **JWT-based authentication** for secure API access:

1. **Registration:**
   - User provides `name`, `email`, `password`.
   - Backend hashes password using `BCrypt` and saves user to DB.
   - JWT token is generated and returned.

2. **Login:**
   - User provides `email` and `password`.
   - Backend verifies credentials.
   - JWT token is returned for subsequent API calls.

3. **Token Usage:**
   - All tunnel-related endpoints require a valid JWT token in `Authorization: Bearer <token>` header.

---

## Tunneling Process

The backend supports creating tunnels for local services:

1. **Create Tunnel:**
   - User specifies a tunnel `name` and `port`.
   - Backend stores tunnel metadata and marks it as active.
   
2. **List Tunnels:**
   - Returns all tunnels associated with the authenticated user.

3. **Delete Tunnel:**
   - Deletes a specific tunnel by its ID, revoking access to the exposed port.

**Note:** This implementation focuses on **metadata management** and authentication. Actual networking/port forwarding can be added as an advanced step.

---

## API Endpoints

### Authentication

| Endpoint         | Method | Body                                    | Description          |
|-----------------|--------|----------------------------------------|--------------------|
| `/api/auth/register` | POST   | `{ "name": "", "email": "", "password": "" }` | Register new user    |
| `/api/auth/login`    | POST   | `{ "email": "", "password": "" }`       | Login user & get JWT |

### Tunnel Management (JWT required)

| Endpoint                 | Method | Body                           | Description           |
|---------------------------|--------|-------------------------------|---------------------|
| `/api/tunnel/create`      | POST   | `{ "name": "", "port": 0 }`   | Create a new tunnel  |
| `/api/tunnel/list`        | GET    | None                          | List all tunnels     |
| `/api/tunnel/delete/{id}` | DELETE | None                          | Delete tunnel by ID  |

---

## PowerShell Automation

You can automate user and tunnel management using a **PowerShell script**:

- File: `TunnelShare.ps1`
- Features:
  - Register or login automatically
  - Create tunnels
  - List tunnels
  - Delete tunnels

**Usage:**

```powershell
cd C:\path\to\script
.\TunnelShare.ps1
```

**Note:** Backend must be running on `http://localhost:8080`.

---

## Security Considerations

- Passwords are hashed using **BCrypt** before saving to database.
- JWT tokens have expiration to limit misuse.
- All tunnel management APIs are secured via JWT.
- CSRF is disabled for API endpoints but should be enabled for browser-based clients in production.

---

## License

This project is for **educational purposes** and personal learning.

