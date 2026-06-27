# API Specification

# FinSight Commerce Analytics

**API Style:** REST

**Authentication:** JWT Bearer Token

**Response Format:** JSON

---

# 1. API Overview

The FinSight backend exposes RESTful APIs to manage authentication, customers, products, orders, payments, reports, and dashboards.

All protected endpoints require a valid JWT token.

---

# 2. Base URL

```
http://localhost:8080/api/v1
```

---

# 3. Authentication

Authorization Header

```
Authorization: Bearer <JWT_TOKEN>
```

---

# 4. Authentication APIs

## Register

POST /auth/register

Purpose

Create new user.

Request

```json
{
  "name":"John",
  "email":"john@gmail.com",
  "password":"password123",
  "role":"SALES_MANAGER"
}
```

Response

```json
{
  "message":"User Registered Successfully"
}
```

---

## Login

POST /auth/login

Request

```json
{
  "email":"john@gmail.com",
  "password":"password123"
}
```

Response

```json
{
  "token":"jwt_token",
  "role":"SALES_MANAGER"
}
```

---

# 5. Customer APIs

## Get Customers

GET /customers

Returns

* Customer List

---

## Get Customer

GET /customers/{id}

Returns

* Customer Details

---

## Create Customer

POST /customers

---

## Update Customer

PUT /customers/{id}

---

## Delete Customer

DELETE /customers/{id}

---

# 6. Product APIs

GET /products

GET /products/{id}

POST /products

PUT /products/{id}

DELETE /products/{id}

---

# 7. Category APIs

GET /categories

POST /categories

PUT /categories/{id}

DELETE /categories/{id}

---

# 8. Order APIs

GET /orders

GET /orders/{id}

POST /orders

PUT /orders/{id}

PATCH /orders/{id}/status

DELETE /orders/{id}

---

# 9. Payment APIs

GET /payments

GET /payments/{id}

POST /payments

PUT /payments/{id}

---

# 10. Dashboard APIs

GET /dashboard/overview

Returns

* Total Revenue
* Orders
* Customers
* Products

---

GET /dashboard/revenue

Returns Monthly Revenue

---

GET /dashboard/orders

Returns Order Analytics

---

GET /dashboard/customers

Returns Customer Analytics

---

GET /dashboard/products

Returns Product Analytics

---

# 11. Reports APIs

GET /reports/revenue

GET /reports/orders

GET /reports/customers

GET /reports/products

GET /reports/export

Downloads CSV Report

---

# 12. Standard Response

Success

```json
{
    "success":true,
    "message":"Operation Successful",
    "data":{}
}
```

Error

```json
{
    "success":false,
    "message":"Resource Not Found",
    "errors":[]
}
```

---

# 13. HTTP Status Codes

| Code | Meaning               |
| ---- | --------------------- |
| 200  | Success               |
| 201  | Created               |
| 204  | Deleted Successfully  |
| 400  | Bad Request           |
| 401  | Unauthorized          |
| 403  | Forbidden             |
| 404  | Not Found             |
| 409  | Conflict              |
| 500  | Internal Server Error |

---

# 14. API Versioning

Current Version

```
/api/v1
```

Future versions

```
/api/v2
```

---

# 15. Security

* JWT Authentication
* BCrypt Password Hashing
* Input Validation
* Role-Based Authorization
* CORS Configuration

---

# 16. Definition of Done

The API layer is complete when:

* All endpoints are implemented.
* Validation is enforced.
* Error responses follow a standard format.
* APIs are documented.
* Postman collection is available.
* Swagger UI is generated.
