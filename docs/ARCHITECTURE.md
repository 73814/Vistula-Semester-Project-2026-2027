# StudyFlow architecture

## Overview
StudyFlow is a three-layer Spring Boot application. The browser loads a static HTML/CSS/JavaScript interface from Spring Boot. The interface communicates with the REST API using JSON. The API validates requests and delegates operations to a service. Spring Data JPA persists tasks in a relational database.

## Components
1. **Presentation:** `src/main/resources/static/` contains the responsive page, styling and browser-side JavaScript.
2. **REST/API:** `TaskController` exposes `/api/tasks`; `ApiExceptionHandler` maps errors to HTTP responses.
3. **Service:** `TaskService` implements create, read, update, status update and delete operations.
4. **Persistence:** `TaskRepository` uses Spring Data JPA. `Task` is the entity; status and priority are enums.
5. **Database:** local default is file-backed H2 (`./data/studenttasks`); Docker Compose runs PostgreSQL with a named volume.

## Main data model
A task has an ID, title, description, course, due date, priority, status, creation timestamp and update timestamp. Status values: `TODO`, `IN_PROGRESS`, `DONE`. Priority values: `LOW`, `MEDIUM`, `HIGH`.

## Request flow
The user submits a form in the browser. `app.js` sends a JSON request to `/api/tasks`. The controller validates the request and calls the service. The service uses the repository to read or write the task. The resulting task or HTTP error is returned as JSON and the page refreshes its task list.

## API summary
- `GET /api/tasks` — list tasks; optional `?status=TODO|IN_PROGRESS|DONE` filter.
- `GET /api/tasks/{id}` — retrieve one task.
- `POST /api/tasks` — create a task.
- `PUT /api/tasks/{id}` — update a task.
- `PATCH /api/tasks/{id}/status` — change status, JSON body `{"status":"DONE"}`.
- `DELETE /api/tasks/{id}` — delete a task.

## Design decisions
- One Spring Boot deployment serves both the static interface and API, avoiding separate frontend hosting.
- JPA separates persistence code from controller logic.
- H2 provides a simple local start; file mode preserves data between restarts. PostgreSQL is available for container-based deployment.
- Validation and a central exception handler keep invalid requests and missing records understandable.
