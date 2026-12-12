# autopilot-springboot-demo

Java 21 + Spring Boot 3.3.5 REST API demo for AutoPilot.

## Endpoints
- `GET /` — Service metadata
- `GET /api/hello` — Greeting response
- `GET /api/status` — Status & item count
- `GET /api/items`, `POST /api/items`, `DELETE /api/items/{id}` — In-memory CRUD
- `GET /actuator/health` — Health check (`{"status":"UP"}`)

## Local Run
`./mvnw spring-boot:run` (port `8080`)

## Docker
`docker build -t autopilot-springboot-demo .`
`docker run -p 8080:8080 autopilot-springboot-demo`
