# springboot-starter-template

Minimal **Spring Boot 3** (Java 21, Maven) microservice starter you can extend into a real service. Includes sensible defaults and operational scaffolding so you can ship faster.

## What it gives you
- **API skeleton** with `/health` and a sample `/example`
- **Actuator** liveness/readiness + Prometheus scrape endpoint
- **Structured JSON logging** + request/correlation IDs
- **Security toggle** (JWT resource server when enabled)
- **Zookeeper integration** (Curator) with env-specific config
- **Containerization** (Jib) + **K8s deploy** scaffolding (Helm + ArgoCD)

## Run locally (dev)
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
curl -s http://localhost:8080/health | jq
```

## Build
```bash
./mvnw clean verify
```

## What you can plug in next
- **Auth**: configure `JwtDecoder` or switch to session/API key
- **Config**: move secrets to Vault/SSM and wire `config.import`
- **Observability**: point OTLP exporter to your collector
- **Persistence**: add Postgres/Redis and expose repositories
- **Messaging**: Kafka/RabbitMQ with health checks
- **Caching**: Caffeine/Redis cache with metrics
- **CI/CD**: add pipelines to build/push image + deploy Helm
