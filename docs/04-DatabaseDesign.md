# Database Design Document

**Document Type:** Database Design

**Database:** MySQL

**Normalization Level:** Third Normal Form (3NF)

---

# 1. Purpose

This document defines the relational database schema, entity relationships, constraints, indexing strategy, and normalization decisions for FinSight Commerce Analytics.

The database is designed to support transactional operations while enabling efficient business analytics.

---

# 2. Design Goals

* Maintain data integrity.
* Eliminate redundancy using normalization.
* Support efficient CRUD operations.
* Optimize analytical queries.
* Enforce referential integrity.
* Support future scalability.

---

# 3. Database Overview

The application consists of the following core entities:

* Users
* Roles
* Customers
* Categories
* Products
* Orders
* Order Items
* Payments

---

# 4. Entity Relationship Overview

```text
Roles
   │
   │ 1:N
   ▼
Users

Customers
      │
      │1:N
      ▼
Orders
      │
      │1:N
      ▼
OrderItems
      ▲
      │N:1
Products
      ▲
      │N:1
Categories

Orders
      │1:1
      ▼
Payments
```

---

# 5. Table Specifications

## Roles

| Column    | Type        | Constraints |
| --------- | ----------- | ----------- |
| role_id   | BIGINT      | Primary Key |
| role_name | VARCHAR(50) | Unique      |

---

## Users

| Column     | Type         | Constraints               |
| ---------- | ------------ | ------------------------- |
| user_id    | BIGINT       | Primary Key               |
| name       | VARCHAR(100) | Not Null                  |
| email      | VARCHAR(100) | Unique                    |
| password   | VARCHAR(255) | Encrypted                 |
| role_id    | BIGINT       | Foreign Key               |
| created_at | TIMESTAMP    | Default Current Timestamp |

---

## Customers

| Column      | Type         | Constraints |
| ----------- | ------------ | ----------- |
| customer_id | BIGINT       | Primary Key |
| first_name  | VARCHAR(100) | Not Null    |
| last_name   | VARCHAR(100) |             |
| email       | VARCHAR(100) | Unique      |
| phone       | VARCHAR(20)  |             |
| city        | VARCHAR(100) |             |
| created_at  | TIMESTAMP    |             |

---

## Categories

| Column        | Type         | Constraints |
| ------------- | ------------ | ----------- |
| category_id   | BIGINT       | Primary Key |
| category_name | VARCHAR(100) | Unique      |

---

## Products

| Column         | Type          | Constraints |
| -------------- | ------------- | ----------- |
| product_id     | BIGINT        | Primary Key |
| category_id    | BIGINT        | Foreign Key |
| product_name   | VARCHAR(150)  |             |
| price          | DECIMAL(10,2) | >0          |
| stock_quantity | INT           | >=0         |
| created_at     | TIMESTAMP     |             |

---

## Orders

| Column       | Type          | Constraints                   |
| ------------ | ------------- | ----------------------------- |
| order_id     | BIGINT        | Primary Key                   |
| customer_id  | BIGINT        | Foreign Key                   |
| total_amount | DECIMAL(12,2) |                               |
| order_status | ENUM          | Pending, Completed, Cancelled |
| order_date   | DATETIME      |                               |

---

## Order Items

| Column        | Type          | Constraints |
| ------------- | ------------- | ----------- |
| order_item_id | BIGINT        | Primary Key |
| order_id      | BIGINT        | Foreign Key |
| product_id    | BIGINT        | Foreign Key |
| quantity      | INT           | >0          |
| unit_price    | DECIMAL(10,2) |             |

---

## Payments

| Column         | Type          | Constraints                  |
| -------------- | ------------- | ---------------------------- |
| payment_id     | BIGINT        | Primary Key                  |
| order_id       | BIGINT        | Foreign Key (Unique)         |
| amount         | DECIMAL(12,2) |                              |
| payment_method | ENUM          | Card, UPI, Net Banking, Cash |
| payment_status | ENUM          | Success, Pending, Failed     |
| payment_date   | DATETIME      |                              |

---

# 6. Relationships

| Parent     | Child       | Relationship |
| ---------- | ----------- | ------------ |
| Roles      | Users       | 1 : N        |
| Customers  | Orders      | 1 : N        |
| Categories | Products    | 1 : N        |
| Orders     | Order Items | 1 : N        |
| Products   | Order Items | 1 : N        |
| Orders     | Payments    | 1 : 1        |

---

# 7. Primary Keys

* role_id
* user_id
* customer_id
* category_id
* product_id
* order_id
* order_item_id
* payment_id

---

# 8. Foreign Keys

* Users.role_id → Roles.role_id
* Products.category_id → Categories.category_id
* Orders.customer_id → Customers.customer_id
* OrderItems.order_id → Orders.order_id
* OrderItems.product_id → Products.product_id
* Payments.order_id → Orders.order_id

---

# 9. Normalization

The database is normalized to **Third Normal Form (3NF)**.

### First Normal Form (1NF)

* Atomic values only.
* No repeating groups.

### Second Normal Form (2NF)

* All non-key attributes depend on the full primary key.

### Third Normal Form (3NF)

* No transitive dependencies.
* Business entities are separated into independent tables.

---

# 10. Indexing Strategy

Indexes will be created on:

* Users.email
* Customers.email
* Orders.customer_id
* Orders.order_date
* Products.category_id
* Payments.order_id

Purpose:

* Faster authentication.
* Faster customer search.
* Improved dashboard queries.
* Efficient joins.

---

# 11. Data Integrity Rules

* Customer email must be unique.
* Product stock cannot be negative.
* Orders require a valid customer.
* Payments require a valid order.
* Products require a valid category.

---

# 12. Sample Analytical Queries

The database supports business analytics such as:

* Monthly Revenue
* Revenue by Product Category
* Top Selling Products
* Customer Purchase History
* Payment Success Rate
* Monthly Order Volume
* Average Order Value

---

# 13. Future Database Enhancements

The schema is designed to support future additions including:

* Coupons
* Suppliers
* Inventory Warehouses
* Returns & Refunds
* Audit Logs
* Notifications
* Multi-store Support

These features are outside the scope of Version 1.0.

---

# 14. Definition of Done

The database design is considered complete when:

* All entities are defined.
* Relationships are implemented.
* Primary and foreign keys are enforced.
* Constraints and indexes are created.
* Schema satisfies Third Normal Form.
* Database supports all functional requirements defined in the SRS.
![alt text](image.png)