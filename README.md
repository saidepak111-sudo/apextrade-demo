# ApexTrade 🚀

A high-performance, resilient, and secure FinTech distributed platform built with **Java 21**, **Spring Boot 3.x**, and **Spring Cloud**. ApexTrade replicates a real-world stock trading system where users configure stock price targets that trigger automatic, secure trade execution the moment they're hit.

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=flat-square&logo=spring)
![Kafka](https://img.shields.io/badge/Apache%20Kafka-Event%20Driven-black?style=flat-square&logo=apachekafka)
![License](https://img.shields.io/badge/license-MIT-blue?style=flat-square)

---

## 🏗️ System Architecture

The project follows a domain-driven microservices architecture, with each service operating within its own isolated boundary and scaling independently.

```
                            ┌──────────────────┐
                            │   API GATEWAY     │
                            │  (Routing + Auth) │
                            └─────────┬─────────┘
                                      │
                  ┌───────────────────┼───────────────────┐
                  │                   │                   │
          ┌───────▼──────┐    ┌───────▼───────┐   ┌───────▼───────┐
          │ USER-SERVICE │    │ ORDER-SERVICE │    │ STOCK-SERVICE │
          └───────┬──────┘    └───────┬───────┘    └───────┬───────┘
                  │                   │                    │
                  └─────────┬─────────┴──────────┬─────────┘
                             │  Service Discovery │
                     ┌───────▼────────┐           │ Kafka Events
                     │ SERVICE-REGISTRY│           │ (afterCommit)
                     │    (Eureka)     │           ▼
                     └────────────────┘    ┌───────────────┐
                                            │ MAIL-SERVICE  │
                                            └───────────────┘
```

| Service | Responsibility |
|---|---|
| **API-Gateway** | Single entry point for all client traffic — routing, cross-cutting concerns, and edge-level reactive authentication |
| **Service-Registry (Eureka)** | Dynamic service discovery, letting downstream microservices locate each other without hardcoded network paths |
| **User-Service** | Manages user profiles, credentials, and portfolios |
| **Order-Service** | Handles the lifecycle of buying, updating, and executing pending stock orders |
| **Stock-Service** | Polls/streams real-time market prices and evaluates target-hit conditions |
| **Mail-Service** | Isolated asynchronous worker dedicated to dispatching transaction notifications |

---

## ⚡ Technical Core Highlights

### 1. Hybrid Communication (Sync + Async)
The system splits communication paths based on data criticality:
- **The Fast Path (Synchronous OpenFeign):** When a target price triggers, `ORDER-SERVICE` completes database operations and portfolio holding updates instantly via **OpenFeign/RestClient**, ensuring transactional atomicity with zero lag.
- **The Background Path (Asynchronous Apache Kafka):** Non-critical side effects (like email confirmation receipts) are offloaded as events to **Apache Kafka**. A lagging mail server never impacts trade execution speed.

### 2. Secure Distributed Authentication (JWT Propagation)
- Implements **stateless distributed security**, with validation handled via reactive filters at the API Gateway.
- Outbound OpenFeign calls use a custom `RequestInterceptor` to extract the active JWT bearer token from the incoming request's execution context (`ThreadLocal`) and inject it into downstream outbound headers — keeping all internal APIs authenticated.

### 3. Fault-Tolerant Distributed Pipelines
- Uses Spring's `TransactionSynchronizationManager` to monitor database transaction states.
- Kafka event publishing is deferred until **afterCommit** verification, ensuring that if a local DB transaction rolls back, no phantom notification messages ever reach the broker.

---

## 🛠️ Tech Stack

| Category | Technologies |
|---|---|
| **Backend** | Java 21, Spring Boot 3.x, Spring Cloud (Gateway, Eureka) |
| **Event Broker** | Apache Kafka (Jackson JSON Serialization/Deserialization) |
| **Database** | Spring Data JPA, PostgreSQL / MySQL |
| **Inter-Service IPC** | OpenFeign / RestClient |
| **Security** | Spring Security, JWT |
| **Utilities** | Lombok, Jakarta Mail |

---

## 📂 Project Structure

```
apextrade/
├── api-gateway/
├── service-registry/
├── user-service/
├── order-service/
├── stock-service/
├── mail-service/
└── README.md
```

---

## ⚙️ Getting Started

### Prerequisites
- Java 21 LTS installed
- Apache Kafka running locally or via Docker (`localhost:9092`)
- PostgreSQL or MySQL instance
- An active SMTP mail server configuration (for Mail-Service)

### Running the Services

Start the infrastructure and domain components in this order:

```bash
# 1. Service Registry (Eureka Server)
cd service-registry && ./mvnw spring-boot:run

# 2. API Gateway
cd api-gateway && ./mvnw spring-boot:run

# 3. Domain microservices (can be run in parallel)
cd user-service && ./mvnw spring-boot:run
cd order-service && ./mvnw spring-boot:run
cd stock-service && ./mvnw spring-boot:run
cd mail-service && ./mvnw spring-boot:run
```

> 💡 Each service should be started only after the Service Registry is up, so it can register itself correctly.

---

## 🗺️ Roadmap

- [ ] Dockerize all services with a unified `docker-compose.yml`
- [ ] Add centralized logging (ELK / Loki)
- [ ] Add distributed tracing dashboards (Zipkin)
- [ ] Circuit breaker dashboards via Resilience4j
- [ ] CI/CD pipeline with GitHub Actions

---

## 👤 Author

**Sai Deepak**
[GitHub Profile](https://github.com/saidepak111-sudo)
