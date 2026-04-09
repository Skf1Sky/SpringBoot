-- Create database
-- CREATE DATABASE employee_db;
-- USE employee_db;

-- Create department table
CREATE TABLE department (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- Create employee table
CREATE TABLE employee (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    dob DATE,
    gender VARCHAR(50),
    salary DOUBLE,
    phone VARCHAR(20),
    department_id BIGINT,
    FOREIGN KEY (department_id) REFERENCES department(id)
);

-- Insert sample data
INSERT INTO department (name) VALUES ('HR'), ('IT'), ('Sales');
INSERT INTO employee (name, dob, gender, salary, phone, department_id) VALUES 
('Nguyễn Văn A', '1990-01-01', 'Nam', 1000, '0987654321', 2),
('Trần Thị B', '1995-05-15', 'Nữ', 1200, '0123456789', 1);
