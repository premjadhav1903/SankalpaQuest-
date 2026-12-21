# SankalpaQuest Backend Starter

Backend scaffold for Maharashtra State Board SSC Class 10 and HSC Classes 11–12.

## Stack
- Java 21, Spring Boot 4.1.3
- PostgreSQL, Spring JDBC, Flyway

## Run locally
1. Install Java 21, Maven and Docker.
2. Run `docker compose up -d` from this folder.
3. Run `mvn spring-boot:run`.
4. Health check: `http://localhost:8080/api/health`

## Initial endpoints
- `GET /api/health`
- `GET /api/boards`
- `GET /api/classes?boardCode=MSBSHSE`
- `GET /api/streams?classNumber=11`
- `GET /api/subjects?classNumber=10`
- `GET /api/chapters?subjectId=1`
- `GET /api/questions?chapterId=1&page=0&size=20`
- `GET /api/questions/{id}`
- `GET /api/questions/{id}/solution`

This is an initial scaffold, not production-ready. Authentication, admin CRUD, PDF extraction, review/publish workflow, tests, and deployment hardening remain to be implemented.
