# Java Production Roadmap (Client-Server, Scheduling & Ops)

Goal: go from core Java fundamentals to building and running a real
production-style service — a client-server app, a scheduled/cron job, and the
operational concerns (logging, config, packaging, resilience) that separate
"it runs on my machine" from "it runs in production."

How to use this roadmap: work top to bottom. Each stage lists concepts + a
practice task. Early stages are small isolated exercises (same pattern as
`sql/` and `java-cp/`); from Stage 4 on, practice tasks build toward one
running application that later stages keep extending — see `project/`.

---

## Stage 0 — Environment Setup
- [ ] Install a JDK (17+ LTS) and a build tool: Maven or Gradle
- [ ] Set up a project skeleton (`mvn archetype:generate` or
      `gradle init --type java-application`)
- [ ] IDE/editor setup: run/debug a `main()`, attach a debugger
- [ ] Dependency management basics: `pom.xml`/`build.gradle`, the local `.m2`/
      Gradle cache, BOMs for version alignment

**Practice:** Stand up a "hello world" Maven (or Gradle) project, add one
dependency (e.g. `commons-lang3`), build and run it from the CLI.

---

## Stage 1 — Core Java Fundamentals
- OOP: classes, interfaces, abstract classes, composition vs inheritance
- Generics, wildcards, bounded type parameters
- The Collections Framework in depth: `List`/`Set`/`Map` implementations and
  their complexity trade-offs
- Exceptions: checked vs unchecked, try-with-resources, custom exceptions
- Functional interfaces, lambdas, method references, the Streams API
- `Optional`, records, sealed interfaces (modern Java idioms)

**Practice:** Model a small domain (e.g. an order/inventory system) with
records + sealed interfaces, process a collection of it with Streams
(filter/map/reduce/groupingBy).

---

## Stage 2 — Concurrency
- `Thread`/`Runnable`/`Callable`, thread lifecycle
- `ExecutorService` and the executor types (fixed, cached, scheduled,
  virtual threads on Java 21+)
- Synchronization: `synchronized`, `volatile`, `java.util.concurrent.locks`
- Concurrent collections (`ConcurrentHashMap`, `CopyOnWriteArrayList`,
  `BlockingQueue`)
- `CompletableFuture` for async composition
- Race conditions, deadlocks, and how to reason about thread safety

**Practice:** Build a small producer/consumer pipeline with a
`BlockingQueue` and a fixed thread pool; then a version using virtual threads.

---

## Stage 3 — I/O & Networking Basics
- `java.io` streams vs `java.nio` channels/buffers
- Raw TCP sockets: `ServerSocket`/`Socket`
- Blocking I/O model and why it doesn't scale past N threads
- Serialization formats for wire data: JSON (Jackson/Gson), vs Java's own
  `Serializable` (and why to avoid the latter)

**Practice:** Build a raw-socket echo server and a client that connects to
it, sends a line, and prints the echoed response.

---

## Stage 4 — Building a Client-Server Application
*(This stage starts `project/client-server/` — the app later stages extend.)*
- Evolve the raw-socket echo server into a tiny HTTP server
  (`com.sun.net.httpserver.HttpServer`) to see what a framework automates
- Move to a real framework: Spring Boot (or Javalin/Micronaut if preferred) —
  REST controllers, request/response mapping, status codes
- Client side: `java.net.http.HttpClient` (built into the JDK) vs
  `RestTemplate`/`WebClient` (Spring)
- API design basics: resource naming, idempotency, status codes, versioning

**Practice:** Build a REST API (e.g. a simple task/todo service) with at
least `GET`/`POST`/`PUT`/`DELETE`, plus a CLI or test client that exercises
every endpoint.

---

## Stage 5 — Persistence
- JDBC fundamentals: `Connection`/`PreparedStatement`/`ResultSet`, why
  prepared statements prevent SQL injection
- Connection pooling (HikariCP) and why you never hand-roll pooling
- Spring Data JPA: entities, repositories, transactions (`@Transactional`)
- Migrations (Flyway/Liquibase) instead of hand-run DDL

**Practice:** Back the Stage 4 API with a real Postgres database (point it at
the `sql/` repo's practice DB, or a fresh schema) via Spring Data JPA, with a
Flyway migration for the schema.

---

## Stage 6 — Scheduling & Cron
- In-JVM scheduling: `Timer`/`TimerTask` (legacy), `ScheduledExecutorService`
  (preferred for simple cases)
- Framework scheduling: Spring's `@Scheduled` (fixed-rate, fixed-delay, cron
  expressions), Quartz for more complex/persistent job scheduling
- OS-level cron invoking a packaged jar vs. an always-on scheduler process —
  trade-offs (simplicity vs. missed-run/overlap handling)
- Idempotency, handling overlapping runs, catching up on missed runs,
  distributed-lock basics if multiple instances could run the same job

**Practice:** Add a scheduled job to the Stage 4/5 app (e.g. "nightly report"
or "clean up stale rows") using Spring `@Scheduled` with a cron expression,
then make it safe to run twice concurrently (a DB-level lock or a
"last run" marker).

---

## Stage 7 — Configuration & Logging
- Externalized configuration: `application.yml`/`.properties`, profiles
  (`dev`/`prod`), env var overrides, secrets handling (never commit secrets)
- SLF4J + Logback: log levels, structured/JSON log output, MDC for
  request/correlation IDs
- Log rotation and where logs go in a real deployment (stdout vs file vs
  log aggregator)

**Practice:** Add structured logging with a correlation ID to every request
in the Stage 4 API; wire up `dev`/`prod` profiles with different log levels
and a prod config that reads secrets from env vars.

---

## Stage 8 — Testing
- JUnit 5: test lifecycle, parameterized tests, assertions
- Mockito: mocking collaborators, verifying interactions
- Integration tests with Testcontainers (spin up a real Postgres for tests)
- Testing the scheduled job and the REST endpoints end-to-end

**Practice:** Unit-test the service layer with Mockito; write one
Testcontainers-based integration test that hits a real Postgres through the
full stack (controller → service → repository → DB).

---

## Stage 9 — Packaging & Deployment
- Building a fat/uber jar (Spring Boot's own plugin, or `maven-shade-plugin`)
- Dockerizing a Java app: base image choice, multi-stage builds, layering for
  cache efficiency
- Running it as a `systemd` service (for non-containerized deployment)
- A minimal CI pipeline (build + test on push)

**Practice:** Write a multi-stage `Dockerfile` for the Stage 4/5/6 app, build
and run the image locally, and wire up a basic CI config (e.g. GitHub
Actions) that builds and runs the test suite.

---

## Stage 10 — Production Hardening & Observability
- Health checks / readiness vs. liveness probes (Spring Actuator)
- Graceful shutdown (draining in-flight requests, stopping the scheduler
  cleanly)
- Metrics via Micrometer (+ a backend like Prometheus), basic dashboards
- Resilience patterns: retries with backoff, timeouts, circuit breakers
  (Resilience4j)
- Basic alerting thresholds (what should page someone vs. just log)

**Practice:** Add Actuator health/readiness endpoints and Micrometer metrics
to the app; wrap one outbound call (e.g. the DB or an external API) with a
timeout + retry + circuit breaker.

---

## Stage 11 — Capstone
Pull every stage together into one small but real production-style service:
- A REST client-server API (Stage 4)
- Backed by a real database with migrations (Stage 5)
- A scheduled job with overlap/idempotency handling (Stage 6)
- Structured logging + externalized config (Stage 7)
- Unit + integration test coverage (Stage 8)
- Dockerized, with CI (Stage 9)
- Health checks, metrics, and at least one resilience pattern (Stage 10)

**Practice:** Ship it — run the full stack locally with `docker compose up`,
hit the API, watch the scheduled job fire, and check the health/metrics
endpoints.

---

## Ongoing: Practice & Depth
- Read production postmortems/incident write-ups (many companies publish
  these) to see which of the above actually bites people.
- Periodically revisit Stage 2 (concurrency) — it's the stage most people
  under-practice and most production bugs come from.
- Once comfortable, explore message queues (Kafka/RabbitMQ) and
  caching (Redis) as natural extensions of the client-server stage.

---

## Suggested Pace
| Week | Focus |
|------|-------|
| 1 | Stage 0–1 (setup, core Java fundamentals) |
| 2 | Stage 2–3 (concurrency, I/O & networking) |
| 3 | Stage 4–5 (client-server app, persistence) |
| 4 | Stage 6–7 (scheduling/cron, config & logging) |
| 5 | Stage 8–9 (testing, packaging & deployment) |
| 6 | Stage 10–11 (hardening/observability, capstone) |

Adjust pace freely — the stage order matters more than the week numbers.
