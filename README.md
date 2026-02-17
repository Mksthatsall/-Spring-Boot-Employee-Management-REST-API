# Employee Spring Boot API

REST API for managing employees using Spring Boot, Spring Data JPA, and H2 database.

## Tech Stack
- Java 21
- Spring Boot 3.5.10
- Spring Web
- Spring Data JPA
- Bean Validation (Jakarta Validation)
- H2 database (file-based)
- ModelMapper
- Lombok
- Maven

## Project Structure
- `src/main/java/com/example/spring_employee/api/controllers` - REST controllers
- `src/main/java/com/example/spring_employee/api/service` - business logic
- `src/main/java/com/example/spring_employee/api/repositories` - JPA repositories
- `src/main/java/com/example/spring_employee/api/entities` - database entities
- `src/main/java/com/example/spring_employee/api/dto` - request/response DTOs
- `src/main/java/com/example/spring_employee/api/advices` - global response + exception handling
- `src/main/resources/application.properties` - app/database configuration

## Prerequisites
- JDK 21+
- Maven 3.9+ (or use the included Maven wrapper)

## Run Locally
1. Clone and open the project.
2. Run the app:
   - Windows: `./mvnw.cmd spring-boot:run`
   - macOS/Linux: `./mvnw spring-boot:run`
3. API will start on: `http://localhost:8080`

## Database (H2)
This project uses a file-based H2 DB configured in `application.properties`:
- JDBC URL: `jdbc:h2:file:C:/Users/BIT/OneDrive/Desktop/spring_employee.api/db;MODE=MySQL;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
- Username: `sa`
- Password: _(empty)_

H2 Console:
- URL: `http://localhost:8080/h2-console`
- JDBC URL/user/password should match the values above.

## API Base Path
- `/employees`

## Endpoints
1. `GET /employees`
   - Returns all employees.

2. `GET /employees/{employeeId}`
   - Returns employee by id.
   - If not found, returns `404` via `ResourceNotFoundException`.

3. `POST /employees`
   - Creates a new employee.
   - Returns `201 Created`.

4. `PUT /employees/{employeeId}`
   - Replaces employee data by id.

5. `PATCH /employees/{employeeId}`
   - Partially updates employee fields using JSON key/value pairs.

6. `DELETE /employees/{employeeId}`
   - Deletes employee by id.

## Employee Payload Fields
```json
{
  "name": "Rahul",
  "email": "rahul@example.com",
  "age": 25,
  "role": "EMPLOYEE",
  "salary": 250000.00,
  "dateOfJoining": "2024-05-10",
  "isActive": true
}
```

## Validation Rules
- `name`: required, length 3-10
- `email`: required, valid email
- `age`: required, between 18 and 32
- `role`: required, must be `ADMIN` or `EMPLOYEE` (case-insensitive)
- `salary`: required, 100000.00 to 1000000.00, max 6 integer digits + 2 decimal digits
- `dateOfJoining`: must be past or present
- `isActive`: must be `true`

## Response Envelope
Responses are wrapped globally in `ApiResponse`:

```json
{
  "timeStamp": "10-15-30 17-02-2026",
  "data": {
    "id": 1,
    "name": "Rahul"
  },
  "error": null
}
```

Validation and error responses are returned in `error` with status/message/subErrors.

## Example Requests
Create employee:
```bash
curl -X POST "http://localhost:8080/employees" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Rahul",
    "email": "rahul@example.com",
    "age": 25,
    "role": "EMPLOYEE",
    "salary": 250000.00,
    "dateOfJoining": "2024-05-10",
    "isActive": true
  }'
```

Get all employees:
```bash
curl "http://localhost:8080/employees"
```

Update partially:
```bash
curl -X PATCH "http://localhost:8080/employees/1" \
  -H "Content-Type: application/json" \
  -d '{ "salary": 300000.00, "role": "ADMIN" }'
```

## Test
Run tests with:
- Windows: `./mvnw.cmd test`
- macOS/Linux: `./mvnw test`

## Notes
- Data persists in local `db.mv.db` because H2 is file-based.
- `GET /employees` currently accepts `inputAge` and `sortBy` query params in controller method signature, but they are not applied in service logic yet.
