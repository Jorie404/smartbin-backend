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