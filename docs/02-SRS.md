# Software Requirements Specification (SRS)

# FinSight Commerce Analytics


**Project Type:** Full-Stack Business Intelligence Platform
**Technology Stack:** React.js, Spring Boot, MySQL

---

# 1. Purpose

The purpose of this document is to define the software requirements for FinSight Commerce Analytics. It serves as the primary technical reference for developers, designers, testers, and future contributors during the development lifecycle.

---

# 2. Product Overview

FinSight Commerce Analytics is a web-based business intelligence platform for e-commerce businesses.

The application enables businesses to manage operational data while providing dashboards that visualize key business metrics including revenue, orders, inventory, customer growth, and payment performance.

The platform combines operational management with analytics in a single application.

---

# 3. Stakeholders

* Business Owner
* Administrator
* Sales Manager
* Finance Manager
* Developers
* QA Engineers

---

# 4. User Roles

## Administrator

Permissions

* Manage Users
* Assign Roles
* Manage Products
* View Reports
* View Dashboard

---

## Sales Manager

Permissions

* Manage Customers
* Manage Products
* Create Orders
* View Dashboard

---

## Finance Manager

Permissions

* View Payments
* Generate Reports
* View Revenue Dashboard

---

## Business Owner

Permissions

* Read-only access
* Executive Dashboard
* KPI Reports

---

# 5. Business Workflow

```text
Login

↓

Dashboard

↓

Manage Customers

↓

Manage Products

↓

Create Order

↓

Record Payment

↓

Dashboard Automatically Updates

↓

Generate Reports
```

---

# 6. Functional Requirements

## Authentication

FR-01

The system shall allow user registration.

FR-02

The system shall authenticate users using JWT.

FR-03

The system shall support role-based authorization.

FR-04

The system shall allow secure logout.

---

## Dashboard

FR-05

Display Total Revenue.

FR-06

Display Monthly Revenue.

FR-07

Display Customer Statistics.

FR-08

Display Order Statistics.

FR-09

Display Product Statistics.

FR-10

Display Payment Statistics.

---

## Customer Management

FR-11

Create Customer.

FR-12

Update Customer.

FR-13

Delete Customer.

FR-14

Search Customer.

FR-15

View Customer Details.

---

## Product Management

FR-16

Create Product.

FR-17

Update Product.

FR-18

Delete Product.

FR-19

Manage Categories.

---

## Orders

FR-20

Create Orders.

FR-21

Update Order Status.

FR-22

View Order History.

FR-23

Cancel Orders.

---

## Payments

FR-24

Store Payment Information.

FR-25

Display Payment History.

FR-26

Track Payment Status.

---

## Reports

FR-27

Generate Revenue Report.

FR-28

Generate Customer Report.

FR-29

Generate Product Report.

FR-30

Export CSV.

---

# 7. Use Cases

## UC-01 User Login

Actor

Registered User

Precondition

Valid Account Exists

Main Flow

1. Enter Email
2. Enter Password
3. Click Login
4. JWT Generated
5. Redirect Dashboard

Alternative Flow

* Invalid Password
* User Not Found

---

## UC-02 Create Customer

Actor

Sales Manager

Main Flow

1. Open Customer Module
2. Click Add Customer
3. Enter Details
4. Save
5. Customer Appears in Dashboard

---

## UC-03 Create Order

Actor

Sales Manager

Main Flow

1. Select Customer
2. Select Products
3. Calculate Total
4. Save Order
5. Inventory Updated

---

# 8. Business Rules

BR-01

Customer Email must be unique.

BR-02

Product Quantity cannot be negative.

BR-03

Orders must contain at least one product.

BR-04

Revenue is calculated only from completed orders.

BR-05

Payments must reference a valid order.

---

# 9. Validation Rules

Customer

* Name Required
* Email Required
* Email Unique

Product

* Name Required
* Price > 0
* Stock ≥ 0

Order

* Minimum one product
* Customer required

Payment

* Order required
* Amount > 0

---

# 10. Data Dictionary

### Customer

* customer_id
* first_name
* last_name
* email
* phone
* created_at

### Product

* product_id
* name
* category
* price
* stock

### Order

* order_id
* customer_id
* total_amount
* order_status
* order_date

### Payment

* payment_id
* order_id
* amount
* payment_status
* payment_date

---

# 11. Permission Matrix

| Module    | Admin | Sales | Finance | Owner |
| --------- | ----- | ----- | ------- | ----- |
| Dashboard | ✓     | ✓     | ✓       | ✓     |
| Customers | CRUD  | CRUD  | Read    | Read  |
| Products  | CRUD  | CRUD  | Read    | Read  |
| Orders    | CRUD  | CRUD  | Read    | Read  |
| Payments  | CRUD  | Read  | CRUD    | Read  |
| Reports   | ✓     | Read  | ✓       | ✓     |
| Users     | CRUD  | ✗     | ✗       | ✗     |

---

# 12. Non-Functional Requirements

### Performance

* Dashboard response < 3 seconds
* CRUD response < 2 seconds

### Security

* JWT Authentication
* Password Encryption
* Input Validation
* Role-Based Access Control

### Reliability

* Centralized Exception Handling
* Logging
* Data Integrity

### Maintainability

* Layered Architecture
* Modular Code
* Reusable Components

### Scalability

The application architecture shall support future migration to cloud deployment and microservices without major redesign.

---

# 13. Acceptance Criteria

Authentication

✓ Login succeeds with valid credentials.

✓ Invalid users receive appropriate errors.

Customer

✓ CRUD operations function correctly.

Orders

✓ Orders update inventory and revenue.

Dashboard

✓ KPIs reflect latest database records.

Reports

✓ CSV export generates successfully.

---

# 14. Dependencies

* React.js
* Spring Boot
* Spring Security
* MySQL
* Maven
* JWT
* Git
* Postman

---

# 15. Definition of Done

The project shall be considered complete when:

* All functional requirements are implemented.
* All acceptance criteria pass.
* Database schema is normalized.
* APIs are tested.
* Dashboard displays accurate KPIs.
* Documentation is complete.
* The application can be cloned and executed using the project setup guide.
