# NIMBLE OPERATIONS PLATFORM (NOP)

## Project Vision

Build an enterprise-grade internal platform for managing, monitoring, and operating all Nimble client applications from a single portal.

The platform should provide:

* Client Management
* Application Management
* Environment Management
* Team Management
* Service Catalog
* Monitoring
* Logging
* Distributed Tracing
* Alerting
* Incident Management
* Deployment Tracking
* API Registry
* Dependency Mapping
* Knowledge Base
* Reporting
* Kubernetes Visibility
* Future AI Operations

The objective is not to replace Prometheus, Loki, Tempo, or Grafana.

The objective is to build a centralized operational platform that integrates these tools and provides a unified experience for Developers, DevOps, Support Teams, and Managers.

---

# Users

## Manager

Full access.

Responsibilities:

* User Management
* Role Management
* Client Management
* Reporting
* Platform Administration

---

## DevOps

Responsibilities:

* Service Onboarding
* Monitoring Configuration
* Alert Configuration
* Infrastructure Visibility
* Kubernetes Monitoring

---

## Developer

Responsibilities:

* Logs
* Metrics
* Traces
* API Registry
* Service Details

---

## Support

Responsibilities:

* Application Health
* Incidents
* Runbooks
* Alerts
* Client Status

---

# Business Hierarchy

Client
|
Application
|
Environment
|
Service

Example:

Belstar
|
Nimble Loan
|
PROD
|
Payment Service

Everything in the platform should be linked through this hierarchy.

---

# Architecture Principles

1. Service Catalog is the heart of the platform.
2. Observability tools remain external systems.
3. NOP acts as aggregation and governance layer.
4. Keycloak handles authentication and authorization.
5. PostgreSQL stores business metadata.
6. Prometheus stores metrics.
7. Loki stores logs.
8. Tempo stores traces.
9. AlertManager manages alerts.
10. Kubernetes becomes future infrastructure source.

---

# Technology Stack

Frontend

* React
* TypeScript
* Vite
* TanStack Query
* Zustand
* Material UI
* React Router

Backend

* Spring Boot
* Java 21
* Spring Security
* Spring Data JPA
* Flyway
* Redis

Database

* PostgreSQL

Authentication

* Keycloak

Observability

* Prometheus
* Loki
* Tempo
* AlertManager
* OpenTelemetry

Infrastructure

* Docker
* Docker Compose
* Kubernetes

---

# Repository Structure

nop-platform

docs

infra

backend
├── nop-auth-service
├── nop-core-service
└── nop-observability-service

frontend
└── nop-ui

database
├── flyway
├── seeds
└── scripts

k8s

---

# PHASE 0 - Infrastructure Foundation

Goal

Build local platform infrastructure.

Deliverables

* Docker Compose
* PostgreSQL
* Redis
* Keycloak
* Prometheus
* Loki
* Tempo
* Grafana

Learning Outcomes

* Docker Networking
* Containerization
* Observability Basics
* Infrastructure Layer Design

Success Criteria

All services start using docker compose.

---

# PHASE 1 - Authentication & Security

Goal

Implement enterprise authentication.

Deliverables

* nop-auth-service
* Keycloak Integration
* JWT Authentication
* Role Mapping

Roles

* MANAGER
* DEVOPS
* DEVELOPER
* SUPPORT

Learning Outcomes

* OAuth2
* JWT
* Authentication
* Authorization
* RBAC

Success Criteria

Users can login and access only authorized modules.

---

# PHASE 2 - Business Layer

Goal

Create organizational hierarchy.

Modules

* Clients
* Applications
* Environments
* Teams

Learning Outcomes

* Domain Driven Design
* Entity Relationships
* Multi-Tenant Concepts

Success Criteria

Business hierarchy is fully manageable.

---

# PHASE 3 - Service Catalog

Goal

Create central source of truth.

Modules

* Services
* Dependencies
* Ownership
* Contacts

Learning Outcomes

* CMDB Concepts
* Metadata Management
* Service Ownership Models

Success Criteria

All microservices can be registered and managed.

---

# PHASE 4 - Observability Integration

Goal

Integrate monitoring systems.

Modules

* Metrics
* Logs
* Traces

Backend

nop-observability-service

Learning Outcomes

* Backend For Frontend Pattern
* Reactive Programming
* OpenTelemetry
* Observability Architecture

Success Criteria

Metrics, Logs, and Traces are visible in NOP.

---

# PHASE 5 - Unified Dashboard

Goal

Create operational visibility.

Dashboards

* Manager Dashboard
* DevOps Dashboard
* Developer Dashboard
* Support Dashboard

Learning Outcomes

* UI Architecture
* Dashboard Design
* Data Aggregation

Success Criteria

Users have role-based operational views.

---

# PHASE 6 - Alert Management

Goal

Centralized alert visibility.

Modules

* Alert Rules
* Alert History
* Notifications

Learning Outcomes

* Event Driven Systems
* Alerting Patterns

Success Criteria

Alerts are received and displayed.

---

# PHASE 7 - Operations

Goal

Support production operations.

Modules

* Incidents
* Audit Logs
* Notifications

Learning Outcomes

* Incident Management
* Audit Architecture

Success Criteria

Operational workflows are available.

---

# PHASE 8 - Governance

Goal

Improve platform governance.

Modules

* API Registry
* Dependency Map

Learning Outcomes

* API Governance
* System Mapping

Success Criteria

Service relationships are visible.

---

# PHASE 9 - Knowledge Base

Goal

Reduce dependency on developers.

Modules

* Runbooks
* Known Issues
* RCA Documents

Learning Outcomes

* Knowledge Management

Success Criteria

Support teams can self-serve common issues.

---

# PHASE 10 - Enterprise Features

Goal

Enterprise readiness.

Modules

* Deployment Tracking
* Reporting
* Kubernetes Monitoring

Learning Outcomes

* Platform Engineering
* Kubernetes APIs

Success Criteria

Platform is production-ready.

---

# Future AI Roadmap

Phase 11+

* AI Log Analysis
* AI Incident Summary
* AI RCA Generation
* AI Alert Correlation
* AI Capacity Planning

AI should assist operations, not replace architecture.

---

# AI Usage Strategy

Use AI For

* Boilerplate Code
* DTO Generation
* Entity Generation
* Unit Tests
* API Documentation
* React Components
* Flyway Scripts

Do Not Use AI For

* Security Design
* Database Architecture
* Multi-Tenant Architecture
* RBAC Decisions
* Core System Design

AI is an accelerator, not the architect.

---

# Success Definition

Managers can manage clients and applications.

Developers can troubleshoot services.

Support can resolve common issues.

DevOps can monitor systems.

All operational information is available from a single portal.
