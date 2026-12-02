CREATE DATABASE NormalizedDB;
USE NormalizedDB;

CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES Department(dept_id)
);

INSERT INTO Department VALUES
(10, 'Computer Science'),
(20, 'Information Technology');

INSERT INTO Student VALUES
(1, 'Arun', 10),
(2, 'Priya', 20),
(3, 'Vasu', 10);

SELECT s.student_id, s.student_name, d.dept_name
FROM Student s
JOIN Department d
ON s.dept_id = d.dept_id;

CREATE TABLE InstructorCourse (
    instructor VARCHAR(50) PRIMARY KEY,
    course VARCHAR(50)
);

CREATE TABLE StudentInstructor (
    student VARCHAR(50),
    instructor VARCHAR(50),
    PRIMARY KEY (student, instructor),
    FOREIGN KEY (instructor) REFERENCES InstructorCourse(instructor)
);

INSERT INTO InstructorCourse VALUES
('Dr. Kumar', 'DBMS'),
('Dr. Ravi', 'Java');

INSERT INTO StudentInstructor VALUES
('Arun', 'Dr. Kumar'),
('Priya', 'Dr. Ravi'),
('Vasu', 'Dr. Kumar');

SELECT si.student, ic.instructor, ic.course
FROM StudentInstructor si
JOIN InstructorCourse ic
ON si.instructor = ic.instructor;
