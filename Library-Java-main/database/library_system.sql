CREATE DATABASE IF NOT EXISTS library_system;
USE library_system;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'PETUGAS') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_code VARCHAR(20) NOT NULL UNIQUE,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    publisher VARCHAR(100) NOT NULL,
    publish_year INT NOT NULL,
    category VARCHAR(50) NOT NULL,
    rack_location VARCHAR(30) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    status ENUM('TERSEDIA', 'HABIS') NOT NULL DEFAULT 'TERSEDIA',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS members (
    id INT AUTO_INCREMENT PRIMARY KEY,
    member_code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    phone VARCHAR(20) NOT NULL,
    register_date DATE NOT NULL,
    status ENUM('AKTIF', 'NONAKTIF') NOT NULL DEFAULT 'AKTIF',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS loans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    loan_code VARCHAR(25) NOT NULL UNIQUE,
    member_id INT NOT NULL,
    book_id INT NOT NULL,
    user_id INT NOT NULL,
    loan_date DATE NOT NULL,
    due_date DATE NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    status ENUM('DIPINJAM', 'DIKEMBALIKAN') NOT NULL DEFAULT 'DIPINJAM',
    FOREIGN KEY (member_id) REFERENCES members(id),
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS returns (
    id INT AUTO_INCREMENT PRIMARY KEY,
    return_code VARCHAR(25) NOT NULL UNIQUE,
    loan_id INT NOT NULL UNIQUE,
    return_date DATE NOT NULL,
    late_days INT NOT NULL DEFAULT 0,
    fine_per_day DECIMAL(10,2) NOT NULL DEFAULT 2000,
    total_fine DECIMAL(10,2) NOT NULL DEFAULT 0,
    notes VARCHAR(200),
    FOREIGN KEY (loan_id) REFERENCES loans(id)
);

INSERT INTO users (full_name, username, password, role)
SELECT 'Administrator', 'admin', 'admin123', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO users (full_name, username, password, role)
SELECT 'Petugas Perpustakaan', 'petugas', 'petugas123', 'PETUGAS'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'petugas');

INSERT INTO books (book_code, title, author, publisher, publish_year, category, rack_location, stock, status)
SELECT 'BK001', 'Pemrograman Java Dasar', 'Andi Setiawan', 'Informatika', 2023, 'Teknologi', 'R1-A', 5, 'TERSEDIA'
WHERE NOT EXISTS (SELECT 1 FROM books WHERE book_code = 'BK001');

INSERT INTO members (member_code, name, address, phone, register_date, status)
SELECT 'AG001', 'Budi Santoso', 'Jl. Melati No. 10', '081234567890', CURDATE(), 'AKTIF'
WHERE NOT EXISTS (SELECT 1 FROM members WHERE member_code = 'AG001');
