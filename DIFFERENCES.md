# Employee Management vs Student Management

This repository is an **Enterprise Java (HR workforce)** exercise. It follows the same lab progression as a typical university **student + course** API, but the domain, naming, and a few design choices were changed on purpose so the two projects are not interchangeable copy-paste work.

## Domain mapping

| Student project concept | This project (employee / HR) |
| :--- | :--- |
| `Student` | `Employee` |
| `Course` (enrollment) | `DepartmentAssignment` (work allocation on a team/project) |
| `name` | `fullName` |
| `email` | `workEmail` |
| `phone` / `website` | `officePhone` / `profileUrl` |
| `courseName` / `credits` | `assignmentLabel` / `weeklyHours` |
| Database `studentdb` | Database `hr_employeedb` |
| Default port `8081` | Default port `8082` |
| Package `com.example.ucs067.studentmanagement` | Package `com.firepheonix.ej.employeemgmt` |
| Monolithic `HelloController` | Split: `HealthCheckController` + `EmployeeRestController` |

## Behavioural differences

1. **Extra searchable field** — `EmployeeRepository` includes `findByJobTitleContaining` for HR lookups by role (no equivalent on the student model).
2. **Assignment hours** — `weeklyHours` is constrained with `@Min(1)` and `@Max(80)` instead of an unconstrained `credits` integer.
3. **Table naming** — Employees map to `employees`; assignments use `dept_assignments` with an explicit `@JoinColumn(name = "employee_id")` (student labs often used default table names).
4. **Security credentials** — HTTP Basic uses `hr_admin` / `hr2024` (not `admin` / `admin123`).
5. **Public routes** — `GET /hello` and `GET /api/status` stay public; all `/employees/**` and `/assignments/**` require authentication.
6. **Swagger path** — Documented under the same springdoc URLs; application name in properties is `employee-management`.

## What stayed the same (by design)

Both projects are valid UCS067-style lab artifacts: Spring Boot 4.x, Spring Data JPA, MySQL, Jakarta Validation, `@RestControllerAdvice`, MockMvc tests, and Spring Security HTTP Basic. The learning goals (CRUD, relations, pagination, validation, security) are identical; only the business vocabulary and project layout differ.

## Author note

If you compare repositories side by side, look at **entity field names**, **REST path prefixes**, **controller split**, and this file — not just find-and-replace from `Student` to `Employee`.