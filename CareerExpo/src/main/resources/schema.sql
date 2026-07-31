CREATE DATABASE IF NOT EXISTS careerexpo;

USE careerexpo;

-- ===========================
-- STUDENT TABLE
-- ===========================
CREATE TABLE students (

    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    college VARCHAR(100),
    department VARCHAR(100),
    graduation_year INT

);

-- ===========================
-- COMPANY TABLE
-- ===========================
CREATE TABLE companies (

    company_id INT PRIMARY KEY AUTO_INCREMENT,
    company_name VARCHAR(100) NOT NULL,
    hr_name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(15),
    location VARCHAR(100)

);

-- ===========================
-- JOB TABLE
-- ===========================
CREATE TABLE jobs (

    job_id INT PRIMARY KEY AUTO_INCREMENT,
    company_id INT NOT NULL,
    job_title VARCHAR(100),
    salary DOUBLE,
    location VARCHAR(100),
    eligibility VARCHAR(100),

    CONSTRAINT fk_company
        FOREIGN KEY (company_id)
        REFERENCES companies(company_id)
        ON DELETE CASCADE

);

-- ===========================
-- REGISTRATION TABLE
-- ===========================
CREATE TABLE registrations (

    registration_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    job_id INT NOT NULL,
    registration_date DATE,

    CONSTRAINT fk_student
        FOREIGN KEY (student_id)
        REFERENCES students(student_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_job
        FOREIGN KEY (job_id)
        REFERENCES jobs(job_id)
        ON DELETE CASCADE

);

-- ===========================
-- INTERVIEW TABLE
-- ===========================
CREATE TABLE interviews (

    interview_id INT PRIMARY KEY AUTO_INCREMENT,
    registration_id INT NOT NULL,
    interview_date DATE,
    interview_time VARCHAR(20),
    status VARCHAR(30),

    CONSTRAINT fk_registration
        FOREIGN KEY (registration_id)
        REFERENCES registrations(registration_id)
        ON DELETE CASCADE

);

CREATE TABLE users (

    user_id INT AUTO_INCREMENT PRIMARY KEY,

    username VARCHAR(50) NOT NULL UNIQUE,

    password VARCHAR(255) NOT NULL,

    role ENUM('ADMIN','STUDENT','COMPANY') NOT NULL

);

INSERT INTO users(username,password,role)
VALUES
('admin','admin123','ADMIN'),
('student','student123','STUDENT'),
('company','company123','COMPANY');
