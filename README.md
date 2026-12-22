# SmartBin Backend

I made this small Java backend to manage smart bins. It has a REST API to create, list, find, and update bins.

A bin needs collection when its fill level is at least 80% or its weight is at least 48 kg. The data is stored in memory, so it resets when the application stops.

## Requirements

- JDK 21
- Maven 3.6.3 or later

## Build

```bash
mvn clean package
```

## Test

```bash
mvn test
```

## Run

```bash
java -jar target/smartbin-backend-1.0.0.jar
```

The API runs at `http://localhost:8080`.

## API examples

Create a bin:

```bash
curl -i -X POST http://localhost:8080/api/bins \
  -H 'Content-Type: application/json' \
  -d '{"id":"BIN-001","fillLevel":85,"weight":30}'
```

List all bins:

```bash
curl http://localhost:8080/api/bins
```

Find one bin:

```bash
curl http://localhost:8080/api/bins/BIN-001
```

Update a bin:

```bash
curl -i -X PUT http://localhost:8080/api/bins/BIN-001 \
  -H 'Content-Type: application/json' \
  -d '{"id":"BIN-001","fillLevel":40,"weight":20}'
```

## Code checks

Run Checkstyle:

```bash
mvn checkstyle:check
```

To run Checkstyle before each Git commit, install pre-commit and the hook:

```bash
pipx install pre-commit
pre-commit install
```

To run the hook manually on all files:

```bash
pre-commit run --all-files
```

## Docker Deployment (Lecture 6–7)

### Architecture

The application runs as two Docker containers:

- **Backend:** A Spring Boot REST API for managing smart bins.
- **Frontend:** An Nginx server hosting a dashboard built with HTML, CSS and JavaScript.

Both services communicate through the default Docker Compose network. Nginx forwards `/api/` requests to `backend:8080`.

The backend uses a multi-stage Docker build. Maven compiles the source code, runs unit tests and packages the application. The final image contains only the Java runtime and the executable JAR.

### Prerequisites

- Git
- Docker Engine
- Docker Compose v2

No local Java or Maven installation is required.

### Build and Run

Clone the repository:

```bash
git clone https://github.com/Jorie404/smartbin-backend.git
cd smartbin-backend
```

Build and start both services:

```bash
docker compose up --build -d
```

Check the container status:

```bash
docker compose ps
```

Access the application:

- Frontend: http://localhost:8081
- Backend API: http://localhost:8080/api/bins

### Test the Application

The backend initially contains no bins. Create three sample bins:

```bash
curl -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"id":"BIN-001","fillLevel":40,"weight":20}'

curl -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"id":"BIN-002","fillLevel":85,"weight":30}'

curl -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"id":"BIN-003","fillLevel":55,"weight":49}'
```

Open the dashboard and click **Refresh**.

BIN-001 has a normal status. BIN-002 requires collection due to its fill level. BIN-003 requires collection due to its weight.

Check the API through the Nginx reverse proxy:

```bash
curl http://localhost:8081/api/bins
```

Update BIN-002:

```bash
curl -X PUT http://localhost:8080/api/bins/BIN-002 \
  -H "Content-Type: application/json" \
  -d '{"id":"BIN-002","fillLevel":10,"weight":5}'
```

Refresh the dashboard. The fill level, weight and collection status of BIN-002 should change.

### Stop the Application

```bash
docker compose down
```

The backend stores data in memory. All bin data is lost when the backend container is restarted.
