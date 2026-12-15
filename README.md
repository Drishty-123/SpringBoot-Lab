# DevConnect Group B

Spring Boot API for Developer and Project management.

## Setup

Requirements: Java 17, Maven, PostgreSQL.

Create a PostgreSQL database named `devconnectB`, then set:

```powershell
$env:DB_USERNAME="devconnect_b"
$env:DB_PASSWORD="<database-password>"
.\mvnw.cmd spring-boot:run
```

Do not commit the database password.

## API endpoints

### Developers

- `POST /api/v1/developers` - create
- `GET /api/v1/developers` - list
- `GET /api/v1/developers/{id}` - retrieve
- `PUT /api/v1/developers/{id}` - full update
- `PATCH /api/v1/developers/{id}` - partial update
- `GET /api/v1/developers/search?skill={skill}` - search by skill
- `GET /api/v1/developers/{developerId}/projects` - projects owned by developer

Developer create/full fields: `name`, `email`, `phoneNumber`, `bio`, `city`, `yearsOfExperience`, `gitHubUrl`, `linkedInUrl`, `skills`.
Generated `id`, `createdAt`, and `updatedAt` fields are server controlled.

PATCH changes only fields present in the JSON body. A field with `null` explicitly clears nullable fields; `null` is ignored for required scalar fields such as name, email, phone number, and bio.

### Projects

- `POST /api/v1/projects` - create
- `GET /api/v1/projects` - list
- `GET /api/v1/projects/{id}` - retrieve
- `PUT /api/v1/projects/{id}` - full update
- `PATCH /api/v1/projects/{id}` - partial update
- `GET /api/v1/projects/developer/{developerId}` - projects by developer

Project fields: `title`, `description`, `status`, `ownerId`. Responses add `id`, `ownerName`, `createdAt`, and `updatedAt`. Valid statuses are `OPEN`, `IN_PROGRESS`, `COMPLETED`, and `CANCELLED`.

PUT requires all fields. PATCH changes only fields present; explicit `null` leaves required fields unchanged and clears only nullable/optional fields.

## Verification checklist

- Create and retrieve developer and project records.
- List both resources.
- Full-update and partial-update records; confirm omitted fields remain unchanged.
- Search matching and unknown skills.
- Retrieve projects by owner ID.
- Verify duplicate email/phone and project title conflicts return `409 Conflict`.
- Verify unknown IDs return `404 Not Found`.
- Restart the application and confirm PostgreSQL records persist.
