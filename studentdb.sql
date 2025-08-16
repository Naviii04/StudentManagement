DROP TABLE IF EXISTS students;
CREATE TABLE students (
  roll_no INT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  department VARCHAR(50),
  email VARCHAR(100),
  phone VARCHAR(20)
);

INSERT INTO students (roll_no, name, department, email, phone) VALUES
(1, 'Vaishnavi P', 'Computer Science', 'vaishnavi@example.com', '9876543210'),
(2, 'Arjun R', 'Mechanical', 'arjun@example.com', '9876543211');

