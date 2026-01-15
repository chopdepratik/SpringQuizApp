-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS quizapp;

-- Use the database
USE quizapp;

-- Create quiz_question table
CREATE TABLE IF NOT EXISTS quiz_question (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question VARCHAR(255) NOT NULL,
    option_a VARCHAR(100) NOT NULL,
    option_b VARCHAR(100) NOT NULL,
    option_c VARCHAR(100) NOT NULL,
    option_d VARCHAR(100) NOT NULL,
    correct_option CHAR(1) NOT NULL CHECK (correct_option IN ('A','B','C','D'))
);
