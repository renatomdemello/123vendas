# 123Vendas - Sales API (Prototype)

This is a Spring Boot prototype for the 123Vendas Sales API requested in the admission test.

## Features
- CRUD for sales (Sale, SaleItem, ExternalIdentity)
- Business rules:
  - >4 and <10 items identical -> 10% discount
  - 10..20 items identical -> 20% discount
  - Cannot sell >20 items identical
  - <4 items -> no discount
- JSON structured logs (logstash encoder)
- H2 in-memory DB
- Unit tests covering domain logic

## How to run
Requirements: Java 17, Maven

```bash
mvn clean package
mvn spring-boot:run
```

App will run on `http://localhost:8080`.

## Endpoints
- `POST /api/sales` - create sale
- `GET /api/sales` - list
- `GET /api/sales/{id}` - get
- `PUT /api/sales/{id}` - update
- `POST /api/sales/{id}/cancel` - cancel
- `DELETE /api/sales/{id}` - delete

## Notes on observability
- Logs are JSON structured to ease ingestion in observability tools.
- Domain service is isolated making it easy to instrument and measure execution time.
- You can add Micrometer + Prometheus easily (not included to keep code focused).

## Git Flow & Commit Semantics
- Use `main` for releases and `develop` for work in progress.
- Commits should follow Conventional Commits (feat/, fix/, chore/, test/, docs/).

