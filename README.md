# TravelSphere 🌍

**A modern tourism discovery platform** — explore destinations, build trips, and share reviews.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 3.5.0, Java 21 |
| UI | Vaadin 24 |
| Database | PostgreSQL 16 + PostGIS |
| Cache | Redis 7 |
| Auth | JWT (JJWT) + Spring Security |
| Migration | Flyway |
| API Docs | SpringDoc OpenAPI 3 |
| Build | Maven 3.9 (wrapper included) |
| CI | GitHub Actions |
| Container | Docker + Docker Compose |

---

## Quick Start

### Prerequisites
- Java 21+
- Docker & Docker Compose
- Maven 3.9+ (or use `./mvnw`)

### 1. Clone & configure
```bash
git clone https://github.com/your-org/travelsphere.git
cd travelsphere
cp .env.example .env
# Edit .env with your secrets
```

### 2. Start infrastructure
```bash
docker-compose up -d
```

### 3. Run backend
```bash
cd backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### 4. Access
- API: http://localhost:8080/api
- Swagger UI: http://localhost:8080/swagger-ui.html
- Actuator: http://localhost:8080/actuator

---

## Project Structure
```
travelsphere/
├── backend/                  # Spring Boot application
│   ├── src/main/java/com/travelsphere/
│   │   ├── config/           # Security, JWT, CORS, OpenAPI configs
│   │   ├── common/           # Shared utilities, exception handling
│   │   ├── domain/           # Entities & repositories (future phases)
│   │   └── api/              # REST controllers (future phases)
│   └── src/main/resources/
│       ├── db/migration/     # Flyway SQL scripts
│       └── application*.yml  # Environment configs
├── frontend/                 # (Future phase — React/Vaadin)
├── docker-compose.yml        # PostgreSQL + PostGIS + Redis
├── .github/workflows/        # GitHub Actions CI
└── docs/                     # Architecture & design docs
```

---

## Environment Variables

See [`.env.example`](.env.example) for all required variables.

---

## Running Tests
```bash
cd backend
./mvnw test
```

Testcontainers is used for integration tests — Docker must be running.

---

## Documentation
- [Architecture](ARCHITECTURE.md)
- [Project Progress](PROJECT_PROGRESS.md)
- [Testing Report](TESTING_REPORT.md)
- API Docs: http://localhost:8080/swagger-ui.html (when running)

---

## License
MIT
