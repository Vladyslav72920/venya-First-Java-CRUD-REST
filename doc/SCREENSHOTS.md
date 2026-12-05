# Screenshots – REST API extension

Screenshots to take for the "First Java CRUD – REST API Extension" assignment.
Save them in this `doc/` folder with the file names below.
(Files `01`–`07` are from the first assignment, so these start at `10`, nothing gets overwritten.)

Tip: use `requests.http` in IntelliJ / VS Code, or `curl -i ...` in a terminal
(`-i` shows the status code and headers, which should be visible in the screenshot).

| #  | File name                      | What to show                                                                                                  | Done |
|----|--------------------------------|---------------------------------------------------------------------------------------------------------------|------|
| 10 | `10-app-running.png`           | Console with `Started CrudWithVaadinApplication` **and** the browser at http://localhost:8080 with the email column | [ ] |
| 11 | `11-ui-email-validation.png`   | Vaadin form showing a validation error (e.g. empty first name or email `abc`)                                 | [ ]  |
| 12 | `12-get-info.png`              | `GET /api/info` → 200 with `studentId: 72348`                                                                 | [ ]  |
| 13 | `13-get-all.png`               | `GET /api/customers` → 200 with the list                                                                      | [ ]  |
| 14 | `14-get-by-id.png`             | `GET /api/customers/1` → 200                                                                                   | [ ]  |
| 15 | `15-post-created.png`          | `POST /api/customers` → **201** with the `Location` header visible                                            | [ ]  |
| 16 | `16-put-updated.png`           | `PUT /api/customers/1` → 200 with the changed data                                                            | [ ]  |
| 17 | `17-delete.png`                | `DELETE /api/customers/2` → **204** (no body)                                                                  | [ ]  |
| 18 | `18-filter-by-name.png`        | `GET /api/customers?name=bauer` → 200, only matching customers                                                | [ ]  |
| 19 | `19-error-404.png`             | `GET /api/customers/999` → 404 with the JSON error body                                                        | [ ]  |
| 20 | `20-error-400-validation.png`  | `POST /api/customers` with blank firstName / bad email → 400 with `fieldErrors`                                | [ ]  |
| 21 | `21-ui-and-api-same-data.png`  | A customer created via `POST` is visible in the Vaadin grid (refresh the page)                                 | [ ]  |
| 22 | `22-statistics.png`            | **Later**, after the partner's Pull Request is merged: `GET /api/customers/statistics` → 200                   | [ ]  |
| 23 | `23-pull-request.png`          | **Later**: the merged Pull Request on GitHub                                                                   | [ ]  |
