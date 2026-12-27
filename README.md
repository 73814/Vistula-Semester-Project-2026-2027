# StudyFlow — Student Task & Deadline Manager

StudyFlow is our Vistula University semester project. We created this application concept to make it easier for students to organise university assignments, coursework and project deadlines in one place.

The application provides a dashboard where tasks can be added, edited, searched, filtered, marked as completed and deleted. It also displays an overview of the total workload, tasks in progress, completed tasks and overdue assignments.

## Main features

- A responsive dashboard for managing university tasks.
- Create, view, edit and delete assignments.
- Store a task's title, course, description, due date, priority and status.
- Search tasks by title, course or description.
- Filter tasks by status and priority.
- View dashboard statistics, including overdue tasks.
- Use a REST API to exchange task data in JSON format.
- Store data in a file-backed H2 database locally, or use PostgreSQL with Docker Compose.

## Technologies

- **Backend:** Java 17, Spring Boot 3.4, Spring Web
- **Persistence:** Spring Data JPA, H2, PostgreSQL
- **Validation:** Jakarta Bean Validation
- **Frontend:** HTML, CSS and JavaScript
- **Build:** Maven
- **Containerisation:** Docker and Docker Compose

## Application preview

The frontend is served by the Spring Boot application. Once the application is running, the dashboard is available at:

**http://localhost:8080**

## Running the application locally

The local setup uses Java 17 or later and Maven 3.9 or later.

```bash
git clone https://github.com/73814/Vistula-Semester-Project-2026-2027.git
cd Vistula-Semester-Project-2026-2027
mvn spring-boot:run
```

The default H2 database is file-backed at `./data/studenttasks`. This allows task data to remain available after the application is restarted. The H2 console is available at `http://localhost:8080/h2-console`.

- JDBC URL: `jdbc:h2:file:./data/studenttasks`
- Username: `sa`
- Password: leave blank

## Running with PostgreSQL

The project also includes a Docker Compose configuration for running the application with PostgreSQL. The database uses a named Docker volume called `studyflow_data` to persist its data.

```bash
docker compose up --build
```

The application is then available at **http://localhost:8080**. The credentials in the Compose file are intended for local development and should not be reused in a public production environment.

## REST API

The API base path is `/api/tasks`. The frontend uses these endpoints to manage tasks.

| HTTP method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Returns all tasks |
| GET | `/api/tasks?status=TODO` | Returns tasks filtered by status |
| GET | `/api/tasks/{id}` | Returns one task |
| POST | `/api/tasks` | Creates a task |
| PUT | `/api/tasks/{id}` | Updates an existing task |
| PATCH | `/api/tasks/{id}/status` | Changes a task's status |
| DELETE | `/api/tasks/{id}` | Deletes a task |

Example JSON request for creating a task:

```json
{
  "title": "Prepare project demo",
  "course": "Software Engineering",
  "description": "Prepare a short demonstration",
  "dueDate": "2027-01-02",
  "priority": "HIGH",
  "status": "TODO"
}
```

Available priority values are `LOW`, `MEDIUM` and `HIGH`. Available status values are `TODO`, `IN_PROGRESS` and `DONE`.

## How the application is organised

We use a layered structure to keep the application organised and make the code easier to maintain.

- **Controller layer:** receives HTTP requests and exposes the task REST endpoints.
- **Service layer:** contains the application logic for creating, updating, retrieving and deleting tasks.
- **Repository layer:** uses Spring Data JPA to communicate with the database.
- **Model layer:** contains the Task entity and the task status and priority enums.
- **Frontend:** the HTML page provides the dashboard, CSS controls its appearance, and JavaScript sends requests to the REST API using the Fetch API.

When a user creates or updates a task, the browser sends its data to the REST API as JSON. The controller handles the request, the service applies the application logic, and the repository saves or retrieves the information from the database. The API then returns a JSON response to the frontend.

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
docs/             architecture and testing documentation
```

## Testing

The project contains automated integration tests for task creation, task listing, request validation and the response returned when a task cannot be found.

The tests can be run with:

```bash
mvn test
```

The GitHub Actions workflow also runs the Maven verification process when changes are pushed or a pull request is opened. The latest workflow result is available in the [GitHub Actions tab](https://github.com/73814/Vistula-Semester-Project-2026-2027/actions).

Manual API examples and further testing information are available in [docs/TESTING.md](docs/TESTING.md).

## Our team

This project is being developed by:

| Team member | Student number |
|---|---:|
| Thamanna Ziya Poomakoth | 73814 |
| Sadin Ooman Babu | 68904 |

We are working on StudyFlow as a team project for our Computer Engineering studies at Vistula University. The repository contains the application source code, project documentation and automated tests.

## Deployment

The application supports environment-based configuration for its server port and database connection through `PORT`, `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD`. It includes a Dockerfile and a PostgreSQL Compose setup. A public deployment link will be added here when a deployment is available and verified.

## Documentation

- [Architecture overview](docs/ARCHITECTURE.md)
- [Testing guide and API examples](docs/TESTING.md)
- [GitHub repository](https://github.com/73814/Vistula-Semester-Project-2026-2027)
