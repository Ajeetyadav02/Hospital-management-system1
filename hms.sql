-- hospital database schema (simple)
CREATE DATABASE IF NOT EXISTS hospital;
USE hospital;
CREATE TABLE IF NOT EXISTS patients (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  age INT,
  gender VARCHAR(20),
  address VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO patients (name, age, gender, address) VALUES
  ('Ravi Kumar', 30, 'Male', 'Etah'),
  ('Sita Devi', 25, 'Female', 'Mathura'),
  ('Aman Singh', 40, 'Male', 'Agra');
