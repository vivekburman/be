# project/client-server — Task API

The one real application the roadmap's later stages build up incrementally.
Each section below is one stage's increment; new stages add new sections
rather than rewriting this file.

## Stage 4 — Building a Client-Server Application

A REST task/todo API, built up in two steps to show what a framework
automates:

1. **`legacy/TinyHttpServerDemo.java`** — the same idea (GET/POST a task
   list) on nothing but the JDK's `com.sun.net.httpserver.HttpServer`: no
   framework, no routing annotations, no JSON (de)serialization — just
   manual string building and a hand-rolled parse of a known-fixed shape.
   It's a standalone `main`, not part of the app or its tests. Run it with:
   ```
   mvn -q compile
   java -cp target/classes com.practice.taskapi.legacy.TinyHttpServerDemo
   curl localhost:8081/tasks
   curl -X POST localhost:8081/tasks -d '{"title":"demo"}'
   ```

2. **The real app**, a Spring Boot REST API:
   - `Task` (a record: `id`, `title`, `done`) and `TaskRequest` (the
     request-body shape for `POST`/`PUT`).
   - `TaskStore` — in-memory storage via `ConcurrentHashMap` +
     `AtomicLong` (thread-safe, since Spring handles requests on a pool of
     threads — the same concern Stage 2 covers for plain Java code).
     Resets on every restart; a real database is Stage 5.
   - `TaskController` — `GET /api/v1/tasks`, `GET /api/v1/tasks/{id}`,
     `POST /api/v1/tasks`, `PUT /api/v1/tasks/{id}`,
     `DELETE /api/v1/tasks/{id}`. See the class's own doc comment for the
     API-design notes (resource naming, versioning, status codes,
     idempotency) the roadmap asks for.
   - `client/TaskApiClientDemo.java` — a CLI client exercising every
     endpoint with the JDK's own `java.net.http.HttpClient`. Run it
     against a live instance:
     ```
     mvn spring-boot:run                                              # terminal 1
     mvn -q compile exec:java \
         -Dexec.mainClass=com.practice.taskapi.client.TaskApiClientDemo  # terminal 2
     ```
   - `TaskApiApplicationTests` — the automated version of the same
     exercise, using Spring's `TestRestTemplate` against a random port
     (contrast with the CLI demo's raw `HttpClient`). This is what
     `scripts/verify.sh` runs via `mvn test`.

Run `mvn test` from this directory (or `scripts/verify.sh` from the repo
root) to check it.

## Stage 5 — Persistence

The in-memory `TaskStore` is gone. The API is now backed by a real
Postgres database, reached through Spring Data JPA:

- **`docker-compose.yml`** — a dedicated Postgres container
  (`java_production_db`, port `5545`, database `java_production`),
  independent of the `sql/` repo's own Postgres container (which stays on
  port `5544`) so the two repos never share state. `scripts/setup.sh`
  starts it automatically; start it by hand with `docker compose up -d`
  from this directory.
- **`src/main/resources/db/migration/V1__create_tasks_table.sql`** — a
  Flyway migration, not hand-run DDL: Flyway tracks which migrations have
  run and applies new ones in order on every startup, so every
  environment ends up with the same schema built the same way. Hibernate's
  `ddl-auto` is set to `validate` (see `application.properties`) — it
  checks the entity mapping matches what Flyway created, but never
  changes the schema itself.
- **`Task`** — now a JPA `@Entity` (`@Table(name = "tasks")`), not the
  Stage 4 record: JPA needs a no-arg constructor and mutable fields to
  manage entity state, which an immutable record can't provide.
- **`TaskRepository extends JpaRepository<Task, Long>`** — a Spring Data
  JPA repository; `save`/`findById`/`findAll`/`existsById`/`deleteById`
  all come from `JpaRepository` with no code of our own. Connections come
  from a HikariCP pool that `spring-boot-starter-data-jpa` wires up
  automatically (see `application.properties` for its explicit pool-size
  settings).
- **`TaskController`** — rewired onto `TaskRepository`, with
  `@Transactional` on every mutating endpoint: each one runs as a single
  database transaction, committed if the method returns normally and
  rolled back if it throws.
- **`legacy/JdbcRawDemo.java`** — the "before Spring Data JPA" step:
  raw `Connection`/`PreparedStatement`/`ResultSet`, no framework, no pool,
  with a doc comment on exactly why a `PreparedStatement` (parameters
  sent as data, never spliced into the SQL text) prevents SQL injection,
  and why a connection pool like HikariCP exists (opening a connection by
  hand, as this demo does, is the per-request cost pooling avoids). Run
  it (after the Postgres container is up) with:
  ```
  java -cp target/classes com.practice.taskapi.legacy.JdbcRawDemo
  ```

`TaskApiApplicationTests` runs unchanged (it talks to the API over HTTP,
which doesn't care about the storage backend) — now against the real
database. It needs Postgres running first (`docker compose up -d`, or
`scripts/setup.sh` from the repo root); `mvn test` creates and deletes its
own row each run, so the table stays empty between runs.

## Stage 6 — Scheduling & Cron

A background job that archives completed tasks, with safeguards against
running it twice at once. The roadmap's practice task: "a job that runs
every N seconds and archives completed tasks, with safeguards against
overlapping runs."

- **`legacy/ScheduledExecutorDemo.java`** — the "before Spring's
  `@Scheduled`" step: in-process periodic scheduling with nothing but the
  JDK's `ScheduledExecutorService`, contrasting `scheduleAtFixedRate`
  (next run clocked from the previous run's *start*) with
  `scheduleWithFixedDelay` (clocked from its *end* — the safer default
  for a job that might run long).
- **`V2__create_archived_tasks_table.sql`** + **`ArchivedTask`** /
  **`ArchivedTaskRepository`** — a second Flyway migration and JPA
  entity/repository pair for the archive destination table.
- **`TaskArchiver`** — a `@Scheduled(fixedDelay = 10_000)` job
  (`@EnableScheduling` is on `TaskApiApplication`) that moves every
  `done = true` task from `tasks` into `archived_tasks`. Two different
  overlap problems, two different guards (see the class's own doc comment
  for the full reasoning):
  - **Within one instance:** `fixedDelay` itself already prevents a
    single instance from overlapping itself; an `AtomicBoolean` guard on
    top is defensive and would matter for a cron-expression trigger
    instead.
  - **Across instances:** a real deployment runs more than one copy of
    this app. `pg_try_advisory_xact_lock` — a Postgres advisory lock
    scoped to the current transaction, released automatically on commit
    or rollback — makes sure only one instance's attempt actually runs
    the archive sweep on any given tick; this is the roadmap's
    "distributed lock basics (e.g. via the database)."
  - Quartz (the roadmap's other scheduling option, for misfire handling
    and clustering across a fleet) isn't used here — `fixedDelay` plus an
    advisory lock already covers this job's actual needs, and Quartz's
    extra machinery (its own job store, trigger types, clustering config)
    is worth reaching for only once a job needs what it adds.
- Disabled during tests via `@TestPropertySource(properties =
  "app.scheduling.enabled=false")` on `TaskApiApplicationTests` — the
  job's `fixedDelay` is seconds, the tests run in well under one, and no
  interval is both fast enough and guaranteed not to race a test, so the
  scheduler is turned off outright rather than relied on to behave.

Manually verified against a live instance: created a task, marked it
done, waited past one `fixedDelay` tick, and confirmed it moved from
`tasks` to `archived_tasks` (with a log line and a timestamp) and that
`GET`ing its old URL now returns 404.

## Stage 7 — Configuration & Logging

Externalized config with a dev/prod profile split, and every log line
traceable to the request that caused it. The roadmap's practice task: "a
dev/prod profile split (different log levels, maybe a different port),
and a request-correlation-ID filter that tags every log line for a
request with a unique ID."

- **`application.yml`** replaces `application.properties` — same settings,
  nested by structure. `spring.datasource.password: ${DB_PASSWORD:practice}`
  is a property placeholder: an actual `DB_PASSWORD` environment variable
  overrides the file (env vars always win), with `practice` as the
  fallback for local development — so a real deployment overrides the
  secret without ever touching this file.
- **`application-dev.yml`** / **`application-prod.yml`** — activate with
  `mvn spring-boot:run -Dspring-boot.run.profiles=dev` (or `prod`). dev
  runs on port 8081 with `com.practice.taskapi` at `DEBUG`; prod stays on
  8080 with `root` at `WARN` and `com.practice.taskapi` at `INFO`. Verified
  both: dev actually listens on 8081 and logs `DEBUG` lines, prod listens
  on 8080 and emits zero `DEBUG` output.
- **`CorrelationIdFilter`** (`OncePerRequestFilter`, auto-registered as a
  `@Component`) — reuses an incoming `X-Correlation-Id` header if the
  caller already has one, otherwise generates a UUID; puts it in SLF4J's
  MDC for the life of the request (removed in a `finally` block, since a
  servlet container reuses threads across requests and MDC is
  thread-local) and echoes it back as a response header.
- **`application.yml`**'s `logging.pattern.console` includes
  `%X{correlationId}`, so every log line written during a request —
  including framework lines, not just ours — carries that request's id.
  Verified: two requests got two different generated ids each reflected
  in their own log lines and response headers; a request sent with its
  own `X-Correlation-Id: my-own-trace-id` header got that exact id back,
  unchanged.
- **`TaskController`** now logs through SLF4J instead of staying silent
  (`log.info` on create/update/delete, `log.warn` when a mutation targets
  a missing id, `log.debug` on a `GET` 404) — "structured logging... not
  println," with the actual verbosity controlled entirely by the active
  profile's `logging.level`.

## Stage 8 — Testing

The test pyramid, built as two separate classes playing two different
roles. The roadmap's practice task: "unit tests (with Mockito mocking the
repository layer) for the business logic, and an integration test using
Testcontainers that verifies the full HTTP -> DB round trip."

- **`TaskControllerUnitTest`** — the base of the pyramid: 12 fast cases
  against `TaskController` alone, `TaskRepository` mocked out with
  Mockito (`@Mock`/`@InjectMocks`), no Spring context, no database, no
  network. Covers every endpoint's success and missing-id paths,
  verifies interactions (`verify(repository).save(...)`,
  `verify(repository, never()).deleteById(any())` on the 404 paths), and
  uses JUnit 5 `@ParameterizedTest` + `@ValueSource` to run the
  missing-id cases across several ids with one test method instead of
  three copy-pasted ones. `create()` builds its `Location` header from
  the current HTTP request (`ServletUriComponentsBuilder.fromCurrentRequest()`),
  which needs a real request context that a pure Mockito test doesn't
  have by default — a `MockHttpServletRequest` pushed onto
  `RequestContextHolder` in `@BeforeEach` (and cleared in `@AfterEach`)
  stands in for it. Confirmed: all 12 pass in well under half a second.
- **`TaskApiIntegrationTest`** — the top of the pyramid, renamed from
  Stage 5-7's `TaskApiApplicationTests` and switched onto Testcontainers:
  a `@Container @ServiceConnection PostgreSQLContainer` gives each test
  run its own disposable Postgres, Spring's `DataSource` wired to it
  automatically (no manual `@DynamicPropertySource` block), with Flyway
  running its real migrations against it on startup — so this test no
  longer depends on `docker-compose.yml`'s long-lived container being up
  first, unlike every earlier stage's version of this test. The 8 test
  cases themselves are unchanged from Stage 5.
- **Test pyramid note** (the roadmap's "why you want mostly the former"):
  a mocked unit test runs in milliseconds and fails for exactly one
  reason; an integration test is slower and can fail for reasons
  unrelated to the logic it's meant to check — which this stage ran into
  directly (see the caveat below). 12 fast, isolated unit tests to 1
  slower, full-stack integration test is the shape a healthy suite
  should have.

**Known environment caveat:** in the sandboxed session this stage was
built in, Testcontainers could not reach the Docker daemon — every
provider strategy got an identical, all-empty-fields HTTP 400 response
from the same Unix socket that `docker` CLI and a plain `curl` against it
both read correctly, across three different Testcontainers versions
(1.19.8, 1.20.4) and with the sandbox disabled, which points to a
docker-java/Docker-Desktop compatibility gap in that specific sandbox
rather than a problem with this test. The test's actual logic was
verified separately: temporarily pointing the same 8 assertions at the
manually-managed `docker-compose.yml` Postgres (the Stage 5-7 setup)
instead of a Testcontainers-managed one, all 8 passed. On a normal
development machine or CI runner, `mvn test` is expected to run
`TaskApiIntegrationTest` against Testcontainers with no extra setup.

## Stage 9 — Packaging & Deployment

Getting the app from source to something you'd actually run in
production. The roadmap's practice task: "a Dockerfile for the API,
build and run it, and a minimal CI workflow that runs the test suite on
every push."

- **Fat jar** — `mvn package` (via `spring-boot-maven-plugin`, already in
  `pom.xml` since Stage 4) produces a single ~47&nbsp;MB
  `target/task-api-1.0.jar` with every dependency bundled in. Verified:
  `java -jar target/task-api-1.0.jar` runs the whole app standalone, no
  Maven or classpath wrangling needed at runtime.
- **`Dockerfile`** — multi-stage: a `build` stage on a full
  `maven:...-eclipse-temurin-17` image (JDK + Maven + every dependency
  jar Maven downloads) produces the fat jar; `COPY --from=build` takes
  only that one file into a `eclipse-temurin:17-jre` runtime stage — no
  compiler, no build tool, nothing the build needed but the running app
  doesn't, in the image that actually ships. Copying just `pom.xml` and
  resolving dependencies before copying `src/` lets Docker cache that
  layer across builds where only the source changed.
- **`docker-compose.yml`**'s new `app` service builds from that
  Dockerfile and runs alongside `postgres` — `docker compose up --build`
  now brings up the whole stack, foreshadowing the capstone's own
  "docker compose up" requirement. `SPRING_DATASOURCE_URL` is overridden
  via environment variable to point at the `postgres` service by its
  Compose-network hostname (port 5432, Postgres's own port, not the
  `5545` host-side mapping) instead of `application.yml`'s
  `localhost:5545` — the same override mechanism Stage 7 introduced,
  used here for real. Verified end to end: built the image, brought up
  both containers, created a task over HTTP, and confirmed it was
  actually persisted by the containerized Postgres.
- **`deploy/task-api.service`** — a systemd unit, reference only (nothing
  in this repo installs it). Its comment lays out what systemd actually
  buys you for one service on one host (auto-restart on crash, start on
  boot, logs via `journalctl`) versus what it doesn't (scheduling across
  a fleet of machines, rolling updates across replicas) — the line where
  you'd reach for an orchestrator instead.
- **`.github/workflows/ci.yml`** (repo root) — a `test` job running
  `mvn test` on every push and pull request (GitHub-hosted runners ship
  Docker preinstalled, so `TaskApiIntegrationTest`'s Testcontainers
  Postgres is expected to just work there, unlike the sandboxed session
  this repo was built in), and a `docker` job that builds the image on
  every push to validate the Dockerfile, with the actual registry push
  step included but commented out since there's no registry configured
  for this repo. Not executable here (this directory isn't a git
  repository, so there's no GitHub remote to push to and trigger it) —
  written and YAML-validated, not run.

## Stage 10 — Production Hardening & Observability

Making the app survive production: can an orchestrator tell it's alive
and ready, can you see what it's doing, and does it degrade gracefully
when something it depends on is flaky. The roadmap's practice task:
"Actuator health/readiness endpoints, expose basic metrics, and wrap an
outbound call with a retry + circuit breaker via Resilience4j."

- **Actuator** (`spring-boot-starter-actuator`) — `/actuator/health`
  aggregates every registered health check (`db`, via the `DataSource`
  bean Spring Boot finds automatically, plus disk space and liveness/
  readiness); `management.endpoint.health.probes.enabled: true` splits
  that into `/actuator/health/liveness` ("is the process alive at all?")
  and `/actuator/health/readiness` ("can it actually serve traffic right
  now?") — exactly what a Kubernetes-style liveness/readiness probe
  checks. Verified live: both return `{"status":"UP"}`, and `/health`
  shows `db` as `UP` by actually checking the Postgres connection.
- **Micrometer + Prometheus** — `/actuator/metrics` lists everything
  Micrometer is already tracking with zero code of our own (HTTP request
  timings, HikariCP pool stats, JVM memory, …); `micrometer-registry-prometheus`
  exposes the same data in Prometheus's scrape format at
  `/actuator/prometheus`, verified to return real `http_server_requests_*`
  lines after a request.
- **`AuditServiceClient`** — a fake outbound call (a "notify this task
  was archived" webhook that doesn't talk to anything real), wrapped in
  `@Retry(name = "auditService")` and
  `@CircuitBreaker(name = "auditService", fallbackMethod = ...)` from
  Resilience4j, configured in `application.yml`
  (`resilience4j.retry.instances.auditService`,
  `resilience4j.circuitbreaker.instances.auditService`). It fails
  randomly about 40% of the time on purpose, so retry and circuit-breaker
  behavior shows up in the logs instead of staying theoretical. Wired into
  `TaskArchiver`: every task it archives now also "notifies" this fake
  service. The fallback method swallows the final failure after retries
  are exhausted, so a flaky or down audit service never breaks archiving
  itself — the thing this call is only a side effect of.
- Verified live: created and completed 5 tasks, let the archiver sweep
  them, and watched the log — 3 gave up after retries (fallback fired,
  archiving still succeeded for all 5), 2 succeeded outright.
  `/actuator/circuitbreakers` showed `auditService` with 5 buffered calls,
  3 failed, still `CLOSED` (below its 50%-of-last-10-calls threshold); a
  sustained run of failures would trip it `OPEN`, per the config above.
- **Graceful shutdown** — `server.shutdown: graceful` plus
  `spring.lifecycle.timeout-per-shutdown-phase: 20s` means in-flight
  requests get to finish instead of being cut off on `SIGTERM` (what a
  container orchestrator sends on a routine redeploy, not just on a
  crash). Verified live: sending `SIGTERM` to the running process logged
  "Commencing graceful shutdown... Graceful shutdown complete" before the
  connection pool and process actually stopped.

## Stage 11 — Capstone

Every earlier stage's piece, confirmed working together as one coherent
whole rather than individually. The roadmap's capstone checklist, each
verified fresh (`docker compose down -v` to discard the database volume
entirely, then `docker compose up -d --build` for a genuinely clean
stack — not reusing anything left over from an earlier stage's manual
testing):

- **REST API backed by a real database** — `POST /api/v1/tasks` against
  the freshly built stack returned `201` with id `1` (confirming the
  database really was empty, not just the API working), and the task was
  readable back afterward.
- **Scheduled background job** — marked that task done, waited past one
  `TaskArchiver` tick, and confirmed `GET`ing it now returns `404` (swept
  into `archived_tasks`) — the scheduler runs inside the container with
  no extra setup.
- **Externalized config, structured logging, correlation IDs** — the
  running container logged `Created task 1` and `Updated task 1`, each
  tagged with its own request's correlation id (`da36b54d-...`,
  `f9aaf590-...`), read straight from `docker logs`.
- **A real test suite (unit + integration)** — `TaskControllerUnitTest`
  (12 Mockito-based cases) and `TaskApiIntegrationTest` (Testcontainers,
  full HTTP → DB round trip) both exist and are exercised by `mvn test`;
  see Stage 8's section above for the one sandbox-specific caveat on
  actually running the Testcontainers test in this particular session.
- **Packaged with Docker, runnable via `docker compose up`** — this
  capstone check *is* `docker compose up -d --build`, run fresh above;
  it brought up the app and database containers together with no manual
  steps beyond that one command.
- **Health checks and basic metrics** — `/actuator/health/readiness`
  returned `{"status":"UP"}` and `/actuator/prometheus` served real
  metric lines, both against the freshly built container.

Nothing new had to be written for the capstone itself — Stage 9 already
made `docker compose up --build` bring up the full stack, and every other
checklist item was built and verified in its own stage. The capstone's
job was confirming all of it still holds together at once, from a
genuinely clean, empty database — which it does.
