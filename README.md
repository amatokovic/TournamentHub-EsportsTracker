# TournamentHub – Esports Tracker

Full-stack web application for managing esports tournaments and teams with role-based access control.

Developed as part of the **Web Applications in Java** university course using Spring Boot and React.

---

## Technologies

### Backend

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT Authentication
- H2 Database
- Quartz Scheduler
- Maven

### Frontend

- React
- TypeScript
- React Router
- Axios
- CSS

### Testing

- JUnit
- MockMvc

---

## Features

- JWT-based authentication and authorization
- Role-based access control (Admin/User/Guest)
- Tournament management
- Team management
- Team registration for tournaments
- Tournament details view
- RESTful API communication
- Protected frontend routes
- Scheduled background jobs using Quartz Scheduler
- Unit and integration testing

---

## User Roles

### Admin

- Create, edit and delete tournaments
- Create, edit and delete teams
- Full access to application management

### User

- Browse tournaments
- View tournament details
- Browse teams
- Create new teams

### Guest

- Browse tournaments only

---

## Screenshots

### Homepage

![Homepage](images/homepage.png)

Landing page introducing the TournamentHub application.

---

### Login

![Login](images/login.png)

User authentication with role-based access using JWT.

---

### Tournament List

![Tournament List](images/user-tournaments.png)

Browse all available esports tournaments.

---

### Tournament Details

![Tournament Details](images/tournament-details.png)

Detailed information about a selected tournament, including game, dates, team count and current status.

---

### Teams

![Teams](images/user-teams.png)

View registered esports teams and create new teams as an authenticated user.

---

### Admin Dashboard

![Admin Dashboard](images/admin-teams.png)

Administrative interface for managing teams with full CRUD functionality.

---

## Project Structure

```text
backend/
├── src/
├── pom.xml
└── ...

frontend/
├── src/
├── package.json
└── ...
```

---

## Running Locally

### Clone the repository

```bash
git clone https://github.com/your-username/tournamenthub-esports-tracker.git
cd tournamenthub-esports-tracker
```

---

### Backend

Navigate to the backend directory and start the Spring Boot application.

```bash
cd backend
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

The backend will start on:

```
http://localhost:8080
```

---

### Frontend

Navigate to the frontend directory, install dependencies and start the development server.

```bash
cd frontend
npm install
npm run dev
```

The frontend will be available on:

```
http://localhost:5173
```

---

## Demo Accounts

```text
Admin:
username: admin
password: password

User:
username: user
password: password
```

---

## Future Improvements

- Player management
- Match scheduling
- Tournament brackets
- Match results and statistics
- PostgreSQL support
- Docker deployment

---

## Authors

Anita Matoković