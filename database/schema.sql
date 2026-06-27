-- ===================================================
-- FinSight Commerce Analytics
-- Database Schema
-- ===================================================

CREATE DATABASE IF NOT EXISTS finsight;

USE finsight;

-- ==========================================
-- Roles
-- ==========================================

CREATE TABLE roles (
    role_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

-- ==========================================
-- Users
-- ==========================================

CREATE TABLE users (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_role
    FOREIGN KEY(role_id)
    REFERENCES roles(role_id)
);

-- ==========================================
-- Customers
-- ==========================================

CREATE TABLE customers (
    customer_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    city VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ==========================================
-- Categories
-- ==========================================

CREATE TABLE categories (
    category_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100) NOT NULL UNIQUE
);

-- ==========================================
-- Products
-- ==========================================

CREATE TABLE products (
    product_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    category_id BIGINT NOT NULL,

    product_name VARCHAR(150) NOT NULL,

    price DECIMAL(10,2) NOT NULL,

    stock_quantity INT NOT NULL DEFAULT 0,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_product_category
    FOREIGN KEY(category_id)
    REFERENCES categories(category_id)
);

-- ==========================================
-- Orders
-- ==========================================

CREATE TABLE orders (

    order_id BIGINT PRIMARY KEY AUTO_INCREMENT,

    customer_id BIGINT NOT NULL,

    total_amount DECIMAL(12,2) NOT NULL,

    order_status ENUM(
        'PENDING',
        'COMPLETED',
        'CANCELLED'
    ) DEFAULT 'PENDING',

    order_date DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_order_customer
    FOREIGN KEY(customer_id)
    REFERENCES customers(customer_id)

);

-- ==========================================
-- Order Items
-- ==========================================

CREATE TABLE order_items (

    order_item_id BIGINT PRIMARY KEY AUTO_INCREMENT,

    order_id BIGINT NOT NULL,

    product_id BIGINT NOT NULL,

    quantity INT NOT NULL,

    unit_price DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_item_order
    FOREIGN KEY(order_id)
    REFERENCES orders(order_id),

    CONSTRAINT fk_item_product
    FOREIGN KEY(product_id)
    REFERENCES products(product_id)

);

-- ==========================================
-- Payments
-- ==========================================

CREATE TABLE payments (

    payment_id BIGINT PRIMARY KEY AUTO_INCREMENT,

    order_id BIGINT UNIQUE,

    amount DECIMAL(12,2) NOT NULL,

    payment_method ENUM(
        'CARD',
        'UPI',
        'NET_BANKING',
        'COD'
    ),

    payment_status ENUM(
        'SUCCESS',
        'FAILED',
        'PENDING'
    ),

    payment_date DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_payment_order
    FOREIGN KEY(order_id)
    REFERENCES orders(order_id)

);

-- ==========================================
-- Indexes
-- ==========================================

CREATE INDEX idx_customer_email
ON customers(email);

CREATE INDEX idx_product_category
ON products(category_id);

CREATE INDEX idx_order_customer
ON orders(customer_id);

CREATE INDEX idx_order_date
ON orders(order_date);

CREATE INDEX idx_payment_order
ON payments(order_id);