# Employee Management — Spring Boot

**Spring Boot 4.x** Maven project (`spring-boot-starter-parent`, `SpringApplication.run`, embedded Tomcat). REST service for **HR-style employee records** and **department assignments**, built as a semester-style Enterprise Java project: JPA + MySQL, validation, pagination, security, and MockMvc tests.

See **[DIFFERENCES.md](DIFFERENCES.md)** for how this domain differs from a typical student/course lab project.

## Quick start

**Prerequisites:** Java 17+, MySQL 8 on `localhost:3306`

```sql
CREATE DATABASE hr_employeedb;
```

```powershell
.\mvnw.cmd spring-boot:run
```

- App: [http://localhost:8082](http://localhost:8082)
- Swagger: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)
- Basic auth: `hr_admin` / `hr2024` (public: `GET /hello`, `GET /api/status`, `GET /employees/preview`)

## Data model

```mermaid
erDiagram
    EMPLOYEE ||--o{ DEPT_ASSIGNMENTS : "allocated to"
    EMPLOYEE {
        int id PK
        string full_name
        string work_email
        string job_title
        string office_phone
        string profile_url
    }
    DEPT_ASSIGNMENTS {
        int id PK
        string assignment_label
        int weekly_hours
        int employee_id FK
    }
```

## Main endpoints

| Method | Path | Description |
|--------|------|-------------|
| GET | `/employees` | List all employees |
| POST | `/employees` | Create (validated body) |
| GET | `/employees/{id}` | Get by id |
| PUT | `/employees/{id}` | Update core fields |
| DELETE | `/employees/{id}` | Delete |
| GET | `/employees/search/title/contains/{fragment}` | Search by job title |
| GET | `/employees/page?page=0&size=5&sort=fullName,asc` | Paginated list |
| POST | `/employees/{id}/assignments` | Attach assignment |
| GET | `/assignments` | List all assignments |

Example create payload:

```json
{
  "fullName": "Vikram Patel",
  "workEmail": "vikram.patel@org.example",
  "jobTitle": "Backend Developer",
  "officePhone": "9988776655",
  "profileUrl": "https://vikram.dev"
}
```

## Lab log

Step-by-step build notes: **[LABS.md](LABS.md)**

## Stack

Java 17 · Spring Boot 4.1.1 · Spring Data JPA · MySQL · Validation · Spring Security · springdoc OpenAPI · Maven Wrapper