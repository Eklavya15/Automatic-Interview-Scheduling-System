-- MySQL schema for Interview Scheduler (updated)
CREATE DATABASE IF NOT EXISTS interview_scheduler;
USE interview_scheduler;

CREATE TABLE interviewer (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

CREATE TABLE interviewer_availability (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  interviewer_id BIGINT,
  day_of_week TINYINT,
  start_time TIME,
  end_time TIME,
  slot_duration_minutes INT,
  max_interviews_per_week INT,
  active BOOLEAN DEFAULT TRUE
) ENGINE=InnoDB;

CREATE TABLE slot (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  interviewerId BIGINT,
  availabilityId BIGINT,
  slotDate DATE,
  startTime TIME,
  endTime TIME,
  capacity INT,
  bookedCount INT DEFAULT 0,
  status ENUM('OPEN','FULL','CANCELLED') DEFAULT 'OPEN',
  version BIGINT DEFAULT 0,
  UNIQUE KEY unique_slot (interviewerId, slotDate, startTime)
) ENGINE=InnoDB;

CREATE TABLE candidate (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE booking (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  slot_id BIGINT,
  candidate_id BIGINT,
  status ENUM('CONFIRMED','CANCELLED') DEFAULT 'CONFIRMED'
) ENGINE=InnoDB;

CREATE TABLE interviewer_weekly_counter (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  interviewerId BIGINT,
  weekStartDate DATE,
  bookedCount INT DEFAULT 0,
  UNIQUE KEY uq_counter (interviewerId, weekStartDate)
) ENGINE=InnoDB;
