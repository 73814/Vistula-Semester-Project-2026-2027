# Manual QA Checklist

Use this checklist when manually checking StudyFlow before a demonstration or submission. Record the date, tester, browser, and result for each test. Do not mark a test as passed until you have performed it.

## Test environment

- Date and time:
- Tester:
- Browser and version:
- Application URL:
- Commit or deployment version (if known):

## Dashboard and task list

- [ ] The application opens and the dashboard loads without a visible error.
- [ ] The task list displays existing tasks.
- [ ] Dashboard totals are consistent with the tasks shown.
- [ ] The page remains usable at a narrow/mobile viewport.

## Create a task

- [ ] Create a task with a title, course, due date, priority, and status.
- [ ] Confirm the new task appears in the list.
- [ ] Try submitting with the title missing and confirm the application handles invalid input clearly.
- [ ] Try a description containing punctuation and confirm it displays correctly.

## Update and status

- [ ] Edit an existing task and save the changes.
- [ ] Change a task status to IN_PROGRESS.
- [ ] Change a task status to DONE.
- [ ] Confirm the displayed task reflects the saved values.

## Search and filters

- [ ] Search by part of a task title.
- [ ] Search by course name.
- [ ] Apply a status filter.
- [ ] Apply a priority filter.
- [ ] Clear the search and filters and confirm the full task list returns.

## Delete and persistence

- [ ] Delete a test task and confirm it disappears.
- [ ] Refresh the page and confirm the remaining tasks still appear.
- [ ] If testing the deployed app, create a clearly named temporary test task, refresh, confirm whether it remains, then delete it.

## REST API

Use an API client such as Postman or curl against `/api/tasks`.

- [ ] GET `/api/tasks` returns a successful response.
- [ ] POST `/api/tasks` creates a task with valid JSON.
- [ ] GET `/api/tasks/{id}` returns the created task.
- [ ] PUT `/api/tasks/{id}` updates the task.
- [ ] PATCH `/api/tasks/{id}/status` changes its status.
- [ ] DELETE `/api/tasks/{id}` removes it.
- [ ] Invalid input returns an appropriate client error.

## Record results

For each test, record **Pass**, **Fail**, or **Not tested**, plus a short note. Attach screenshots or sanitized API responses for failures and important successful flows. Never include database passwords, access tokens, or other secrets in screenshots or repository files.

| Area | Result | Notes / evidence |
|---|---|---|
| Dashboard and task list | Not tested | |
| Create task and validation | Not tested | |
| Edit and status changes | Not tested | |
| Search and filters | Not tested | |
| Delete and persistence | Not tested | |
| REST API | Not tested | |

## Before the demonstration

- [ ] Run the automated tests with `mvn clean verify`.
- [ ] Start the application using the documented setup instructions.
- [ ] Verify the main user flows manually.
- [ ] Make sure both team members can explain the parts they worked on.
- [ ] Replace every **Not tested** result with an honest result, or leave it marked **Not tested**.
