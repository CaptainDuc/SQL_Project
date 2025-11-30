CREATE DATABASE IF NOT EXISTS hospital;
USE hospital;

-- ===========================
-- 1. PATIENTS
-- ===========================
CREATE TABLE patients (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(30),
    last_name VARCHAR(30),
    dob DATE,
    phone VARCHAR(20),
    address VARCHAR(100)
);

-- ===========================
-- 2. DOCTORS
-- ===========================
CREATE TABLE doctors (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(30),
    last_name VARCHAR(30),
    specialty VARCHAR(50),
    phone VARCHAR(20)
);

-- ===========================
-- 3. DEPARTMENTS
-- ===========================
CREATE TABLE departments (
    department_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    location VARCHAR(100)
);

-- ===========================
-- 4. ROOM TYPES
-- ===========================
CREATE TABLE room_types (
    room_type_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    description VARCHAR(100)
);

-- ===========================
-- 5. ROOMS
-- ===========================
CREATE TABLE rooms (
    room_id INT PRIMARY KEY AUTO_INCREMENT,
    room_type_id INT,
    room_number VARCHAR(10),
    status VARCHAR(20),
    FOREIGN KEY (room_type_id) REFERENCES room_types(room_type_id)
);

-- ===========================
-- 6. STAFF
-- ===========================
CREATE TABLE staff (
    staff_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    role VARCHAR(50),
    phone VARCHAR(20)
);

-- ===========================
-- 7. APPOINTMENTS
-- ===========================
CREATE TABLE appointments (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    date DATE,
    time TIME,
    status VARCHAR(20),

    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);

-- ===========================
-- 8. MEDICINE
-- ===========================
CREATE TABLE medicine (
    medicine_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    type VARCHAR(30),
    stock INT
);

-- ===========================
-- 9. PRESCRIPTIONS
-- ===========================
CREATE TABLE prescription (
    prescription_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    medicine_id INT NOT NULL,
    dosage VARCHAR(50),
    date DATE,

    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (medicine_id) REFERENCES medicine(medicine_id)
);

-- ===========================
-- 10. BILLING
-- ===========================
CREATE TABLE billing (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    amount DOUBLE,
    status VARCHAR(20),
    date DATE,

    FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
);

-- ===========================
-- 11. MEDICAL RECORDS
-- ===========================
CREATE TABLE medical_record (
    record_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    diagnosis TEXT,
    treatment TEXT,
    date DATE,

    FOREIGN KEY (patient_id) REFERENCES patients(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id)
);

-- ===========================
-- 12. ROOM ASSIGNMENTS
-- ===========================
CREATE TABLE room_assignments (
    assignment_id INT PRIMARY KEY AUTO_INCREMENT,
    room_id INT NOT NULL,
    patient_id INT NOT NULL,
    start_date DATE,
    end_date DATE,

    FOREIGN KEY (room_id) REFERENCES rooms(room_id),
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
);
