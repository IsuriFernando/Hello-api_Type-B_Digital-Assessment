# Hello API

Simple Spring Boot HTTP API:
GET /hello-world?name=alice

Behavior:
- Name missing or empty -> 400 { "error": "Invalid Input" }
- First letter A–M -> 200 { "message": "Hello Alice" }
- First letter N–Z -> 400 { "error": "Invalid Input" }

## How to run
1. Build:
   mvn clean package

2. Run:
   mvn spring-boot:run

3. API test (curl examples):
   curl "http://localhost:8080/hello-world?name=alice"
   curl -i "http://localhost:8080/hello-world?name=nancy"

## How to run tests
   mvn test

## Assumptions
- Name is trimmed; empty or whitespace-only considered invalid.
- Case-insensitive comparison for first letter.

## Notes
- Implemented using Spring Boot and JUnit (MockMvc).
