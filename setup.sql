-- Tạo database
CREATE DATABASE studentdb;
USE studentdb;

-- Student
CREATE TABLE Student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

-- Role
CREATE TABLE Role (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE
);

-- student_role
CREATE TABLE student_role (
    student_id INT,
    role_id INT,
    PRIMARY KEY (student_id, role_id),
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES Role(role_id) ON DELETE CASCADE
);

-- Category
CREATE TABLE Category (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- Course
CREATE TABLE Course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    image VARCHAR(255),
    credits INT NOT NULL,
    lecturer VARCHAR(100),
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES Category(id) ON DELETE SET NULL
);

-- Enrollment
CREATE TABLE Enrollment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enroll_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES Course(id) ON DELETE CASCADE,
    UNIQUE (student_id, course_id)
);

-- Insert Role
INSERT INTO Role (name) VALUES ('ADMIN'), ('STUDENT');

-- Insert Category
INSERT INTO Category (name) VALUES
('Cong nghe thong tin'),
('Kinh te'),
('Ngoai ngu');

-- Insert Course
INSERT INTO Course (name, image, credits, lecturer, category_id) VALUES
('Python co ban', 'https://images.unsplash.com/photo-1515879218367-8466d910aaa4', 3, 'Nguyen Van F', 1),
('Data Science', 'https://images.unsplash.com/photo-1551288049-bebda4e38f71', 3, 'Tran Thi G', 1),
('Quan tri kinh doanh', 'https://images.unsplash.com/photo-1556745757-8d76bdb6984b', 2, 'Le Van H', 2),
('Tieng Anh thuong mai', 'https://images.unsplash.com/photo-1523240795612-9a054b0db644', 2, 'Pham Thi I', 3),
('Lap trinh Mobile', 'https://images.unsplash.com/photo-1519389950473-47ba0277781c', 3, 'Hoang Van K', 1);

-- Insert Student
INSERT INTO Student (username, password, email) VALUES
('admin', '$2a$12$xCcR5HlzztnlX8d1Ndy/kOdwolOuM.Pj74/OqrQsN8lzUlf1hZPxS', 'admin@gmail.com'),
('student', '$2a$12$1hbTFtDRt0r/wYolR8mu3OcnoFnDzPMyTL.BHIhMIAFCesmWqWWi6', 'student@gmail.com');

-- Gán role
INSERT INTO student_role VALUES (1, 1); -- admin
INSERT INTO student_role VALUES (2, 2); -- student
