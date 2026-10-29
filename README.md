# SmartBin Backend

This project is a small Java backend for managing smart bins. I created it to practise Maven build automation as part of the TFSD course.

## Features

- Create and list smart bins
- Retrieve a bin by its ID
- Update fill level and weight
- Check whether a bin needs collection
- Validate input data

A bin needs collection when its fill level reaches 80% or its weight reaches 48 kg. Data is stored in memory and is reset when the application restarts.

## Requirements

- JDK 21
- Maven 3.6.3 or later

## Build

Run this command from the project root:

    mvn clean package

## Test

    mvn test

## Run

    java -jar target/smartbin-backend-1.0.0.jar

The API is available at http://localhost:8080.

## API examples

Create a bin:

    curl -X POST http://localhost:8080/api/bins -H "Content-Type: application/json" -d '{"id":"BIN-001","fillLevel":85,"weight":30}'

List all bins:

    curl http://localhost:8080/api/bins

Retrieve a bin:

    curl http://localhost:8080/api/bins/BIN-001

Update a bin:

    curl -X PUT http://localhost:8080/api/bins/BIN-001 -H "Content-Type: application/json" -d '{"id":"BIN-001","fillLevel":40,"weight":20}'

## Build configuration

The Maven configuration is defined in pom.xml. The project version is 1.0.0, Java 21 is used for compilation, Spring Web provides the REST API, and the Spring Boot Maven Plugin packages the application as an executable JAR.
