# Testing Strategy

# FinSight Commerce Analytics

**Testing Approach:** Test Pyramid

---

# 1. Purpose

This document defines the testing strategy for FinSight Commerce Analytics to ensure correctness, reliability, maintainability, and production readiness.

---

# 2. Testing Levels

## Unit Testing

Purpose

Test individual classes and methods.

Backend

* Service Layer
* Utility Classes
* Business Logic

Frontend

* React Components
* Utility Functions
* Custom Hooks

---

## Integration Testing

Purpose

Verify interaction between application layers.

Examples

* Controller → Service
* Service → Repository
* Repository → Database

---

## API Testing

Purpose

Validate REST endpoints.

Tools

* Postman
* Swagger
* Spring Boot Test

---

## UI Testing

Purpose

Verify page rendering and user interactions.

Examples

* Login
* Customer CRUD
* Dashboard Navigation

---

## Manual Testing

Scenarios

* Login Flow
* Customer Management
* Product Management
* Order Creation
* Dashboard Updates
* CSV Export

---

# 3. Test Cases

Authentication

* Valid Login
* Invalid Login
* Expired JWT
* Unauthorized Access

Customers

* Create Customer
* Update Customer
* Delete Customer
* Duplicate Email

Products

* Invalid Price
* Negative Stock
* Delete Product

Orders

* Create Order
* Invalid Customer
* Empty Order

Payments

* Successful Payment
* Failed Payment

Dashboard

* Revenue Calculation
* KPI Accuracy

---

# 4. Test Coverage Goals

Backend

≥80%

Frontend

≥70%

Critical Business Logic

100%

---

# 5. Definition of Done

* Unit tests pass
* Integration tests pass
* APIs verified
* No critical defects
* Manual testing completed
