# React frontend for Student CRUD

This frontend is built with React and Vite and connects to the existing Spring Boot API.

## Requirements

- Node.js 20.19+ or 22.12+
- npm
- The Spring Boot backend and MySQL database configured as described in `README.md`

## Start the application

### 1. Start the backend

Open a terminal in the project root (the folder containing `pom.xml`) and run:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
mvn spring-boot:run
```

Leave this terminal running. Spring Boot should be available at `http://localhost:8080`.

### 2. Start the frontend

Open a second terminal and move into the frontend folder:

```powershell
cd frontend
npm install
npm run dev
```

Open the URL printed by Vite. By default it is `http://localhost:5173`.

## How the connection works

The React app sends requests to relative URLs such as `/api/students`. The Vite development proxy in `vite.config.js` forwards `/api` requests to `http://localhost:8080`.

This means you do not need to add a CORS configuration to the Spring Boot backend for local development.

## Features

- List all students from MySQL through the Spring Boot API.
- Add a student with name, email and age.
- Edit an existing student.
- Delete a student after confirmation.
- Search students by name, email or ID.
- Display backend validation and API errors.

## API routes used

| Action | Method | URL |
|---|---|---|
| List students | GET | `/api/students` |
| Add student | POST | `/api/students` |
| Get student | GET | `/api/students/{id}` |
| Update student | PUT | `/api/students/{id}` |
| Delete student | DELETE | `/api/students/{id}` |

The frontend sends `{ "name": "Aarav Sharma", "email": "aarav@example.com", "age": 21 }` for create and update, matching the backend's `StudentRequest` DTO.
