# Finance Dashboard Backend (Spring Boot)

## Overview

This project is a backend system for managing financial records with role-based access control.
It allows users to create, view, and analyze financial data based on their assigned roles.

-------------------------------------------------------------------------------------------------


## Tech Stack

* Java (Spring Boot)
* Spring Data JPA
* MySQL
* Lombok
* Postman (API Testing)

-------------------------------------------------------------------------------------------------

## Features

### User Management

* Create users
* Assign roles (ADMIN, ANALYST, VIEWER)
* Activate / Deactivate users

### Financial Records

* Add, update, delete records
* Fields: amount, type, category, date, note
* Filter records by type, category, and date

### Dashboard APIs

* Total Income
* Total Expenses
* Net Balance

### Role-Based Access Control

* ADMIN → Full access
* ANALYST → View + summary
* VIEWER → View only

(Role is passed via request header)


## Setup Instructions

1. Clone the repository
2. Create MySQL database:
   finance_db
3. Update `application.properties`:
   spring.datasource.username=your_username
   spring.datasource.password=your_password
4. Run the application

-------------------------------------------------------------------------------------------------
## API Testing

Use Postman to test APIs.

Add header:
role: ADMIN

## Authentication

* Authentication is simplified using request headers
* Role validation is handled at service level
* Database schema is auto-generated

-------------------------------------------------------------------------------------------------

## 📈 Future Improvements

* JWT Authentication
* Pagination & search
* Frontend integration (React)
* Advanced analytics

## Author

Pawan Yadav
