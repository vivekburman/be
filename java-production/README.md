# Java Production Practice (Client-Server, Cron & Ops)

See [ROADMAP.md](ROADMAP.md) for the full learning path and
[LEARNING_RESOURCES.md](LEARNING_RESOURCES.md) for curated external
tutorials/videos/references per stage. This repo is the hands-on half of
it: small isolated exercises for the early stages, plus one real running
application (`project/`) that the later stages (client-server, cron,
packaging, observability) build up incrementally.

**Status: the full roadmap (Stages 0–11) is built.** `project/client-server/`
is a working Spring Boot REST API, backed by a real Postgres database, with
a scheduled background job, a dev/prod profile split with correlation-id
logging, a full test pyramid, a multi-stage Dockerfile + docker-compose
stack, and Actuator health probes + metrics + a Resilience4j-wrapped
outbound call — all confirmed working together from a genuinely clean,
freshly built stack (see Stage 11 below).

## How it will work

Two kinds of stages, two kinds of content:

**Early/isolated stages (0–3, and topics within others)** — same pattern as
`sql/` and `java-cp/`:
- `questions/<stage>/qNN.md` — the exercise statement.
- `answers/<stage>/QNN.java` — **you write it here.**
- `tests/<stage>/qNN/` — test cases (input/expected pairs, or a small JUnit
  test) a verify script checks your answer against.
- `reference/<stage>/QNN.java` — a reference solution.

**Build-up stages (4 onward)** — one real application, extended stage by
stage:
- `project/client-server/` — the REST API from Stage 4, gains persistence
  (Stage 5), a scheduled job (Stage 6), logging/config (Stage 7), tests
  (Stage 8), a Dockerfile + CI (Stage 9), and health/metrics/resilience
  (Stage 10). Each stage's README section inside `project/` says exactly
  what to add.
- `scripts/setup.sh` — checks your JDK + build tool (Maven/Gradle) are
  installed, and once `project/` exists, brings up anything it needs
  (e.g. a local Postgres via Docker, borrowing the pattern from `sql/`).
- `scripts/verify.sh` — runs the isolated-stage exercises' tests; for
  build-up stages, runs that stage's test suite (`mvn test` / `gradle test`)
  inside `project/`.

```bash
./scripts/setup.sh                 # one-time: checks JDK/build tool, starts any needed services
./scripts/verify.sh                 # check everything you've attempted
./scripts/verify.sh 01-core-java    # check just one isolated stage
```

## Workflow

1. Check [ROADMAP.md](ROADMAP.md) for the current stage.
2. For isolated stages: open a question in `questions/0N-.../`, write your
   answer, run `./scripts/verify.sh` until it's `PASS`.
3. For build-up stages: extend `project/client-server/` per that stage's
   checklist in the roadmap, verify by running the app and/or its tests.
4. If you get stuck, reference material is in `reference/0N-.../` — try not
   to peek until you've genuinely tried.

## What's here so far

- **Stage 0 — Environment Setup** (a real Maven project at
  `answers/00-environment-setup/hello-world/`, not a judged input/output
  problem — `pom.xml` is filled in with a `commons-lang3` dependency and
  the `exec-maven-plugin`; you write one line of `Main.java` and build/run
  it yourself with `mvn compile exec:java`. `verify.sh` checks it the same
  way: builds with Maven and diffs stdout. 1 question)
- **Stage 1 — Core Java Fundamentals** (an interface + abstract class +
  composition shape hierarchy; a generic bounded-type-parameter
  `MaxFinder<T extends Comparable<T>>`; `LinkedHashSet` for order-preserving
  deduplication; a custom checked exception with try-with-resources
  (`close()` always runs, success or failure); `Function` pipelines
  composed from method references via `andThen`; `Collectors.groupingBy`
  with a `TreeMap` map factory for sorted aggregation; a sealed interface
  + records + exhaustive pattern-matching `switch`; and a capstone order
  domain combining records, a sealed interface, Streams and `Optional`,
  8 questions)
- **Stage 2 — Concurrency** (`Thread`/`join` lifecycle basics;
  `ExecutorService` + `Callable`/`Future`; proving a counter race-free with
  `synchronized`; deadlock-free account transfers with `ReentrantLock` and
  fixed lock ordering; parallel word counting with `ConcurrentHashMap`; a
  producer/consumer pipeline over a `BlockingQueue` on a fixed thread pool
  with `CountDownLatch`-coordinated poison-pill shutdown; `CompletableFuture`
  composition via `thenCombine`/`thenApply`; and the same producer/consumer
  pipeline rebuilt on virtual threads with try-with-resources shutdown,
  8 questions — every exercise is designed so its output is fully
  deterministic despite real concurrency, verified by running each
  reference solution 5 times)
- **Stage 3 — I/O & Networking** (`java.nio` `ByteBuffer`+`FileChannel`
  round trip; a raw-socket echo server and client — the stage's named
  practice task; the thread-per-connection model and why it doesn't scale
  past N threads; JSON vs `java.io.Serializable` for wire data, both
  directions by hand (no Jackson/Gson, since the shape is deliberately
  trivial); the same echo rebuilt on `SocketChannel` with length-prefixed
  framing, since raw channels give you bytes, not message boundaries;
  one-connection-per-message contrasted with Q02's persistent connection;
  and a capstone JSON-over-socket mini protocol combining sockets +
  serialization, 8 questions — ephemeral ports (`new ServerSocket(0)`)
  keep tests isolated, verified deterministic across 5 repeated runs)
- **Stage 4 — Building a Client-Server Application** (`project/client-server/`
  — see its own [README](project/client-server/README.md) for the full
  breakdown): a minimal JDK-only `com.sun.net.httpserver.HttpServer` demo
  first, to see what a framework automates; then a real Spring Boot REST
  task/todo API (`GET`/`POST`/`PUT`/`DELETE` on `/api/v1/tasks`, an
  in-memory `ConcurrentHashMap`-backed store, correct status codes —
  `201`+`Location` on create, `204` on delete, `404` on a missing id — and
  documented API-design choices: resource naming, versioning,
  idempotency); a CLI client exercising every endpoint with the JDK's own
  `java.net.http.HttpClient`; and an 8-case `TestRestTemplate` test suite
  walking a task through its full lifecycle, wired into `scripts/verify.sh`
  via `mvn test`. All 8 tests pass; the CLI demo and the tiny-HttpServer
  demo were both run by hand against a live instance to confirm they work)
- **Stage 5 — Persistence** (`project/client-server/` again — see its
  [README](project/client-server/README.md#stage-5--persistence)): the
  in-memory store is replaced by a real Postgres database, in its own
  Docker container (`docker-compose.yml`, port `5545`, independent of the
  `sql/` repo's own Postgres on port `5544`) that `scripts/setup.sh` now
  brings up automatically; a Flyway migration owns the schema instead of
  hand-run DDL; `Task` is now a JPA `@Entity` instead of a record, reached
  through a one-line `TaskRepository extends JpaRepository<Task, Long>`;
  `TaskController` is `@Transactional` on every mutating endpoint; and a
  standalone `JdbcRawDemo` shows the raw `Connection`/`PreparedStatement`/
  `ResultSet` layer underneath, with the reasoning for why prepared
  statements stop SQL injection and why a connection pool like HikariCP
  exists. All 8 HTTP-level tests pass unchanged against the real database,
  confirmed stable across repeated runs (each run creates and deletes its
  own row, so the table stays empty between runs)
- **Stage 6 — Scheduling & Cron** (`project/client-server/` — see its
  [README](project/client-server/README.md#stage-6--scheduling--cron)):
  a standalone `ScheduledExecutorDemo` contrasting `fixedRate` vs
  `fixedDelay`; a `TaskArchiver` `@Scheduled` job that sweeps `done=true`
  tasks into a new `archived_tasks` table (a second Flyway migration) on
  a `fixedDelay` timer; two layered overlap guards — an in-process
  `AtomicBoolean` flag, and a Postgres `pg_try_advisory_xact_lock`
  distributed lock so only one app instance's tick actually runs the
  sweep; and the scheduler disabled during tests via
  `@TestPropertySource` so it can never race the HTTP test suite's
  sub-second lifecycle. Manually verified end to end against a live
  instance: a task marked done was swept into `archived_tasks` (logged,
  timestamped) within one tick, and its old URL then 404s
- **Stage 7 — Configuration & Logging** (`project/client-server/` — see
  its [README](project/client-server/README.md#stage-7--configuration--logging)):
  `application.properties` replaced by `application.yml`, with the DB
  password pulled from `${DB_PASSWORD:practice}` (an env var overrides
  the file, with a local-dev fallback); `application-dev.yml` /
  `application-prod.yml` profiles (dev on port 8081 at `DEBUG`, prod on
  8080 at `WARN`/`INFO` — both verified live); a `CorrelationIdFilter`
  that reuses or generates an `X-Correlation-Id`, puts it in SLF4J's MDC
  for the request's lifetime, and echoes it back as a response header;
  `logging.pattern.console` wired to print it on every line; and
  `TaskController` now logging through SLF4J (info/warn/debug) instead of
  staying silent. Verified live: two different requests got two different
  ids reflected in both their logs and response headers, and a caller-sent
  id came back unchanged
- **Stage 8 — Testing** (`project/client-server/` — see its
  [README](project/client-server/README.md#stage-8--testing)): the test
  pyramid as two classes — `TaskControllerUnitTest`, 12 fast Mockito-based
  cases against `TaskController` alone (repository mocked, interactions
  verified, `@ParameterizedTest` covering several missing ids in one
  method), all passing in well under half a second; and
  `TaskApiIntegrationTest` (renamed from the earlier stages' test),
  switched onto Testcontainers — a disposable `@ServiceConnection`
  Postgres container per run instead of depending on the long-lived
  `docker-compose.yml` instance, with Flyway migrating it fresh every
  time. **Caveat honestly noted:** in the sandboxed session this was
  built in, Testcontainers itself couldn't reach the Docker daemon (a
  docker-java/Docker-Desktop compatibility gap specific to that sandbox,
  confirmed across two Testcontainers versions and with sandboxing
  disabled — `docker` CLI and raw `curl` against the same socket both
  worked fine). The test's own logic was separately confirmed correct by
  pointing its 8 assertions at the manually-managed Postgres instead; all
  8 passed. It's expected to just work via `mvn test` on a normal
  machine or CI runner
- **Stage 9 — Packaging & Deployment** (`project/client-server/` — see
  its [README](project/client-server/README.md#stage-9--packaging--deployment)):
  a multi-stage `Dockerfile` (a full Maven+JDK image to build the fat
  jar, a lean JRE-only image to run it); `docker-compose.yml`'s new `app`
  service, so `docker compose up --build` now runs the whole app+database
  stack together (verified: built, started both containers, created a
  task over HTTP, confirmed it persisted in the containerized Postgres);
  a reference-only `deploy/task-api.service` systemd unit, documenting
  what systemd buys you for one service on one host versus what an
  orchestrator is for; and `.github/workflows/ci.yml` at the repo root,
  running `mvn test` plus a Docker build job on every push (written and
  YAML-validated; not executable here since this directory isn't a git
  repository with a remote to push to)
- **Stage 10 — Production Hardening & Observability**
  (`project/client-server/` — see its
  [README](project/client-server/README.md#stage-10--production-hardening--observability)):
  Actuator's `/actuator/health/liveness` and `/actuator/health/readiness`
  (the latter backed by a real Postgres connectivity check), both
  verified live; `/actuator/metrics` and a Prometheus-format
  `/actuator/prometheus` endpoint, with zero extra code needed for HTTP/
  JVM/HikariCP metrics; a fake `AuditServiceClient` outbound call wrapped
  in Resilience4j `@Retry` + `@CircuitBreaker`, wired into `TaskArchiver`
  so every archived task "notifies" it, failing ~40% of the time on
  purpose — verified live across 5 archived tasks (3 exhausted retries
  and hit the fallback, 2 succeeded, archiving unaffected either way,
  circuit breaker tracked 3/5 failures and stayed closed); and graceful
  shutdown (`server.shutdown: graceful`), verified by sending the running
  process `SIGTERM` and watching it log a clean shutdown instead of
  dropping in-flight requests
- **Stage 11 — Capstone** (`project/client-server/` — see its
  [README](project/client-server/README.md#stage-11--capstone)): every
  checklist item re-verified against a genuinely clean stack
  (`docker compose down -v` to discard the database volume, then
  `docker compose up -d --build` fresh) rather than one carried over from
  an earlier stage's manual testing — REST API + real database (first
  task created got id `1`, confirming a truly empty DB), the scheduled
  archiver ran inside the container with no extra setup, every log line
  carried its request's correlation id, and both
  `/actuator/health/readiness` and `/actuator/prometheus` answered
  correctly. Nothing new needed writing for the capstone itself — Stage 9
  already made `docker compose up --build` bring up the whole stack; this
  stage's job was confirming it all still holds together at once

Every stage of the roadmap, 0 through 11, is now built and verified:
isolated exercises for the fundamentals (0–3), and one real application
(`project/client-server/`) that grew a REST API, a database, a scheduled
job, externalized config with request tracing, a full test pyramid, a
Docker/Compose deployment, and production health/metrics/resilience
wiring, one stage's increment at a time — confirmed, in the capstone, to
all work together from a clean stack rather than just individually.
