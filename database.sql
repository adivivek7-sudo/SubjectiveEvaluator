CREATE DATABASE subjective_evaluator;

USE subjective_evaluator;

CREATE TABLE questions(
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT,
    answer TEXT
);

CREATE TABLE students(
    student_id VARCHAR(20) PRIMARY KEY
);

CREATE TABLE results(
    student_id VARCHAR(20),
    marks INT
);

INSERT INTO students VALUES
('001'),
('002'),
('003');
