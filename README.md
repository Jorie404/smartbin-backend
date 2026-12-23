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

## Docker Deployment (Lecture 6)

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


## Application Observability (Lecture 7)

The SmartBin application from Lecture 6 is extended with Prometheus metrics, structured JSON logging and Grafana dashboards.

### 1. Monitoring Architecture

The Docker Compose stack contains four services:

- Backend: Spring Boot REST API and metrics endpoint.
- Frontend: existing SmartBin web dashboard.
- Prometheus: collects backend metrics every 5 seconds.
- Grafana: visualizes metrics using a provisioned Prometheus data source.

The frontend from Lecture 6 is retained. All four services are managed by a single Compose file.

### 2. Deployment

Start the complete stack:

```bash
docker compose up --build -d
docker compose ps
```

| Service | URL |
|---|---|
| SmartBin frontend | http://localhost:8081 |
| Backend API | http://localhost:8080/api/bins |
| Metrics endpoint | http://localhost:8080/metrics |
| Prometheus | http://localhost:9090 |
| Grafana | http://localhost:3000 |

The Grafana data source and dashboard are automatically provisioned from configuration files.

### 3. Prometheus Metrics

The application exposes three main types of metrics:

- `http_server_requests_seconds_count`: HTTP request count by endpoint, method and status.
- `http_server_requests_seconds_bucket`: request duration histogram.
- `smartbin_collection_required`: number of bins requiring collection.

Check the metrics:

```bash
curl http://localhost:8080/metrics
```

Instrumentation commit:
https://github.com/Jorie404/smartbin-backend/commit/6b09af8354606ed399e523912639e27acd060eba

### 4. Structured Logging

Application logs are written in JSON format. Each log contains a timestamp, level, message and trace_id.

A unique trace ID is generated for each HTTP request and shared by all logs produced during that request. It is also returned in the X-Trace-Id response header. System logs use "system" as their trace ID.

Check the logs:

```bash
docker logs "$(docker compose ps -q backend)" 2>&1 | jq '.'
```

### 5. Grafana Dashboard

The exported dashboard is available in `grafana-dashboard.json`.

It contains five panels:

- Request Rate
- Request Latency (p50 & p95)
- Bins Requiring Collection
- HTTP Error Rate
- Application Health

The dashboard is automatically loaded when Grafana starts.

### 6. Failure Detection

A dedicated demonstration endpoint returns HTTP 500 to simulate an application failure. It is enabled through the SMARTBIN_DEMO_ENABLED environment variable.

```bash
curl -i http://localhost:8080/api/demo/failure
```

Repeated requests to this endpoint increase the HTTP error rate. The failed requests can also be identified in the JSON logs using their trace IDs.

To simulate application unavailability:

```bash
docker compose stop backend
```

Prometheus detects the unavailable target, and Grafana displays the DOWN status.

Restore the application:

```bash
docker compose start backend
```

The demonstration video and screenshots provide evidence of the monitoring and failure detection results.

### 7. Shutdown

```bash
docker compose down
```

Bin data is stored in memory and is lost when the backend restarts.
