CREATE DATABASE ComDB;
USE ComDB;

CREATE TABLE Department (
    d_id INT PRIMARY KEY,
    d_name VARCHAR(50)
);

CREATE TABLE Employee (
    e_id INT PRIMARY KEY,
    e_name VARCHAR(50),
    emp_salary INT,
    d_id INT,
    FOREIGN KEY (d_id) REFERENCES Department(d_id)
);

CREATE TABLE Project (
    p_id INT PRIMARY KEY,
    p_name VARCHAR(50),
    e_id INT,
    FOREIGN KEY (e_id) REFERENCES Employee(e_id)
);

INSERT INTO Department VALUES
(101, 'IT'),
(102, 'Finance'),
(103, 'HR');

INSERT INTO Employee VALUES
(1, 'Arun', 60000, 102),
(2, 'Priya', 86000, 102),
(3, 'Vasu', 20000, 101),
(4, 'Pooja', 50000, 101);

INSERT INTO Project VALUES
(1, 'AI Project', 1),
(2, 'Web Development', 2),
(3, 'Data Analysis', 3),
(4, 'Cloud Project', 4);

SELECT e.e_id, e.e_name, e.emp_salary, d.d_name
FROM Employee e
INNER JOIN Department d ON e.d_id = d.d_id;

SELECT e.e_id, e.e_name, e.emp_salary, d.d_name
FROM Employee e
LEFT JOIN Department d ON e.d_id = d.d_id;

SELECT e.e_id, e.e_name, e.emp_salary, d.d_name
FROM Employee e
RIGHT JOIN Department d ON e.d_id = d.d_id;

SELECT e.e_id, e.e_name, e.emp_salary, d.d_name
FROM Employee e
LEFT JOIN Department d ON e.d_id = d.d_id
UNION
SELECT e.e_id, e.e_name, e.emp_salary, d.d_name
FROM Employee e
RIGHT JOIN Department d ON e.d_id = d.d_id;

SELECT e.e_name, d.d_name, p.p_name
FROM Employee e
INNER JOIN Department d ON e.d_id = d.d_id
INNER JOIN Project p ON e.e_id = p.e_id;

SELECT e.e_name, d.d_name, p.p_name
FROM Employee e
LEFT JOIN Department d ON e.d_id = d.d_id
LEFT JOIN Project p ON e.e_id = p.e_id;

SELECT e.e_name, d.d_name
FROM Employee e
CROSS JOIN Department d;

SELECT e1.e_name AS employee, e2.e_name AS colleague
FROM Employee e1
JOIN Employee e2 ON e1.d_id = e2.d_id
WHERE e1.e_id <> e2.e_id;

SELECT e.e_name, d.d_name
FROM Employee e
JOIN Department d ON e.d_id = d.d_id
WHERE e.emp_salary > 50000;

SELECT d.d_name, COUNT(e.e_id) AS employee_count
FROM Department d
LEFT JOIN Employee e ON d.d_id = e.d_id
GROUP BY d.d_id, d.d_name;

SELECT d.d_name, AVG(e.emp_salary) AS average_salary
FROM Department d
JOIN Employee e ON d.d_id = e.d_id
GROUP BY d.d_id, d.d_name;

SELECT d.d_name
FROM Department d
LEFT JOIN Employee e ON d.d_id = e.d_id
WHERE e.e_id IS NULL;

SELECT e.e_name
FROM Employee e
LEFT JOIN Department d ON e.d_id = d.d_id
WHERE d.d_id IS NULL;

SELECT e.e_name, d.d_name
FROM Employee e
JOIN Department d USING (d_id);
