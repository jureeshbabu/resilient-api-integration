# Resilient API Integration

Spring Boot 2.7 (Java 8) service that calls a downstream product service through **OpenFeign**, protected by **Resilience4j** circuit breaker, retry and time limiter, with a safe fallback response.

## Architecture
```mermaid
flowchart LR
  Client -->|GET /api/products/{id}| API[This service :8080]
  API -->|OpenFeign + Retry x3| Downstream[Downstream service :8081]
  API -.->|failure / open circuit| Fallback[Fallback response]
  API -.-> Actuator[/actuator/health circuit breakers/]
```

## Resilience configuration (`application.yml`)
- **Circuit breaker:** sliding window 10, min 5 calls, opens at 50% failures, 10s open, 3 half-open calls
- **Retry:** 3 attempts, 500ms wait (transient failures only in practice — see note)
- **Time limiter:** 3s on the async endpoint; Feign connect/read timeouts 2s/3s
- **Fallback:** returns `{"id":<id>,"name":"Product unavailable - please retry later","price":0.0,"source":"fallback"}` with HTTP 200 so callers degrade gracefully

> Interview note: retrying non-idempotent calls can duplicate side effects; this demo wraps a safe GET. In production, restrict retries to idempotent operations and exclude 4xx/business errors from the breaker.

## Endpoints
| Method | Path | Description |
|---|---|---|
| GET | `/api/products/{id}` | Product via Feign + breaker/retry/fallback |
| GET | `/api/products/{id}/async` | Same, with time limiter |
| GET | `/actuator/health` | Health incl. circuit breaker state |

Downstream URL is configured with `DOWNSTREAM_BASE_URL` (default `http://localhost:8081`) — no secrets in code.

## Run & test
```bash
mvn test        # downstream client is mocked; fallback path is tested
DOWNSTREAM_BASE_URL=http://localhost:8081 mvn spring-boot:run
docker build -t resilient-api . && docker run -p 8080:8080 -e DOWNSTREAM_BASE_URL=http://host.docker.internal:8081 resilient-api
```
Postman collection: `postman/resilient-api-integration.postman_collection.json`

## Author
Kolli Jureesh Babu — Java Backend Developer, Hyderabad.
