# SQL / psql Practice

See [ROADMAP.md](ROADMAP.md) for the full learning path. This repo is the hands-on
half of it: a real Postgres instance, a set of questions, and a command that
checks your answers.

## How it works

- `scripts/setup.sh` — starts a local Postgres (via Docker) and loads the schema
  + seed data. Safe to re-run any time you want a clean slate.
- `questions/<stage>/qNN.md` — the problem statements, one file per question.
- `answers/<stage>/qNN.sql` — **you write your query here.** Templates start as
  `-- your answer here`.
- `scripts/verify.sh` — runs every answer file you've touched against the DB
  and checks the output. Untouched templates are reported as `SKIP`, not `FAIL`.

```bash
./scripts/setup.sh              # one-time (or whenever you want to reset the data)
./scripts/verify.sh              # check everything you've attempted
./scripts/verify.sh 01-basics    # check just one stage
./scripts/verify.sh 01-basics q03  # check just one question
```

Connect manually any time with:

```bash
PGPASSWORD=practice psql -h localhost -p 5544 -U practice -d practice
```

## The schema

A small e-commerce-style dataset, sized for fast iteration:

| Table | Rows | Notes |
|---|---|---|
| `categories` | 12 | hierarchical (top-level + children) — good for recursive CTEs later |
| `customers` | 40 | a few have `city IS NULL` on purpose |
| `employees` | 10 | hierarchical via `manager_id` — good for org-chart queries later |
| `products` | 60 | has `tags TEXT[]` and `attributes JSONB` for later stages |
| `orders` | 300 | `status` cycles through pending/shipped/delivered/cancelled |
| `order_items` | ~750 | 2–3 items per order |
| `payments` | 250 | one per non-cancelled order, amount = order total |
| `reviews` | 150 | has a `rating` and free-text `review_text` for full-text search later |

Run `\d` in psql, or open [db/schema.sql](db/schema.sql), to see the full column
list and constraints.

## Workflow

1. Open a question in `questions/01-basics/`.
2. Write your query in the matching file under `answers/01-basics/`.
3. Run `./scripts/verify.sh` — fix and re-run until it's `PASS`.
4. If you get stuck, reference solutions are in `reference/01-basics/` — try
   not to peek until you've genuinely tried.

## What's here so far

**Stages 1–5 are the interview-priority core** (the "10X" bucket — grind these
hard, redo the hardest ones cold): plain `SELECT` queries, joins, aggregation,
subqueries/CTEs, and window functions are what actually shows up in SQL
interview rounds (LeetCode/HackerRank-style). Stages 6–11 are a lighter,
read-once-for-familiarity pass unless the role is backend/DB-heavy.

- **Stage 1 — Basics** (`SELECT`/`WHERE`/`ORDER BY`/`LIMIT`/`DISTINCT`/`NULL` handling, `CASE WHEN`, date parts with `EXTRACT`, string functions, `IN`, multi-column sorts, 15 questions)
- **Stage 2 — Aggregation** (`COUNT`/`AVG`/`SUM` + `GROUP BY`/`HAVING`, date grouping, self-join, `COUNT(DISTINCT ...)`, conditional aggregation with `FILTER`, multi-column `GROUP BY`, percentage-of-total via a scalar subquery, 13 questions)
- **Stage 3 — Joins** (`INNER`/`LEFT`/`FULL OUTER`/`CROSS JOIN`, anti-joins, the `LEFT JOIN` + `count(*)` trap, the `WHERE`-vs-`ON` gotcha, join + `GROUP BY` + `HAVING` together, 12 questions)
- **Stage 4 — Subqueries & Set Operations** (scalar and correlated subqueries, subqueries in `FROM`/`SELECT`, `EXISTS`/`NOT EXISTS` (including nested two levels deep), `ANY`/`ALL`, `UNION`/`INTERSECT`/`EXCEPT`, CTEs (including chained, multi-step CTEs), top-N-per-group without a window function, 14 questions)
- **Stage 5 — Window Functions** (`ROW_NUMBER`/`RANK`/`DENSE_RANK`/`NTILE`, `LAG`/`LEAD`, running totals and moving averages, `ROWS` vs `RANGE` frames, `PERCENT_RANK`, percent-of-partition with `SUM() OVER`, and the classic `LAST_VALUE()` default-frame gotcha, 14 questions)
- **Stage 6 — DML/DDL** (`INSERT`/`UPDATE`/`DELETE`, upserts via `ON CONFLICT`, `CREATE`/`ALTER TABLE`, constraints, `TRUNCATE` vs `DELETE` and the sequence-gap gotcha, 10 questions — mutating answers are auto-wrapped in `BEGIN...ROLLBACK` by the grader, see below)
- **Stage 7 — Transactions & Concurrency** (`BEGIN`/`COMMIT`/`ROLLBACK`, `SAVEPOINT`, isolation levels, `SELECT ... FOR UPDATE` + `pg_locks`, 4 graded questions + 4 manual two-terminal labs on dirty/non-repeatable/phantom reads and deadlocks)
- **Stage 8 — Indexes & Performance** (B-tree/composite/partial/expression/GIN indexes verified via `pg_indexes`, avoiding the N+1 pattern, 7 graded questions + 1 manual `EXPLAIN ANALYZE` lab)
- **Stage 9 — Views, Functions & Procedures** (`CREATE VIEW`/`MATERIALIZED VIEW` + `REFRESH`, scalar and table-returning `FUNCTION`s, `PROCEDURE` + `CALL`, `BEFORE`/`AFTER` triggers, row- vs statement-level triggers, 8 questions)
- **Stage 10 — Postgres-Specific Features** (`jsonb` operators `->`/`->>`/`@>`/`?`, array operators and `unnest`, full-text search, `LATERAL` joins, `DISTINCT ON`, recursive CTEs, 9 graded questions + 1 manual `COPY` lab)
- **Stage 11 — Admin & psql Mastery** (`CREATE`/`ALTER`/`DROP ROLE`, `GRANT`/`REVOKE`, role membership, 6 graded questions + manual labs on `pg_stat_activity`, `pg_dump`/`pg_restore`, and psql meta-commands)

All 11 stages from [ROADMAP.md](ROADMAP.md) are now built out. A question
with no matching `expected/<stage>/qNN.csv` is intentionally ungraded
(`verify.sh` reports it as `SKIP (no expected output on file)`, forever) —
used for anything that genuinely can't be captured as one deterministic,
diffable result: live two-session concurrency behavior, `EXPLAIN`'s
variable costs/timings, or a workflow that touches the filesystem or
external tools (`COPY`, `pg_dump`/`pg_restore`). Those questions still have
a full write-up in `questions/`, just no CSV to check against — read them
and try the steps yourself.

A question whose answer mutates the database (rows, schema, roles) instead
of just reading it has a matching `expected/<stage>/qNN.rollback` marker
file. When present, `verify.sh` automatically wraps your answer in
`BEGIN; ...; ROLLBACK;` before running it — so whatever it does to the
shared practice DB is captured for grading, then always undone, even if you
forget to roll back yourself. You never need to write your own
`BEGIN`/`COMMIT`/`ROLLBACK` in those questions (stage 7 is the one
exception: there, writing your own transaction control *is* the lesson, so
every stage-7 answer is expected to end in its own `ROLLBACK`, and nothing
wraps it again).
