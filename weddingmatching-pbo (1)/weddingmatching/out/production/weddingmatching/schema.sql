-- ============================================================
-- Wedding Matching - Database Schema
-- Struktur tabel disesuaikan dengan class model Java yang ada
-- di package com.weddingmatching.model
-- ============================================================

CREATE DATABASE IF NOT EXISTS wedding_matching;
USE wedding_matching;

-- Sesuai class User.java
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100)
);

-- Sesuai class WeddingPlan.java
CREATE TABLE wedding_plans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    couple_names VARCHAR(150),
    location VARCHAR(150),
    concept VARCHAR(100),
    wedding_date DATE,
    guest_count INT DEFAULT 0,
    total_budget DOUBLE DEFAULT 0,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Sesuai class Vendor.java (kategori disimpan sebagai nama enum VendorCategory, contoh: 'VENUE', 'CATERING')
CREATE TABLE vendors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    wedding_plan_id INT NOT NULL,
    name VARCHAR(150) NOT NULL,
    category VARCHAR(30) NOT NULL,
    price DOUBLE NOT NULL DEFAULT 0,
    description TEXT,
    contact VARCHAR(100),
    selected BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (wedding_plan_id) REFERENCES wedding_plans(id) ON DELETE CASCADE
);

-- Sesuai class ChecklistItem.java (status disimpan sebagai nama enum TaskStatus: 'PENDING'/'COMPLETED')
CREATE TABLE checklist_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    wedding_plan_id INT NOT NULL,
    title VARCHAR(200) NOT NULL,
    category VARCHAR(30),
    due_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    FOREIGN KEY (wedding_plan_id) REFERENCES wedding_plans(id) ON DELETE CASCADE
);

-- Sesuai class TimelineEvent.java
CREATE TABLE timeline_events (
    id INT AUTO_INCREMENT PRIMARY KEY,
    wedding_plan_id INT NOT NULL,
    title VARCHAR(200) NOT NULL,
    event_date DATE,
    category VARCHAR(30),
    description TEXT,
    FOREIGN KEY (wedding_plan_id) REFERENCES wedding_plans(id) ON DELETE CASCADE
);

-- Sesuai interface Expense.java: satu tabel untuk dua implementasi (VendorExpense & ManualExpense)
-- dibedakan lewat kolom 'type'. Kalau type = 'VENDOR', vendor_id wajib diisi.
CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    wedding_plan_id INT NOT NULL,
    type ENUM('VENDOR', 'MANUAL') NOT NULL,
    vendor_id INT NULL,
    description VARCHAR(200),
    amount DOUBLE NOT NULL DEFAULT 0,
    category VARCHAR(30),
    expense_date DATE,
    FOREIGN KEY (wedding_plan_id) REFERENCES wedding_plans(id) ON DELETE CASCADE,
    FOREIGN KEY (vendor_id) REFERENCES vendors(id) ON DELETE SET NULL
);
