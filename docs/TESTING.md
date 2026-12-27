# Testing guide

Automated tests are in `src/test/java/com/vistula/taskmanager/TaskManagerApplicationTests.java`.

Run them with:

```bash
mvn test
```

The integration tests use an isolated in-memory H2 database and verify task creation/listing, title validation and the not-found response.

## Manual API checks

Create a task:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H 'Content-Type: application/json' \
  -d '{"title":"Prepare project demo","course":"Software Engineering","description":"Prepare a short demonstration","dueDate":"2027-01-02","priority":"HIGH","status":"TODO"}'
```

List tasks: `curl http://localhost:8080/api/tasks`

Filter by status: `curl 'http://localhost:8080/api/tasks?status=TODO'`

Update status: `curl -X PATCH http://localhost:8080/api/tasks/1/status -H 'Content-Type: application/json' -d '{"status":"DONE"}'`

Delete: `curl -X DELETE http://localhost:8080/api/tasks/1`
