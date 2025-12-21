# Synthetic Microservices Demo for Codex Training

## Overview

This repository contains a **fully synthetic microservices-based application** created exclusively for **OpenAI Codex training and demonstrations**.

The purpose of this project is to mimic a real-world enterprise setup while remaining **safe, non-production, and free of any customer or proprietary data**.

---
## Required Tools

The following tools must be installed before running the training demo:

- Docker Desktop
- Java 17 (Temurin / OpenJDK recommended)
- Maven
- Node.js and npm
- Git
- kubectl
- Codex CLI

## Verify installations using:

docker --version  
java --version  
mvn --version  
node --version  
npm --version  
kubectl version --client  
codex --version


## Microservices Included

- customer-service
- employee-service
- inventory-service
- order-service
- payment-service
- product-catalog-service
- H2 database (Docker)

---

## System Architecture

Below is the high-level architecture of the synthetic microservices application.

All services connect **directly to the H2 database**.  
There is **no inter-service communication**, by design.

![Architecture Diagram](assets/Arch_Diagram.png)

---

## Project Structure

```
Training_CodeBase/
├── microservices/
│   ├── customer-service/
│   ├── employee-service/
│   ├── inventory-service/
│   ├── order-service/
│   ├── payment-service/
│   ├── product-catalog-service/
│   └── database/
├── k8s/
├── helm/
├── cicd/
├── failures/
├── docker-compose.yml
├── .env
└── README.md
```




---

## Running the Application

docker compose build
docker compose up

## Kubernetes Deployment

Apply the provided manifests to run everything inside a cluster:

```bash
kubectl apply -f k8s/
```

The folder includes deployments and services for the H2 database plus each microservice, using the same ports and datasource URL as the Docker Compose configuration.

## Helm Chart

To manage the full stack with Helm, install the bundled chart:

```bash
helm install synthetic-microservices ./helm --create-namespace --namespace synthetic-demo
```

Override `helm/values.yaml` to point to your published container images or to adjust replica counts, service types, or datasource settings before installing or upgrading the release.

## Example Test Endpoint

Once all services are running, test the Product Catalog service:

http://localhost:8082/products

## Expected Response

[]


## Environment Configuration

.env (synthetic only)

DB_HOST=h2db  
DB_PORT=9092  
DB_USER=sa  
DB_PASSWORD=pass123


## Placeholder Configuration Files

The following YAML files exist as placeholders for Codex:

- application-dev.yml
- application-qa.yml
- application-uat.yml
- application-prod.yml

## Failing YAML Files

The `/failures` folder contains intentionally broken YAML files to demonstrate Codex auto-fix capabilities:

- Wrong apiVersion
- Invalid indentation
- Missing selectors


## Important Notes

- This is a fully synthetic codebase created only for training.
- No customer, production, or sensitive data is used.
- All configuration values are placeholders.
- The database uses H2 running in Docker for simplicity.
- The project structure is intentionally standardized to help Codex generate:
  - Kubernetes manifests
  - Helm charts
  - CI/CD pipelines
- The failures folder contains intentionally broken YAML files for demonstrating Codex auto-fix capabilities.
