<div align="center">

# 🚘 Car Showroom · Backend Platform

**A Java 21 / Spring Boot multi-service backend for car dealership and inventory workflows.**

![Java](https://img.shields.io/badge/Java_21-1f1738?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.5-5b21b6?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-312e81?style=for-the-badge&logo=postgresql&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-7c3aed?style=for-the-badge&logo=rabbitmq&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-4c1d95?style=for-the-badge&logo=docker&logoColor=white)

</div>

## Overview

Car Showroom is a backend application modelling the workflows of a car dealership. It combines vehicle catalogue and configuration management, available and custom orders, test-drive requests, inventory and parts management, and role-based access control.

The codebase is organised as two Spring Boot services with shared event and gRPC contracts.

## Architecture

```mermaid
flowchart LR
    C[API clients] --> O[Order Service]
    C --> S[Storage Service]
    O --> OP[(Order PostgreSQL)]
    S --> SP[(Storage PostgreSQL)]
    O <-->|gRPC| S
    O <-->|Events| R[RabbitMQ]
    S <-->|Events| R
    K[Keycloak] -. JWT authentication .-> O
    K -. JWT authentication .-> S
```

| Module | Responsibility |
| --- | --- |
| `order-service` | Dealership domain, catalogue, car configurations, orders, test-drive requests, REST API and security |
| `storage-service` | Vehicle and parts inventory, assembly orders, REST API and gRPC server |
| `common-events` | Shared event classes and Protobuf / gRPC contracts |

## What is implemented

- REST controllers for cars, models, configurations, parts, orders, users and test drives
- Separate inventory service, communicating with the order service via gRPC
- Asynchronous order workflow integration using RabbitMQ
- Outbox and processed-event persistence classes for messaging workflows
- Spring Security OAuth2 resource server integration with Keycloak
- PostgreSQL persistence with Spring Data JPA and Liquibase migrations
- DTO mapping with MapStruct
- OpenAPI/Swagger UI dependencies and application configuration
- JUnit-based tests and Testcontainers integration-test setup

## Technology stack

**Language & framework:** Java 21, Spring Boot 3.5, Spring Data JPA, Spring Security  
**Data:** PostgreSQL 16, Liquibase  
**Communication:** REST, gRPC, Protocol Buffers, RabbitMQ  
**Infrastructure:** Docker Compose, Gradle, Keycloak  
**Testing:** JUnit 5, Spring Boot Test, Testcontainers

## Getting started

### Prerequisites

- JDK 21
- Docker and Docker Compose

### Build

```bash
./gradlew :order-service:bootJar :storage-service:bootJar
```

On Windows use `gradlew.bat` instead of `./gradlew`.

### Start local infrastructure and services

```bash
docker compose up --build
```

The Docker Compose configuration defines PostgreSQL instances, RabbitMQ, Keycloak, `order-service`, and `storage-service`. Current default local ports:

| Service | Port |
| --- | --- |
| Order API | `8080` |
| Storage API | `8082` |
| Storage gRPC | `9090` |
| Keycloak | `8081` |
| RabbitMQ management | `15672` |
| Order PostgreSQL | `5433` |
| Storage PostgreSQL | `5434` |

> **Local development note:** The checked-in configuration contains example/default development credentials. Change them before deployment or exposing services. Keycloak realm and client configuration may require additional setup; a complete clean-machine startup has not been verified.

## Selected API routes

| Service | Examples |
| --- | --- |
| Order | `/db/cars`, `/db/models`, `/db/configurations`, `/db/custom-orders`, `/db/test-drive-requests` |
| Storage | `/api/storage/cars`, `/api/storage/parts`, `/api/assembly-orders` |

Authentication may be required. See the controllers for supported HTTP methods and request payloads.

## Tests

```bash
./gradlew test
```

Integration tests may require a running Docker daemon. Tests have not been executed as part of this README preparation.

## Development status

The repository documents the current implementation. Production hardening, secret management and deployment validation are not yet complete.
