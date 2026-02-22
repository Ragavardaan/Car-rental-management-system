CREATE DATABASE car_rental;

USE car_rental;

CREATE TABLE cars (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(50),
    name VARCHAR(50),
    rent_per_day DOUBLE
    
);
ALTER TABLE cars ADD status ENUM('available', 'rented') DEFAULT 'available';

CREATE TABLE rentals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_name VARCHAR(50),
    car_name VARCHAR(50),
    car_type VARCHAR(50),
    days INT,
    total_amount DOUBLE
);

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    address VARCHAR(255),
    contact_number VARCHAR(15),
    license_id VARCHAR(50),
    aadhar_id VARCHAR(50),
    username VARCHAR(50),
    password VARCHAR(50)
);

