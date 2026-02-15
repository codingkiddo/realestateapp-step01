# RealEstateApp (Step 0–1) — Infra + Auth + Users + Gateway (Local)

Step 0–1 starter for building an app like NoBroker / Housing / MagicBricks:
- Infra via Docker Compose (PostGIS, Redis, Keycloak)
- API Gateway (Spring Cloud Gateway) validating Keycloak JWTs
- Users Service (Spring Boot + Postgres + Flyway)
  - GET /users/me
  - PUT /users/me/profile

## Prereqs
- Docker + Docker Compose
- Java 21
- Maven 3.9+

## 1) Start infrastructure
```bash
docker compose -f infra/docker-compose.yml up -d
```

Keycloak UI: http://localhost:8080 (admin/admin)

## 2) Run the apps (host)
Terminal 1:
```bash
cd backend/api-gateway
mvn -q spring-boot:run
```

Terminal 2:
```bash
cd backend/users-service
mvn -q spring-boot:run
```

Gateway: http://localhost:8081

## 3) Get token (demo user)
```bash
bash scripts/get-token.sh
```

Demo user:
- buyer1 / buyer1

## 4) Call APIs via gateway
```bash
TOKEN="$(bash scripts/get-token.sh | tail -n 1)"
curl -sS http://localhost:8081/users/me -H "Authorization: Bearer $TOKEN" | jq
```

Update profile:
```bash
curl -sS -X PUT http://localhost:8081/users/me/profile \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"fullName":"Buyer One","city":"Bengaluru","languages":["en","kn"],"preferencesJson":"{\"budget\":\"50L\"}"}' | jq
```
