# System Architecture Document

# FinSight Commerce Analytics

**Document Type:** System Architecture

**Architecture Style:** Layered Monolithic Architecture

---

# 1. Purpose

This document describes the high-level architecture, major system components, communication flow, deployment model, and technical design decisions for FinSight Commerce Analytics.

The objective is to provide a scalable, maintainable, and modular architecture suitable for a production-style web application.

---

# 2. Architecture Overview

FinSight follows a **Layered Monolithic Architecture**.

This architecture was selected because it:

* Separates business logic from presentation.
* Simplifies testing and debugging.
* Improves maintainability.
* Supports future migration to microservices if required.
* Fits the scope of an internship-scale application.

---

# 3. Technology Stack

## Frontend

* React.js
* React Router
* Tailwind CSS
* Axios

### Why?

React enables reusable UI components, efficient state updates, and a clean separation of presentation logic.

---

## Backend

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA

### Why?

Spring Boot provides rapid REST API development, dependency injection, validation, security integration, and a mature enterprise ecosystem.

---

## Database

* MySQL

### Why?

MySQL is a reliable relational database suitable for transactional systems involving customers, products, orders, and payments.

---

## Authentication

* JWT (JSON Web Token)

### Why?

JWT enables stateless authentication, making REST APIs scalable without maintaining server-side sessions.

---

# 4. High-Level Architecture

```text
Client (Browser)
        │
        ▼
React Frontend
        │
 REST API (HTTPS)
        │
        ▼
Spring Boot Backend
        │
 ┌──────┴──────┐
 │             │
Business Logic │
Authentication │
 │             │
 └──────┬──────┘
        ▼
MySQL Database
```

---

# 5. Layered Architecture

```text
Presentation Layer
        │
        ▼
Controller Layer
        │
        ▼
Service Layer
        │
        ▼
Repository Layer
        │
        ▼
Database
```

---

## Presentation Layer

Responsibilities

* User Interface
* Routing
* Form Validation
* API Calls

Technology

* React
* Tailwind CSS

---

## Controller Layer

Responsibilities

* Receive HTTP Requests
* Validate Request
* Return HTTP Response

---

## Service Layer

Responsibilities

* Business Logic
* Data Processing
* KPI Calculation
* Validation Rules

---

## Repository Layer

Responsibilities

* Database Queries
* CRUD Operations
* Entity Mapping

---

## Database Layer

Responsibilities

* Persistent Storage
* Relationships
* Constraints
* Transactions

---

# 6. Request Flow

Example: Create Order

```text
User

↓

React Form

↓

POST /orders

↓

Order Controller

↓

Order Service

↓

Order Repository

↓

MySQL

↓

Response

↓

Dashboard Refresh
```

---

# 7. Authentication Flow

```text
User Login

↓

Spring Security

↓

Credential Validation

↓

JWT Generated

↓

JWT Returned

↓

Stored in Browser

↓

Attached to Every API Request

↓

JWT Validation Filter

↓

Protected Resource
```

---

# 8. Database Communication

The backend communicates with MySQL using Spring Data JPA.

Responsibilities include:

* Entity Mapping
* Query Generation
* Relationship Management
* Transaction Handling

---

# 9. Exception Handling

A centralized exception handler manages all runtime exceptions.

Examples

* Invalid Credentials
* Duplicate Email
* Product Not Found
* Order Not Found
* Validation Failure

All errors return standardized JSON responses.

---

# 10. Security Architecture

Security measures include:

* Password Hashing (BCrypt)
* JWT Authentication
* Role-Based Authorization
* Input Validation
* SQL Injection Protection through JPA
* CORS Configuration

---

# 11. Folder Structure

```text
backend/
│
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── security/
├── config/
├── exception/
└── util/

frontend/
│
├── pages/
├── components/
├── services/
├── hooks/
├── context/
├── assets/
└── utils/
```

---

# 12. Scalability Considerations

The architecture supports future enhancements including:

* Redis caching
* Docker deployment
* Cloud deployment
* CI/CD pipelines
* API versioning
* Object storage for reports

These enhancements are intentionally excluded from Version 1.0 to keep the MVP focused.

---

# 13. Design Decisions

| Decision         | Rationale                                                                   |
| ---------------- | --------------------------------------------------------------------------- |
| Layered Monolith | Simpler development, testing, and maintenance than microservices for an MVP |
| React            | Component-based, reusable UI                                                |
| Spring Boot      | Enterprise-grade REST framework                                             |
| MySQL            | Strong support for relational business data                                 |
| JWT              | Stateless authentication suitable for REST APIs                             |
| JPA/Hibernate    | Reduces boilerplate and improves maintainability                            |

---

# 14. Non-Goals

The current architecture intentionally excludes:

* Microservices
* Kubernetes
* Event-driven messaging
* Real-time WebSockets
* AI services
* Third-party payment gateways

These are reserved for future versions.

---

# 15. Definition of Done

The architecture is considered successfully implemented when:

* All modules follow the layered architecture.
* Controllers contain no business logic.
* Services encapsulate business rules.
* Database access is isolated in repositories.
* JWT secures protected APIs.
* The frontend communicates exclusively through REST APIs.
* The application runs successfully with the documented project structure.
