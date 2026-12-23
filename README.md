# Film Festival Submission Portal — SST Spring Boot Lab 02

A Spring Boot REST API for managing filmmaker profiles and film entries. This project implements the two modules, REST endpoints, DTOs, repositories, services, and validation requirements specified in the SST Spring Boot Lab 02 assignment.

## Technologies

- Java 17+
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate
- PostgreSQL 15
- Maven
- REST API and JSON

## Requirements

- Java 17 or newer
- Maven 3.9 or newer
- PostgreSQL 15 or compatible version
- Postman (for API testing)

## Database setup

Create the database in PostgreSQL:

```sql
CREATE DATABASE film_festival_portal;
```

Configure the database connection in:

`src/main/resources/application.properties`

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/film_festival_portal
spring.datasource.username=postgres
spring.datasource.password=YOUR_POSTGRES_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

Replace `YOUR_POSTGRES_PASSWORD` with your local PostgreSQL password. Do not commit real database passwords to GitHub.

Hibernate uses `ddl-auto=update` to create and update the tables and relationships for this lab.

## Run the application

From the project root directory, execute:

```bash
mvn clean install
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Data model

### FilmmakerProfile

- Generated Long ID
- Name
- Unique contact email
- Bio
- Genre tags

### FilmEntry

- Generated Long ID
- Title
- Synopsis
- Genre/format tags
- Mandatory owner reference to an existing filmmaker profile

One filmmaker profile can own multiple film entries.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/profiles` | Create filmmaker profile |
| GET | `/api/profiles` | List all profiles |
| GET | `/api/profiles/{id}` | Get profile by ID |
| PUT | `/api/profiles/{id}` | Replace profile |
| PATCH | `/api/profiles/{id}` | Partially update profile |
| GET | `/api/profiles/search?tag=documentary` | Search profiles by tag |
| POST | `/api/listings` | Create film listing |
| GET | `/api/listings` | List all listings |
| GET | `/api/listings/{id}` | Get listing by ID |
| PUT | `/api/listings/{id}` | Replace listing |
| PATCH | `/api/listings/{id}` | Partially update listing |
| GET | `/api/listings/search?tag=short-film` | Search listings by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Find listings by filmmaker |

## HTTP response handling

- 201 Created: Successful resource creation.
- 200 OK: Successful retrieval or update.
- 400 Bad Request: Invalid input.
- 404 Not Found: Missing resource or owner.
- 409 Conflict: Duplicate contact email.
- Empty searches and lists return an empty JSON array (`[]`).

## Sample API requests

### Create filmmaker profile

POST `/api/profiles`

```json
{
  "name": "Mira Sen",
  "email": "mira@example.test",
  "bio": "Independent documentary filmmaker",
  "tags": ["documentary"]
}
```

### Create film listing

POST `/api/listings`

```json
{
  "title": "Night Market",
  "synopsis": "Short documentary about an evening market",
  "tags": ["short-film"],
  "ownerId": 1
}
```

Use the actual profile ID returned by the first request.

## Testing

The Postman collection is located at:

`postman/Film-Festival-Submission-Portal.postman_collection.json`

The following functionality has been exercised:

- Creating filmmaker profiles and film listings.
- Retrieving all resources and individual resources.
- Searching profiles and listings by tag.
- Finding listings by owner.
- Replacing resources using PUT.
- Partially updating resources using PATCH.
- Duplicate email conflict handling.
- Missing profile and owner handling.
- Invalid input validation.
- Empty search results.
- Database persistence after application restart.

Additional PATCH null-handling and mixed-case duplicate-email cases should be verified separately before marking those specific cases as tested.

## Submission

1. Run `mvn clean install`.
2. Verify the API using Postman.
3. Push the complete project to GitHub.
4. Copy the full commit hash using:

```bash
git rev-parse HEAD
```

5. Submit your official full name, SST email, SST roll number, GitHub repository URL, and full commit hash through the SST Lab 02 submission form.