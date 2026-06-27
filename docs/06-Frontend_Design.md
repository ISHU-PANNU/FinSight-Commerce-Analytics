# Frontend Design Specification

# FinSight Commerce Analytics

**Frontend Framework:** React.js

**UI Library:** Tailwind CSS

---

# 1. Purpose

This document defines the frontend architecture, user interface structure, navigation flow, reusable components, responsive behavior, and interaction patterns for FinSight Commerce Analytics.

The objective is to build a scalable, reusable, and maintainable frontend that communicates with the backend exclusively through REST APIs.

---

# 2. Design Principles

The frontend shall follow these principles:

* Component-based architecture
* Reusable UI components
* Responsive design
* Accessibility-first approach
* Consistent design system
* Minimal and clean interface

---

# 3. Application Layout

```
+-----------------------------------------------------------+
| Navbar                                                    |
+-----------+-----------------------------------------------+
| Sidebar   |                                               |
|           |                                               |
|           |               Main Content                    |
|           |                                               |
|           |                                               |
+-----------+-----------------------------------------------+
| Footer                                            |
+---------------------------------------------------+
```

---

# 4. Navigation Structure

```
Login

↓

Dashboard

├── Customers
├── Products
├── Orders
├── Payments
├── Reports
├── Profile
└── Settings
```

---

# 5. Pages

## Login

Purpose

Authenticate users.

Components

* Login Form
* Email Field
* Password Field
* Login Button

API

POST /auth/login

---

## Dashboard

Purpose

Display business KPIs.

Widgets

* Revenue Card
* Orders Card
* Customers Card
* Products Card

Charts

* Monthly Revenue
* Orders Trend
* Top Products
* Revenue by Category

API

GET /dashboard/overview

---

## Customers

Components

* Customer Table
* Search Bar
* Add Button
* Edit Modal
* Delete Confirmation

API

GET /customers

POST /customers

PUT /customers/{id}

DELETE /customers/{id}

---

## Products

Components

* Product Table
* Category Filter
* Product Form

---

## Orders

Components

* Orders Table
* Status Badge
* Order Details
* Create Order Form

---

## Payments

Components

* Payment Table
* Status Filter
* Payment History

---

## Reports

Components

* Report Cards
* Download CSV Button

---

## Profile

Components

* User Information
* Change Password
* Logout

---

# 6. Component Library

## Layout Components

* Navbar
* Sidebar
* Footer
* Page Header

---

## Data Components

* Data Table
* Cards
* Charts
* Statistic Cards

---

## Form Components

* Text Input
* Select
* Button
* Search
* Date Picker

---

## Feedback Components

* Toast Notification
* Loading Spinner
* Success Alert
* Error Alert
* Confirmation Modal

---

# 7. State Management

Global State

* Logged-in User
* JWT Token
* User Role

Local State

* Forms
* Search
* Filters
* Pagination
* Modal Visibility

---

# 8. API Communication

The frontend communicates with the backend using Axios.

```
React Component

↓

API Service

↓

REST API

↓

Spring Boot

↓

JSON Response

↓

React State

↓

UI Update
```

---

# 9. Authentication Flow

```
Login Page

↓

POST /auth/login

↓

JWT Token

↓

Store Token

↓

Protected Routes

↓

Dashboard
```

---

# 10. Protected Routes

Authentication required for:

* Dashboard
* Customers
* Products
* Orders
* Payments
* Reports
* Settings

Unauthenticated users are redirected to Login.

---

# 11. Error Handling

Common errors:

* Invalid Login
* Network Error
* Validation Error
* Unauthorized Access
* Resource Not Found

All errors display user-friendly messages.

---

# 12. Loading States

Every API request shall display:

* Skeleton Loader
* Spinner
* Disabled Buttons

until the request completes.

---

# 13. Empty States

Examples:

No Customers Found

No Orders Available

No Products Added

No Reports Generated

---

# 14. Responsive Design

Desktop

≥1200px

Laptop

992px–1199px

Tablet

768px–991px

Mobile

<768px

Primary optimization target: Desktop.

---

# 15. Accessibility

* Keyboard navigation
* Proper labels
* Sufficient color contrast
* Focus indicators
* Semantic HTML

---

# 16. Folder Structure

```
src/

components/

pages/

layouts/

hooks/

services/

context/

assets/

utils/

constants/

routes/
```

---

# 17. Definition of Done

The frontend is considered complete when:

* All pages are implemented.
* Navigation works correctly.
* Protected routes are enforced.
* API integration is complete.
* Responsive layout is verified.
* Loading, empty, and error states are implemented.
* Components are reusable and documented.
