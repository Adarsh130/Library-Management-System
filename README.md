# Library Management System

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-brightgreen?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-purple?style=flat-square&logo=bootstrap)
![Maven](https://img.shields.io/badge/Maven-3.6+-red?style=flat-square&logo=apachemaven)

A full-stack **Library Management System** built with **Spring Boot** for the backend REST API and **Bootstrap 5** for the frontend. It allows librarians to manage books, members, book issues, returns, and fine tracking — all from a clean web interface.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Architecture Overview](#architecture-overview)
- [Data Models](#data-models)
- [Prerequisites](#prerequisites)
- [Database Setup](#database-setup)
- [Configuration](#configuration)
- [How to Run](#how-to-run)
- [REST API Reference](#rest-api-reference)
- [Frontend Pages](#frontend-pages)
- [How It Works](#how-it-works)
- [Troubleshooting](#troubleshooting)

---

## Features

### Book Management
- Add new books with title, author, ISBN, category, and quantity
- Edit existing book details
- Delete books from the catalog
- Search books by title, author, or ISBN
- Filter books by category
- Track available quantity with color-coded badges

### Member Management
- Register new library members with name, email, phone, and address
- Edit and update member details
- Delete member records
- Search members by name, email, or phone

### Book Issue and Return
- Issue a book to a registered member with issue date and due date
- Default due date auto-set to 14 days from issue date
- Return a book with a custom return date
- Automatic fine calculation — Rs. 5 per overdue day
- View fine amount on each issue record

### Dashboard
- Real-time stats: total books, total members, active issues, overdue count
- Recent issues table with status (Active / Returned / Overdue)
- Quick-action buttons for all major operations

### General
- Responsive layout with Bootstrap 5 — works on desktop and mobile
- Live data fetched from REST API using JavaScript Fetch API
- No page reload needed for CRUD operations (modal-based forms)
- Color-coded status badges across all tables

---

## Tech Stack

| Layer       | Technology                       | Version  |
|-------------|----------------------------------|----------|
| Language    | Java                             | 21       |
| Framework   | Spring Boot                      | 4.1.0    |
| ORM         | Spring Data JPA / Hibernate      | Latest   |
| Database    | MySQL                            | 8.0+     |
| Build Tool  | Maven                            | 3.6+     |
| Frontend    | HTML5, Bootstrap 5, JavaScript   | BS 5.3.3 |
| Icons       | Bootstrap Icons                  | 1.11.3   |
| Dev Tools   | Spring Boot DevTools             | -        |

### Dependencies (pom.xml)

| Dependency                       | Purpose                            |
|----------------------------------|------------------------------------|
| spring-boot-starter-webmvc       | REST API / MVC support             |
| spring-boot-starter-data-jpa     | JPA / Hibernate ORM                |
| mysql-connector-j                | MySQL JDBC driver                  |
| spring-boot-devtools             | Hot reload during development      |
| lombok                           | Reduces boilerplate code           |

---

## Project Structure

```
Library-Management-System/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── Library_Management_System/
│   │   │       ├── controller/
│   │   │       │   ├── BookController.java       # REST endpoints for books
│   │   │       │   ├── MemberController.java     # REST endpoints for members
│   │   │       │   └── IssueController.java      # REST endpoints for issues
│   │   │       ├── entity/
│   │   │       │   ├── Book.java                 # Book JPA entity
│   │   │       │   ├── Member.java               # Member JPA entity
│   │   │       │   └── Issue.java                # Issue JPA entity
│   │   │       ├── repository/
│   │   │       │   ├── BookRepository.java       # JPA repository for books
│   │   │       │   ├── MemberRepository.java     # JPA repository for members
│   │   │       │   └── IssueRepository.java      # JPA repository for issues
│   │   │       ├── service/
│   │   │       │   ├── BookServices.java         # Business logic for books
│   │   │       │   ├── MemberServices.java       # Business logic for members
│   │   │       │   └── IssueServices.java        # Business logic for issues
│   │   │       └── LibraryManagementSystemApplication.java
│   │   └── resources/
│   │       ├── static/                           # Served as static files at /
│   │       │   ├── index.html                    # Dashboard page
│   │       │   ├── books.html                    # Books management page
│   │       │   ├── members.html                  # Members management page
│   │       │   └── issues.html                   # Issues and returns page
│   │       └── application.properties            # App configuration
│   └── test/
│       └── java/...                              # Test classes
├── pom.xml                                       # Maven dependencies
├── mvnw / mvnw.cmd                               # Maven wrapper scripts
└── README.md
```

---

## Architecture Overview

```
Browser (Bootstrap 5 Frontend)
        |
        |  HTTP REST calls (fetch API)
        v
Spring Boot Application (Port 8080)
        |
        |-- /api/books    --> BookController --> BookServices --> BookRepository
        |-- /api/members  --> MemberController --> MemberServices --> MemberRepository
        |-- /api/issues   --> IssueController --> IssueServices --> IssueRepository
        |
        v
MySQL Database (library_db)
        |-- books table
        |-- members table
        |-- issues table
```

The frontend HTML files are served as **static resources** by Spring Boot from the `resources/static/` folder. All data operations happen via REST API calls using JavaScript `fetch()`.

---

## Data Models

### Book

| Field    | Type    | Description                  |
|----------|---------|------------------------------|
| id       | Long    | Auto-generated primary key   |
| title    | String  | Book title                   |
| author   | String  | Author name                  |
| isbn     | String  | ISBN number                  |
| category | String  | Category (e.g. Fiction, Sci) |
| quantity | int     | Number of available copies   |

### Member

| Field   | Type   | Description                |
|---------|--------|----------------------------|
| id      | Long   | Auto-generated primary key |
| name    | String | Member full name           |
| email   | String | Email address              |
| phone   | String | Phone number               |
| address | String | Home address               |

### Issue

| Field      | Type      | Description                        |
|------------|-----------|------------------------------------|
| id         | Long      | Auto-generated primary key         |
| book       | Book      | Many-to-one FK reference to Book   |
| member     | Member    | Many-to-one FK reference to Member |
| issueDate  | LocalDate | Date the book was issued           |
| dueDate    | LocalDate | Date the book is due for return    |
| returnDate | LocalDate | Actual return date (null if active)|
| fine       | double    | Fine amount in rupees              |

---

## Prerequisites

Make sure you have the following installed before running the project:

- **Java 21** or higher — [Download](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+** — [Download](https://maven.apache.org/download.cgi) (or use the included `mvnw` wrapper)
- **MySQL 8.0+** — [Download](https://dev.mysql.com/downloads/mysql/)
- **Git** (optional) — to clone the repository

Check your versions:
```bash
java -version
mvn -version
mysql --version
```

---

## Database Setup

### Step 1 — Create the database

Open your MySQL client (MySQL Workbench, terminal, etc.) and run:

```sql
CREATE DATABASE library_db;
```

### Step 2 — Create a MySQL user (optional but recommended)

```sql
CREATE USER 'library_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON library_db.* TO 'library_user'@'localhost';
FLUSH PRIVILEGES;
```

### Step 3 — Hibernate auto-creates tables

With `spring.jpa.hibernate.ddl-auto=update` in the config, Hibernate will automatically create the following tables on first run:

```
library_db
├── books    (id, title, author, isbn, category, quantity)
├── members  (id, name, email, phone, address)
└── issues   (id, book_id, member_id, issue_date, due_date, return_date, fine)
```

---

## Configuration

Edit `src/main/resources/application.properties`:

```properties
# Application name
spring.application.name=Library-Management-System

# MySQL Database connection
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=root
spring.datasource.password=your_password_here

# Hibernate settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

| Property                   | Description                                      |
|----------------------------|--------------------------------------------------|
| `spring.datasource.url`    | JDBC URL to your MySQL database                  |
| `spring.datasource.username` | MySQL username                                 |
| `spring.datasource.password` | MySQL password                                 |
| `ddl-auto=update`          | Auto-creates/updates tables based on entities    |
| `show-sql=true`            | Prints SQL queries in the console (dev mode)     |

---

## How to Run

### Option 1 — Maven Wrapper (Recommended, no Maven install needed)

**Windows:**
```cmd
mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
chmod +x mvnw
./mvnw spring-boot:run
```

### Option 2 — Maven CLI

```bash
mvn spring-boot:run
```

### Option 3 — Build and run as JAR

```bash
# Build
mvnw.cmd package -DskipTests

# Run
java -jar target/Library-Management-System-0.0.1-SNAPSHOT.jar
```

### Access the Application

Once started, open your browser and go to:

```
http://localhost:8080
```

The server starts on port **8080** by default. To change it, add to `application.properties`:
```properties
server.port=9090
```

---

## REST API Reference

Base URL: `http://localhost:8080`

All request and response bodies use **JSON** format.
Set the header `Content-Type: application/json` for POST and PUT requests.

---

### Books API — `/api/books`

#### GET /api/books
Returns a list of all books.

**Response:**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "978-0-13-235088-4",
    "category": "Programming",
    "quantity": 5
  }
]
```

#### POST /api/books
Add a new book.

**Request Body:**
```json
{
  "title": "The Pragmatic Programmer",
  "author": "Andrew Hunt",
  "isbn": "978-0-13-595705-9",
  "category": "Programming",
  "quantity": 3
}
```

#### GET /api/books/{id}
Get a specific book by ID.

#### PUT /api/books/{id}
Update an existing book. Send the same body as POST.

#### DELETE /api/books/{id}
Delete a book by ID. Returns a confirmation string.

---

### Members API — `/api/members`

#### GET /api/members
Returns a list of all members.

**Response:**
```json
[
  {
    "id": 1,
    "name": "Adarsh Kumar",
    "email": "adarsh@example.com",
    "phone": "+91 98765 43210",
    "address": "123 Main St, Hyderabad"
  }
]
```

#### POST /api/members
Register a new member.

**Request Body:**
```json
{
  "name": "Priya Sharma",
  "email": "priya@example.com",
  "phone": "+91 91234 56789",
  "address": "456 Park Lane, Mumbai"
}
```

#### GET /api/members/{id}
Get a specific member by ID.

#### PUT /api/members/{id}
Update member details. Send the same body as POST.

#### DELETE /api/members/{id}
Delete a member by ID.

---

### Issues API — `/api/issues`

#### GET /api/issues
Returns all issue records.

**Response:**
```json
[
  {
    "id": 1,
    "book": { "id": 1, "title": "Clean Code", ... },
    "member": { "id": 1, "name": "Adarsh Kumar", ... },
    "issueDate": "2025-08-01",
    "dueDate": "2025-08-15",
    "returnDate": null,
    "fine": 0.0
  }
]
```

#### POST /api/issues
Create a new book issue.

**Request Body:**
```json
{
  "book":   { "id": 1 },
  "member": { "id": 1 },
  "issueDate": "2025-08-12",
  "dueDate":   "2025-08-26",
  "fine": 0
}
```

#### GET /api/issues/{id}
Get a specific issue by ID.

#### POST /api/issues/{id}
Update an issue (used to process book return).

**Request Body (Return):**
```json
{
  "book":       { "id": 1 },
  "member":     { "id": 1 },
  "issueDate":  "2025-08-01",
  "dueDate":    "2025-08-15",
  "returnDate": "2025-08-20",
  "fine": 25.0
}
```

#### DELETE /api/issues/{id}
Delete an issue record by ID.

---

## Frontend Pages

### Dashboard — `/`
- Stats cards: Total Books, Members, Active Issues, Overdue count
- Quick-action buttons to navigate to Books, Members, Issues
- Recent issues table showing last 8 records with status badges

### Books — `/books.html`
- Table of all books with ID, Title, Author, ISBN, Category, Quantity
- Search bar: filters by title, author, or ISBN in real time
- Add Book button: opens a Bootstrap modal form
- Edit button per row: pre-fills modal with existing data
- Delete button per row: confirms before deleting
- Quantity badge turns red when stock is 0

### Members — `/members.html`
- Table of all registered members
- Search bar: filters by name, email, or phone
- Add Member button: opens modal form
- Edit and Delete buttons per row

### Issues — `/issues.html`
- Table of all issue records with book, member, dates, fine, and status
- Status filter dropdown: All / Active / Returned / Overdue
- Search bar: filter by book title or member name
- Issue a Book button: opens modal to select book, member, and dates
  - Default due date is 14 days from today
- Return button per active issue:
  - Shows issue details and calculates suggested fine automatically
  - Fine formula: Rs. 5 per day overdue
  - Librarian can adjust the fine before confirming
- Delete button to remove any issue record

---

## How It Works

1. The browser loads `index.html` from Spring Boot's static file server
2. JavaScript calls the REST API using `fetch()` on page load
3. The API (Spring Boot) processes the request and queries MySQL via JPA
4. The response JSON is returned and rendered into the HTML table dynamically
5. Add/Edit forms use Bootstrap modals — no page navigation required
6. All changes (add, edit, delete) immediately reload the data from the API

---

## Troubleshooting

| Problem | Cause | Solution |
|---|---|---|
| `Access denied for user 'root'@'localhost'` | Wrong DB credentials | Update `application.properties` password |
| `Unknown database 'library_db'` | Database not created | Run `CREATE DATABASE library_db;` in MySQL |
| `Could not connect to server` (in browser) | Spring Boot not running | Start the app with `mvnw.cmd spring-boot:run` |
| `Port 8080 already in use` | Another app on port 8080 | Add `server.port=9090` to properties |
| Table not created | ddl-auto not set | Ensure `spring.jpa.hibernate.ddl-auto=update` |
| CORS error in browser | Calling wrong port | Make sure frontend and backend run on same port (8080) |

---

## License

This project is for educational purposes.

---

## Author

**Adarsh**
Spring Boot + Bootstrap Full Stack Project — Library Management System
