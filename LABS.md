# Enterprise Java — Employee Management Lab Log

Chronological notes for building `employee-management` (Nov 2025 lab sessions).

---

## Lab 1 — JDK & IntelliJ (20 Nov)

Configured OpenJDK 21, `JAVA_HOME`, and IntelliJ linked to the JDK.

---

## Lab 2 — Spring Boot bootstrap (21 Nov)

- Spring Initializr: Maven, `com.firepheonix.ej`, artifact `employee-management`.
- Starters: Web, DevTools.
- `server.port=8082` in `application.properties`.
- `HealthCheckController` → `GET /hello`.

---

## Lab 3 — Employee POJO & in-memory CRUD (22 Nov)

- `Employee` with `fullName`, `workEmail`, `jobTitle` (no JPA yet).
- Single `EmployeeApiController` with `ArrayList` backing store and full CRUD on `/employees/**`.

---

## Lab 4 — MySQL & JPA (23 Nov)

- Database `hr_employeedb`, JPA + MySQL driver in `pom.xml`.
- `@Entity` `Employee`, `EmployeeRepository`, repository-backed controller.

---

## Lab 5 — Search, page, sort (24 Nov)

- Derived queries: `findByFullName`, `findByFullNameContaining`, `findByWorkEmail`, `findByJobTitleContaining`.
- `Pageable` on `/employees/page`, sort by `fullName`.

---

## Lab 6 — Assignments & JSON refs (25 Nov)

- `DepartmentAssignment` entity (`assignmentLabel`, `weeklyHours`) with `@ManyToOne` employee.
- `@JsonManagedReference` / `@JsonBackReference` to avoid serialization loops.
- `POST /employees/{id}/assignments`, `GET /assignments`.

---

## Lab 7 — Validation & advice (26 Nov)

- `@NotBlank`, `@Email`, `@Min/@Max` on entities; `@Valid` on POST/PUT.
- `GlobalExceptionHandler` → 400 field map.

---

## Lab 8 — Identity IDs & MockMvc (27 Nov)

- `@GeneratedValue(IDENTITY)` on primary keys.
- `EmployeeManagementApplicationTests` for `/hello` and invalid POST.

---

## Lab 9 — Spring Security (28 Nov)

- `spring-boot-starter-security`, `SecurityConfig` permit-list for health routes, Basic auth elsewhere.
- Credentials `hr_admin` / `hr2024`; tests send `Authorization` header.

---

## Lab 10 — OpenAPI & controller split (29 Nov)

- springdoc Swagger UI dependency.
- Refactored monolithic API controller into `HealthCheckController`, `EmployeeRestController`, and `AssignmentQueryController`.

---

## Lab 11 — Documentation (30 Nov – 1 Dec)

- `README.md`, `LABS.md`, and `DIFFERENCES.md` (comparison vs student/course variant).