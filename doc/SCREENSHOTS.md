# Screenshots – REST API extension

Screenshots to take for the "First Java CRUD – REST API Extension" assignment.
Save them in this `doc/` folder with the file names below.

Tip: use `requests.http` in IntelliJ / VS Code, or `curl -i ...` in a terminal
(`-i` shows the status code and headers, which should be visible in the screenshot).

| #  | File name                      | What to show                                                                                                  | Done |
|----|--------------------------------|---------------------------------------------------------------------------------------------------------------|------|
| 01 | `01-app-running.png`           | Console with `Started CrudWithVaadinApplication` **and** the browser at http://localhost:8080 with the email column | [ ] |
| 02 | `02-ui-email-validation.png`   | Vaadin form showing a validation error (e.g. empty email or email `abc`)                                 | [ ]  |
| 03 | `03-get-info.png`              | `GET /api/info` → 200 with `studentId: 72348`                                                                 | [ ]  |
| 04 | `04-get-all.png`               | `GET /api/customers` → 200 with the list                                                                      | [ ]  |
| 05 | `05-get-by-id.png`             | `GET /api/customers/1` → 200                                                                                   | [ ]  |
| 06 | `06-post-created.png`          | `POST /api/customers` → **201** with the `Location` header visible                                            | [ ]  |
| 07 | `07-put-updated.png`           | `PUT /api/customers/1` → 200 with the changed data                                                            | [ ]  |
| 08 | `08-delete.png`                | `DELETE /api/customers/2` → **204** (no body)                                                                  | [ ]  |
| 09 | `09-filter-by-name.png`        | `GET /api/customers?name=bauer` → 200, only matching customers                                                | [ ]  |
| 10 | `10-error-404.png`             | `GET /api/customers/999` → 404 with the JSON error body                                                        | [ ]  |
| 11 | `11-error-400-validation.png`  | `POST /api/customers` with blank firstName / bad email → 400 with `fieldErrors`                                | [ ]  |
| 12 | `12-ui-and-api-same-data.png`  | A customer created via `POST` is visible in the Vaadin grid (refresh the page)                                 | [ ]  |
| 13 | `13-statistics.png`            | **Later**, after the partner's Pull Request is merged: `GET /api/customers/statistics` → 200                   | [ ]  |
| 14 | `14-pull-request.png`          | **Later**: the merged Pull Request on GitHub                                                                   | [ ]  |
