# Asigurari Backoffice

Spring Boot 3.3 (Java 25) + PostgreSQL + Authentik (OAuth2 Resource Server) + Prometheus + Grafana.

## Prereqs
- Docker Desktop (Windows)
- JDK 25
- Maven (or generate wrapper)

## Build & Run
```powershell
# from project root
mvn -q -DskipTests clean package

docker compose up --build
```
Services:

API: http://localhost:8080/api/users

Authentik: http://localhost:9000

Prometheus: http://localhost:9090

Grafana: http://localhost:3000
(admin/admin)

### Usefully commands
- `docker compose up -d` To apply environment variables, or to rebuild
- `docker compose run --rm worker dump_config` To check if your config has been applied correctly 



To improve/add:
============================
Angular OAuth2 client setup
Backend controllers
DTOs
JPA entities
Dockerfiles
health checks
environment configs
Postman collections
JUnit tests
Grafana dashboards (yes)
Prometheus alerts
