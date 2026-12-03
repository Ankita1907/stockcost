# StockCost

An inventory costing engine inspired by Oracle Cost Management, built as event-driven microservices.

| Service | Port | Responsibility |
|---|---|---|
| inventory-service | 8081 | Organizations, subinventories, items, receipts/issues, ledger, on-hand |
| cost-service | 8082 | Weighted average cost, valuation, period close, reconciliation *(coming)* |

**Stack:** Java 21, Spring Boot 4, PostgreSQL, Flyway, Kafka *(coming)*, Docker, Kubernetes *(coming)*

## Run locally

```
docker compose up -d                 # start Postgres (port 5433)
cd inventory-service
./mvnw spring-boot:run               # Windows: mvnw.cmd spring-boot:run
```

Check: http://localhost:8081/actuator/health should show `{"status":"UP"}`.
