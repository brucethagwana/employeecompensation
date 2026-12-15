![Static Badge](https://img.shields.io/badge/Java-%20%23f89820%20?style=for-the-badge&logo=Java)
![Static Badge](https://img.shields.io/badge/IntelliJ%20IDEA-%230047E4?style=for-the-badge&logo=IntelliJ%20IDEA&logoColor=%23000000&labelColor=%23FFFFFF)
![Static Badge](https://img.shields.io/badge/Spring%20Boot-%236DB33F?style=for-the-badge&logo=Spring%20Boot&labelColor=%23FFFFFF)
![Static Badge](https://img.shields.io/badge/Apache%20Maven-%23C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=%23812878&labelColor=%23FFFFFF)
![Static Badge](https://img.shields.io/badge/git%20-%23F05032?style=for-the-badge&logo=git&labelColor=%23FFFFFF)
![Static Badge](https://img.shields.io/badge/Neo4j-%23014063?style=for-the-badge&logo=Neo4j&logoColor=%23014063&labelColor=%23FFFFFF)
![Static Badge](https://img.shields.io/badge/MongoDB-%2300684A?style=for-the-badge&logo=MongoDB&logoColor=%2300684A&labelColor=%23FFFFFF)
![Mongoose ODM](https://img.shields.io/badge/Mongoose-ODM-800000?style=for-the-badge&logo=mongoose&logoColor=white)
![Static Badge](https://img.shields.io/badge/GraphQL-%23E10098?style=for-the-badge&logo=GraphQL&logoColor=%23E10098&labelColor=%23FFFFFF)
![Apache Kafka](https://img.shields.io/badge/Apache_Kafka-231F20?style=for-the-badge&logo=apachekafka&logoColor=white)
![NestJS](https://img.shields.io/badge/NestJS-E0234E?style=for-the-badge&logo=nestjs&logoColor=white)
![LangGraph](https://img.shields.io/badge/LangGraph-1C3C3C?style=for-the-badge&logo=langchain&logoColor=white)

# Fiscal: Employee Compensation

> **Event-driven Agentic AI and GraphRAG facilitating strategic dialogue, deterministic convergence, and precision reasoning in global tax policy and employee compensation.**

Welcome to **Fiscal**, a production-minded financial and compensation architecture engineered to combine autonomous multi-agent reasoning with formal mathematical guarantees and high-precision levy computation. The platform pairs a **Java / Spring Boot** event-sourced write engine and **Neo4j** graph topology with a **NestJS** AI Read Sidecar (**LangGraph**, **Vercel AI SDK**, **Mongoose**, and **MongoDB Atlas Vector Search**) to deliver auditable, cross-border tax and compensation modeling.

---

## Table of Contents

* [Features](#features)
* [Architecture](#architecture)
  * [Core Architectural Pillars](#core-architectural-pillars)
  * [Mathematical & Precision Guardrails](#mathematical--precision-guardrails)
  * [Project Board & Engineering Governance](#project-board--engineering-governance)
  * [Architectural Resources](#architectural-resources)
* [Getting Started](#getting-started)
  * [Prerequisites](#prerequisites)
* [Installation](#installation)
* [Running the Application](#running-the-application)
* [Usage](#usage)
* [Research & Infrastructure Sponsorship](#research--infrastructure-sponsorship)
* [License](#license)

---

## Features

* **Deterministic GraphRAG & Agentic Tax Reasoning:** Stateful **LangGraph** multi-agent workflows and **Vercel AI SDK** streaming anchored to hard Neo4j graph relationships rather than unconstrained prompt context.
* **Graph Data Science (GDS) Regulatory Intelligence:** Uses **PageRank Centrality** to isolate high-influence tax rules and systemic cost drivers, and **Louvain Community Detection** to group jurisdictional rules into functional clusters.
* **Fixed-Point Monetary Precision:** Eliminates IEEE 754 floating-point drift using scaled `long` micro-unit compute paths and `String`-instantiated `BigDecimal` boundary adapters.
* **Production-Hardened Graph Identity & Traversals:** Uses time-sortable, domain-prefixed keys (`EMP-`, `PAI-<epochMillis>-<4CharHex>`), schema uniqueness constraints, idempotent retry handling, and native graph edges (such as `-[:HAS_BALANCE]->` and `-[:REPORTS_TO]->`).
* **Immutable Event Trail & Schema Evolution:** Captures state transitions as append-only events streamed over **Apache Kafka**, supported by an **Event Upcaster** pipeline for versioned schema migration.
* **Hybrid Read Models & GraphQL:** Combines **MongoDB** / **Mongoose** hybrid read models (structured projections plus vector retrieval) and **GraphQL** with **Neo4j** graph context.

---

## Architecture

To prevent non-deterministic outputs and silent rounding drift in regulatory and payroll systems, **Fiscal** anchors autonomous agent execution to **Command Query Responsibility Segregation (CQRS)**, **Event Sourcing**, **Domain-Driven Design (DDD)**, and formal mathematical invariants.

### Core Architectural Pillars

* **CQRS & Polyglot Persistence:**
  * **Java / Spring Boot Write Side:** Evaluates domain rules, executes precision commands, enforces centralized `WebMvcConfigurer` CORS policies, and publishes domain events to **Apache Kafka**.
  * **NestJS AI Read Sidecar:** Consumes read projections into **MongoDB** via **Mongoose** (including hybrid vector retrieval), executes **Neo4j** graph/GDS queries, orchestrates **LangGraph** state machines and **Vercel AI SDK** streaming, and dispatches validated command events back to **Apache Kafka**.
* **Event Sourcing & Upcaster Pipeline:** Every policy evaluation, payroll adjustment, and levy calculation is recorded as an immutable event, with a chain-of-responsibility **Upcaster** pipeline transforming legacy payloads into current precision schemas without data degradation.
* **Graph Context & Graph Data Science (Neo4j):** Models compensation, balances, benefits, deductions, and multi-jurisdictional tax hierarchies natively in **Neo4j**, keeping business keys (`PAI-...`) distinct from internal database pointers (`<id>` / `elementId`) and applying **PageRank** and **Louvain** to surface high-signal subgraphs for AI agents.

### Mathematical & Precision Guardrails

* **Banach Fixed-Point Contraction (Functional Analysis):** Multi-agent policy refinement loops are modeled as contraction operators over grounded policy states so iterative verification converges deterministically toward a unique fixed point with verifiable node lineage.
* **$\varepsilon$ - $\delta$ Boundary Continuity (Real Analysis):** Progressive tax brackets and clawback thresholds enforce continuity bounds so small compensation deltas ($\delta$) cannot trigger discontinuous liability spikes ($\varepsilon$).
* **Measure-Theoretic Temporal Sourcing:** Multi-cycle payroll streams (weekly, bi-weekly, semi-monthly, monthly) and cross-jurisdictional rule windows are modeled as measurable event intervals supporting point-in-time historical reconstruction.
* **Numerical Error-Bound Enforcers & Scaled Arithmetic:** Runtime error-bound checks guard multi-step summations and currency conversions prior to commit, paired with scaled `long` arithmetic in hot compute paths and `String`-backed `BigDecimal` (using `.compareTo()` rather than `.equals()`) across persistence and API boundaries.

### Project Board & Engineering Governance

Work in this repository is tracked in the **Fiscal: Employee Compensation & Precision Tax Engine** GitHub Project across dedicated views (**Polyglot Kanban**, **Legacy Refactoring Map**, **Precision & Float Track**, and **Event Sourcing & Upcaster**) using custom fields (**Status**, **Legacy Source Class**, **Architectural Layer**, **Precision Risk**, and **Event Version**) alongside issue relationship links (`Blocked by` / `Related to`) and branch/PR rulesets.

### Architectural Resources

For a comprehensive understanding of the design patterns used in this repository:
* **Java Core & Object-Oriented Programming:** [Tim Buchalka's Java Programming Masterclass (Udemy)](https://www.udemy.com/course/java-the-complete-java-developer-course/)
* **CQRS Data Patterns:** [Bob Reselman's illustrated guide to CQRS data patterns (Red Hat)](https://redhat.com/en/blog/illustrated-cqrs)
* **Event Sourcing Fundamentals:** [Martin Fowler's Event Sourcing Article](https://martinfowler.com/eaaDev/EventSourcing.html)
* **Event Driven Architecture Patterns:** [Ben Stopford's Designing Event-Driven Systems (Confluent/O'Reilly)](https://www.confluent.io/designing-event-driven-systems/)

---

## Getting Started

These instructions will get you a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

Ensure you have the following installed and configured:

* **Java Development Kit (JDK):** Version 17 or higher (e.g., OpenJDK).
* **Maven:** Version 3.x.x (for building the Spring Boot application).
* **Node.js & NestJS CLI:** For running the TypeScript / NestJS AI Read Sidecar (`LangGraph`, `Mongoose`, and `Vercel AI SDK` services).
* **Neo4j Database:** A running instance of Neo4j (with Graph Data Science plugin enabled for PageRank and Louvain workflows).
  * You can run it locally, or via Docker:
    ```bash
    docker run --name neo4j -p 7474:7474 -p 7687:7687 -e NEO4J_AUTH=neo4j/password -d neo4j
    ```
* **MongoDB Database:** A running instance of MongoDB (with Atlas Vector Search / hybrid indexing configured for read models).
  * You can run it locally, or via Docker:
    ```bash
    docker run --name mongodb -p 27017:27017 -d mongo
    ```
* **Apache Kafka:** Broker instance for domain and command event streaming.
* **Git:** For repository management and cloning.
* **Optional:** A GraphQL client library or browser interface for querying MongoDB read models.

---

## Installation

```bash
git clone https://github.com/brucethagwana/employeecompensation.git
cd employeecompensation
mvn clean install
```

---

## Running the Application

### 1. Spring Boot Write Engine (Root Repository)

```bash
mvn spring-boot:run
```

### 2. NestJS AI Read Sidecar (Subfolder)

Navigate to the NestJS sidecar directory (containing its own `package.json`), install dependencies, and start the service:

```bash
cd ai-read-sidecar
npm install
npm run start:dev
```

---

## Research & Infrastructure Sponsorship

Independent engineering work on regulatory computation, event-sourced architectures, and high-throughput distributed systems requires sustained research time and dedicated compute infrastructure.

Institutional partners, engineering leaders, and supporters who wish to back this work can contribute via:

* **GitHub Sponsors:** [github.com/sponsors/brucethagwana](https://github.com/sponsors/brucethagwana)
* **Ko-fi:** [ko-fi.com/brucethagwana](https://ko-fi.com/brucethagwana)
* **PayPal:** [paypal.me/BruceThagwana](https://www.paypal.me/BruceThagwana)

---

## Usage

* **Write Commands & Event Streams:** Submit compensation, balance, deduction, and tax levy operations to the Spring Boot write engine and publish/consume domain events via **Apache Kafka** (with legacy schemas transformed through the **Upcaster** pipeline).
* **Read Models & GraphQL:** Query projected compensation and tax read models in **MongoDB** through **GraphQL**.
* **AI Read Sidecar & Graph Workflows:** Call the **NestJS** AI Read Sidecar endpoints to run hybrid **Mongoose** / vector retrieval, execute **Neo4j** Cypher and **GDS** (**PageRank** / **Louvain**) queries, stream **Vercel AI SDK** responses, and run **LangGraph** policy workflows before dispatching approved command events back to **Apache Kafka**.

---

## License

This project is licensed under the [MIT License](https://github.com/brucethagwana/employeecompensation/blob/main/LICENSE) - see the [License](https://github.com/brucethagwana/employeecompensation/blob/main/LICENSE) file for details.
