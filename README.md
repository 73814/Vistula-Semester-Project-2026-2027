# StudyFlow — Student Task & Deadline Manager

StudyFlow is a responsive web application for organising university assignments and project deadlines. Students can create, edit, search, filter, complete and delete tasks, with a dashboard showing workload totals and overdue work.

## Live application

**[Open StudyFlow](https://studyflow-9n63.onrender.com)**

The application is hosted on Render. The free instance may take a little time to wake up after inactivity.

## Features
- Responsive browser interface with dashboard statistics.
- Create, read, update, complete and delete assignments.
- Task fields: title, course, description, due date, priority and status.
- Search by task title, course or description.
- Filter by status and priority.
- REST API returning JSON, request validation and meaningful HTTP errors.
- File-backed H2 database for a simple persistent local setup.
- PostgreSQL option with Docker Compose and a persistent named volume.

## Technology
Java 17 · Spring Boot 3.4 · Spring Web · Spring Data JPA · Jakarta Validation · H2 · PostgreSQL · HTML · CSS · JavaScript · Maven.

## Run locally
Requirements: JDK 17+ and Maven 3.9+.

```bash
git clone https://github.com/73814/Vistula-Semester-Project-2026-2027.git
cd Vistula-Semester-Project-2026-2027
mvn spring-boot:run
```

Open **http://localhost:8080**. The default H2 database is stored in `./data/studenttasks`, so task data remains after an application restart. The H2 console is at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/studenttasks`, user `sa`, blank password).

## Run with PostgreSQL (Docker)
Requirements: Docker Desktop with Compose.

```bash
docker compose up --build
```

Open **http://localhost:8080**. PostgreSQL data is stored in the `studyflow_data` Docker volume. The compose file contains local development credentials only; change them before using any public environment.

## REST API
Base path: `/api/tasks`.

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/tasks` | List tasks |
| GET | `/api/tasks?status=TODO` | Filter by status |
| GET | `/api/tasks/{id}` | Get one task |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| PATCH | `/api/tasks/{id}/status` | Change task status |
| DELETE | `/api/tasks/{id}` | Delete a task |

Example create request:

```json
{"title":"Prepare project demo","course":"Software Engineering","description":"Prepare a short demonstration","dueDate":"2027-01-02","priority":"HIGH","status":"TODO"}
```

Priority values: `LOW`, `MEDIUM`, `HIGH`. Status values: `TODO`, `IN_PROGRESS`, `DONE`.

## Project structure
```text
src/main/java/com/vistula/taskmanager/
  controller/    REST endpoints and API error handling
  model/         JPA entity and enums
  repository/    Spring Data repository
  service/       application logic
  TaskManagerApplication.java
src/main/resources/
  application.properties
  static/        HTML, CSS and JavaScript frontend
src/test/        integration tests
docs/             architecture and testing notes
```

## Documentation
- [Architecture](docs/ARCHITECTURE.md)
- [Testing guide and API examples](docs/TESTING.md)
- Automated integration tests: `mvn test`

## Team
| Member | Student number | Suggested responsibility |
|---|---:|---|
| Thamanna Ziya Poomakoth | 73814 | Frontend, user experience, integration and documentation |
| Sadin Ooman Babu | 68904 | REST API, persistence, testing and review |

This is a suggested split, not a claim about completed individual contributions. Update it to match the work each person actually completes. Each member should make their own commits and participate in a reviewed pull request so the repository shows genuine collaboration.

## Deployment
The live application is available at **https://studyflow-9n63.onrender.com**. It is deployed on Render and uses environment-based database configuration. The free Render instance may sleep after inactivity, so the first request can take longer to respond.

## Practical defence
Both team members should run the application, test the API, review the source code and be able to explain the controller-service-repository structure, entity, validation, database configuration and frontend API calls. Do not claim a contribution, test or deployment that was not actually completed.
