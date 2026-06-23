# PetCare Booking App

PetCare Booking App is a Spring MVC web application for managing pets and booking pet care appointments.

## Tech Stack

- Java 17
- Spring Boot 3.5.15
- Spring MVC
- Thymeleaf
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- BCrypt password hashing

## Features

- User registration
- User login and logout
- Session-based authentication
- Password hashing with BCrypt
- Add pets
- View my pets
- Edit pets
- Delete pets
- Add appointments
- View my appointments
- Delete appointments

## Domain Entities

- User
- Pet
- Appointment

## Roles

- USER
- ADMIN

## Database

The application uses MySQL database named:

```sql
petcare

Main Pages
Home page
Register page
Login page
My Pets page
Add Pet page
Edit Pet page
Add Appointment page
My Appointments page
How to Run
Create MySQL database or allow Hibernate to create it automatically.
Update application.properties with your MySQL username and password.
Run the application from IntelliJ IDEA.
Open:
http://localhost:8080
Author
Tamara Stoycheva