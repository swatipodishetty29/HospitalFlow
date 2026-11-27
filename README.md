# HospitalFlow — Emergency Bed Allocation

A compact SDE-1 portfolio project demonstrating Java 17, Spring Boot, PostgreSQL, REST-based service-to-service communication and concurrency-safe allocation.

## Services
- Bed Service (8081): bed inventory and atomic allocation.
- Emergency Service (8082): accepts emergency requests and calls Bed Service.
- PostgreSQL: persistent bed inventory.

## Prerequisites
Java 17+, Maven 3.9+, Docker Desktop.

## Start
At project root: `docker compose up -d`
In terminal 1: `cd bed-service && mvn spring-boot:run`
In terminal 2: `cd emergency-service && mvn spring-boot:run`

## Add beds (POST http://localhost:8081/api/beds)
JSON: `{"bedNumber":"ICU-01","type":"ICU"}`
Types: ICU, GENERAL, EMERGENCY. Add a few beds.

## APIs
- GET http://localhost:8081/api/beds
- GET http://localhost:8081/api/beds/available
- POST http://localhost:8081/api/beds
- POST http://localhost:8082/api/emergencies with JSON `{"patientName":"Rahul","severity":"CRITICAL","requiredBedType":"ICU"}`

Bed allocation uses a transaction and PostgreSQL row lock (`FOR UPDATE`) to serialize concurrent allocation attempts for a bed. The demo is not intended for real clinical use.

## GitHub
`git init` then `git add .`, `git commit -m "Build HospitalFlow bed allocation system"`; create an empty GitHub repo and add its remote, then push.
