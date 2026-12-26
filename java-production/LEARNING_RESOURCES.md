# Learning Resources — java-production

You already know backend development (Go), so this isn't "what is a REST
API" — it's "how does Java/Spring do the things you already know how to
do in Go." Each stage below points at resources for the Java/Spring-
specific idioms, not the underlying backend concepts.

Read a stage's resources before (or alongside) working through
`project/client-server/`'s corresponding increment — see that project's
README for exactly what was built at each stage.

## Stage 0 — Environment Setup

- **[Spring Boot official "Getting Started" guide](https://spring.io/guides/gs/spring-boot)**
- **[Maven in 5 Minutes](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)**
  — roughly Maven's answer to `go.mod`/`go build`, but XML-configured and
  with a plugin ecosystem instead of a single toolchain binary.

## Stage 1 — Core Java Fundamentals

- **Coding with John** (YouTube) — "Generics Explained", "Interfaces",
  "Java Streams", "Optional Class" — short, concept-only videos.
- Baeldung: "Java 8 Streams" and "Guide to Java 8's Optional" — the
  closest Java gets to Go's simplicity, but a very different mechanism
  (functional pipelines vs. explicit loops and `if err != nil`).
- Oracle's official OOP trail (from the java-cp primer) if classes/
  interfaces/inheritance are still unfamiliar.

## Stage 2 — Concurrency

This is the stage most worth slowing down for — Java's concurrency model
(threads + locks + the `java.util.concurrent` package) is a genuinely
different mental model from goroutines + channels, not just different
syntax for the same idea.

- **"Java Concurrency in Practice" by Brian Goetz** (book) — the
  canonical text on this subject; read at least the first 3-4 chapters
  before this stage. Worth buying or borrowing.
- **[Jenkov's Java Concurrency tutorials](https://jenkov.com/tutorials/java-concurrency/index.html)**
  — thorough, free, written tutorials; a great companion while actually
  doing the exercises (good on `synchronized`, locks, `ExecutorService`,
  `CompletableFuture`).
- Coding with John — "ExecutorService", "CompletableFuture" videos for a
  quick practical on-ramp before the deeper material above.

## Stage 3 — I/O & Networking Basics

- Baeldung: "A Guide to Java Sockets", "Guide to `java.net.http.HttpClient`"
- Oracle's official Networking trail (docs.oracle.com/javase/tutorial/networking)

## Stage 4 — Building a Client-Server Application

- **[Spring official guide: "Building a RESTful Web Service"](https://spring.io/guides/gs/rest-service)**
- **Amigoscode** (YouTube) — "Spring Boot for Beginners" full course;
  builds a REST API from scratch and closely matches this stage's shape.
- Baeldung's REST API design articles — status codes, idempotency,
  resource naming/versioning (the same design choices already documented
  in `TaskController`'s Javadoc).

## Stage 5 — Persistence

- **[Spring official guide: "Accessing Data with JPA"](https://spring.io/guides/gs/accessing-data-jpa)**
- Baeldung's Spring Data JPA series — large, comprehensive, covers
  everything from basic repositories to query derivation to `@Transactional`
  semantics.
- **[Flyway's "Getting Started" docs](https://documentation.red-gate.com/fd)**
  — explains why migrations are versioned, immutable SQL files rather
  than `ddl-auto: update`.
- **Java Brains** (YouTube) — "Spring Data JPA" playlist, a deeper dive
  on the ORM mechanics (entity lifecycle, lazy loading, the N+1 problem).

## Stage 6 — Scheduling & Cron

- **[Spring official guide: "Scheduling Tasks"](https://spring.io/guides/gs/scheduling-tasks)**
- Baeldung: "Guide to Spring's `@Scheduled`", and search "Baeldung
  PostgreSQL advisory locks" for the distributed-locking half of this
  stage.
- Postgres's own docs, "Explicit Locking" chapter — the authoritative
  source on what `pg_try_advisory_xact_lock` actually does.

## Stage 7 — Configuration & Logging

- Spring's official reference docs: "Externalized Configuration"
  (docs.spring.io — search that exact phrase for the current version).
- Baeldung: "Spring Profiles", "Logging in Spring Boot"
- **[Logback's MDC manual](https://logback.qos.ch/manual/mdc.html)** —
  directly explains the mechanism behind `CorrelationIdFilter`.

## Stage 8 — Testing

- Baeldung's Mockito series, JUnit 5 guide, and Testcontainers guide —
  all three map directly onto `TaskControllerUnitTest` and
  `TaskApiIntegrationTest`.
- **[Testcontainers official docs](https://testcontainers.com/guides)**
  — especially their Spring Boot + Postgres guide, which is exactly
  `@ServiceConnection`'s use case.
- Java Brains — "Mockito" and "Spring Boot Testing" playlists.

## Stage 9 — Packaging & Deployment

- **[Docker's official "Containerize a Java app" guide](https://docs.docker.com/language/java/)**
- **TechWorld with Nana** (YouTube) — clear, DevOps-focused Docker and
  CI/CD fundamentals; good on multi-stage builds and docker-compose
  specifically.
- GitHub's official "Building and testing Java with Maven" Actions guide.

## Stage 10 — Production Hardening & Observability

- Spring's official "Production-ready Features" reference (the Actuator
  docs) — docs.spring.io, search that phrase.
- Baeldung: "Spring Boot Actuator", "Micrometer", "Guide to Resilience4j"
  — all three map directly onto what's already built in this stage.
- **[Resilience4j's own docs](https://resilience4j.readme.io)** — the
  authoritative reference for every retry/circuit-breaker config
  property used in `application.yml`.

## Stage 11 — Capstone

No new resources — this stage is about everything above working
together. If any piece still feels shaky once you get here, **"Spring in
Action" by Craig Walls** (book) is the most popular single book tying
the whole Spring ecosystem together end-to-end.

## Reference you'll come back to constantly

- **[baeldung.com](https://www.baeldung.com)** — search any Spring/Java
  topic, get a clear practical article.
- **[spring.io/guides](https://spring.io/guides)** — official,
  bite-sized, matches almost every Stage 4-10 topic directly.
- **[docs.spring.io](https://docs.spring.io)** — the official reference
  manuals, deeper and more exhaustive than the guides above.
