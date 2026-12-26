CREATE DATABASE IF NOT EXISTS smart_parking;
USE smart_parking;

CREATE TABLE IF NOT EXISTS parking_slots (
    id INT AUTO_INCREMENT PRIMARY KEY,
    slot_number VARCHAR(20) NOT NULL UNIQUE,
    location VARCHAR(100) NOT NULL,
    status ENUM('AVAILABLE','OCCUPIED') NOT NULL DEFAULT 'AVAILABLE'
);

CREATE TABLE IF NOT EXISTS bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    slot_id INT NOT NULL,
    customer_name VARCHAR(80) NOT NULL,
    vehicle_number VARCHAR(20) NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    status ENUM('BOOKED','CANCELLED') NOT NULL DEFAULT 'BOOKED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_booking_slot FOREIGN KEY (slot_id) REFERENCES parking_slots(id)
);

INSERT IGNORE INTO parking_slots(slot_number,location,status) VALUES
('A-01','Ground Floor','AVAILABLE'),
('A-02','Ground Floor','AVAILABLE'),
('A-03','Ground Floor','AVAILABLE'),
('B-01','First Floor','AVAILABLE'),
('B-02','First Floor','AVAILABLE'),
('B-03','First Floor','AVAILABLE');
