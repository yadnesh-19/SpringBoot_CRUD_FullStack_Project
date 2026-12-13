# Student CRUD Full-Stack Application

A beginner-friendly full-stack student management application with a Spring Boot + MySQL REST API and a React frontend.

- **Backend:** Java 21, Spring Boot 4.2.0, Spring MVC, Spring Data JPA, Hibernate, MySQL, Maven.
- **Frontend:** React 19, Vite 8, JavaScript and CSS.
- **API testing:** Postman collection included.

## Project structure

```text
student-crud-spring-boot/
├── pom.xml
├── README.md
├── README-FRONTEND.md
├── Student-CRUD-Postman-Collection.json
├── src/                  # Spring Boot backend
└── frontend/             # React frontend
    ├── package.json
    ├── vite.config.js
    ├── index.html
    └── src/
        ├── api/studentApi.js
        ├── App.jsx
        ├── App.css
        ├── index.css
        └── main.jsx
```

## Requirements

- JDK 21
- MySQL Server running locally
- Maven 3.6.3+ (or import the Maven project in an IDE)
- Node.js 20.19+ or 22.12+, with npm

## 1. Configure MySQL

The backend connects to `localhost:3306` and uses the database `student_db`. You can create it manually:

```sql
CREATE DATABASE student_db;
```

The JDBC URL also enables database creation if the MySQL user has permission.

## 2. Start the backend

Open a terminal in the folder containing `pom.xml`:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
mvn spring-boot:run
```

Replace `your_mysql_password` with your MySQL password. Keep this terminal running. The backend should be available at `http://localhost:8080`.

If your MySQL root account has no password, you can set `$env:DB_PASSWORD=""`.

## 3. Start the React frontend

Open a **second terminal** in the project root:

```powershell
cd frontend
npm install
npm run dev
```

Open the local URL shown by Vite (normally `http://localhost:5173`). Keep this terminal running too.

The Vite development proxy forwards requests beginning with `/api` to `http://localhost:8080`. This avoids the need for a separate CORS configuration during local development.

## 4. Features

- Create a student.
- View all students.
- Update a student's name, email and age.
- Delete a student after confirmation.
- Search by name, email or ID.
- Show validation errors and backend errors.

## 5. API endpoints

Base URL: `http://localhost:8080/api/students`

| Action | Method | Endpoint |
|---|---|---|
| Create | POST | `/api/students` |
| Read all | GET | `/api/students` |
| Read one | GET | `/api/students/{id}` |
| Update | PUT | `/api/students/{id}` |
| Delete | DELETE | `/api/students/{id}` |

Create and update request body:

```json
{
  "name": "Aarav Sharma",
  "email": "aarav@example.com",
  "age": 21
}
```

## 6. How a frontend request reaches MySQL

```text
Browser (React at localhost:5173)
           |
           | /api/students
           v
Vite development proxy
           |
           | forwards to localhost:8080
           v
Spring Boot Controller
           |
           v
Service -> Repository -> JPA/Hibernate
           |
           v
MySQL (student_db.students)
```

For details about the backend code and Postman requests, see `README.md`'s backend sections and the included `Student-CRUD-Postman-Collection.json`.
