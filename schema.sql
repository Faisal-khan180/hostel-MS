-- Hostel Management System Database Schema
CREATE DATABASE IF NOT EXISTS hostel_management;
USE hostel_management;

CREATE TABLE students (
    student_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(100),
    contact VARCHAR(15),
    address TEXT,
    id_proof VARCHAR(50),
    room_number VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE rooms (
    room_number VARCHAR(10) PRIMARY KEY,
    room_type ENUM('Single','Double','Triple') NOT NULL,
    capacity INT NOT NULL,
    occupied INT DEFAULT 0,
    floor INT NOT NULL,
    status ENUM('Available','Full','Maintenance') DEFAULT 'Available'
);

CREATE TABLE checkin_checkout (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20),
    room_number VARCHAR(10),
    check_in_date DATE,
    check_out_date DATE,
    status ENUM('Checked In','Checked Out') DEFAULT 'Checked In',
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (room_number) REFERENCES rooms(room_number)
);

CREATE TABLE fees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20),
    fee_type ENUM('Hostel','Mess','Late Fee') NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    due_date DATE,
    paid_date DATE,
    status ENUM('Paid','Unpaid','Overdue') DEFAULT 'Unpaid',
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

CREATE TABLE visitors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    visitor_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    student_id VARCHAR(20),
    visit_date DATE,
    entry_time TIME,
    exit_time TIME,
    purpose VARCHAR(200),
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

CREATE TABLE mess (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20),
    plan_type ENUM('Veg','Non-Veg','Special') NOT NULL,
    month VARCHAR(20),
    charges DECIMAL(10,2),
    status ENUM('Active','Inactive') DEFAULT 'Active',
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

CREATE TABLE complaints (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20),
    category ENUM('Electricity','Water','Maintenance','Cleaning','Other') NOT NULL,
    description TEXT,
    status ENUM('Pending','In Progress','Resolved') DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    resolved_at TIMESTAMP NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

CREATE TABLE admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

INSERT INTO admin (username, password) VALUES ('admin', 'admin123');
