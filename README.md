# Interview Scheduler System

## Overview
The **Interview Scheduler System** is a backend application built using **Spring Boot** that automates interview scheduling and management. It provides RESTful APIs to create, manage, and persist interview-related data, helping organizations streamline interview coordination between candidates and interviewers.

This project is implemented as a **backend service** and can be integrated with any frontend (web/mobile) or external HR systems.

---

## Tech Stack

### Backend
- Java 17  
- Spring Boot 3.1.5  
- Spring Web (REST APIs)  
- Spring Data JPA  

### Database
- MySQL  

### Build & Tooling
- Maven  
- Lombok  

---

## Features
- RESTful API architecture
- Interview scheduling and management logic
- Persistent data storage using MySQL
- Clean layered architecture (Controller, Service, Repository)
- JPA-based ORM for database interaction
- Production-ready Spring Boot configuration

---

## Project Structure
interview-scheduler/
├── src/
│ ├── main/
│ │ ├── java/com/company/interviewscheduler/
│ │ │ ├── controller/
│ │ │ ├── service/
│ │ │ ├── repository/
│ │ │ ├── model/
│ │ │ └── InterviewSchedulerApplication.java
│ │ └── resources/
│ │ └── application.properties
│ └── test/
├── pom.xml
└── README.md


---

## Prerequisites
- Java 17 installed
- Maven installed
- MySQL installed and running

---

## Database Setup

Create a MySQL database:
```sql
CREATE DATABASE interview_scheduler;


application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/interview_scheduler
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect

