# SQL & PostgreSQL (psql) Learning Roadmap

Goal: go from SQL basics to advanced, with heavy hands-on practice using PostgreSQL and the `psql` CLI.

How to use this roadmap: work top to bottom. Each stage lists concepts + a practice task. Don't move on until you can write the queries for a stage without looking things up.

**Interview priority: Stages 1–5 are the core.** SQL interview rounds (LeetCode/
HackerRank-style, and most general SE interviews) draw almost entirely from
basics, joins, aggregation, subqueries/CTEs, and window functions — window
functions especially (`RANK`, running totals, `LAG`/`LEAD`) are a very common
"gotcha" topic, not a rare one. Treat 1–5 as the 10X-it bucket: solve every
question, then re-solve the hardest ones from memory later. Stages 6–11
(DML/DDL beyond the basics, transactions, indexing, views/procedures/triggers,
Postgres-specific features, admin) are genuinely rare outside backend/DB-heavy
roles — a single read-through for conceptual familiarity is enough unless the
role specifically calls for them.

---

## Stage 0 — Environment Setup
- [ ] Install PostgreSQL locally (or use Docker: `docker run --name pg -e POSTGRES_PASSWORD=pass -p 5432:5432 -d postgres`)
- [ ] Connect via `psql -U postgres -h localhost`
- [ ] Learn core `psql` meta-commands:
  - `\l` list databases, `\c dbname` connect
  - `\dt` list tables, `\d tablename` describe table
  - `\du` list roles/users
  - `\x` toggle expanded display (great for wide rows)
  - `\timing` show query execution time
  - `\i file.sql` run a script file
  - `\q` quit
- [ ] Create a practice database: `CREATE DATABASE practice;`
- [ ] Load a sample dataset (e.g. Postgres' own `pagila` (DVD rental) or `northwind` sample DB) — great for realistic practice queries

**Practice:** Stand up the DB, load a sample dataset, and poke around with `\dt`, `\d`, `\x`, `\timing`.

---

## Stage 1 — SQL Basics (core — drill)
- `SELECT`, `FROM`, `WHERE`
- Comparison & logical operators (`=`, `<>`, `AND`, `OR`, `NOT`, `BETWEEN`, `IN`, `LIKE`/`ILIKE`)
- `NULL` handling: `IS NULL`, `IS NOT NULL`, `COALESCE`, `NULLIF`
- `ORDER BY`, `LIMIT`, `OFFSET`
- `DISTINCT`
- Basic arithmetic & string concatenation (`||`)
- Aliasing with `AS`

**Practice:** 15–20 queries against your sample DB — filter rows, sort results, dedupe, handle nulls, paginate with LIMIT/OFFSET.

---

## Stage 2 — Aggregation (core — drill)
- `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`
- `GROUP BY`
- `HAVING` vs `WHERE`
- Combining aggregates with joins (next stage) for reporting-style queries

**Practice:** "Top N" queries — top 5 customers by spend, average order value per month, counts per category.

---

## Stage 3 — Joins (core — drill)
- `INNER JOIN`
- `LEFT JOIN` / `RIGHT JOIN`
- `FULL OUTER JOIN`
- `CROSS JOIN`
- Self-joins
- Joining 3+ tables
- Difference between `WHERE` filters and `ON` filters in outer joins (classic gotcha)

**Practice:** Rebuild 10 queries from Stage 2 using joins across at least 3 tables. Specifically practice "find rows with no match" using `LEFT JOIN ... WHERE right.id IS NULL`.

---

## Stage 4 — Subqueries & Set Operations (core — drill)
- Scalar subqueries, subqueries in `WHERE`/`FROM`/`SELECT`
- Correlated subqueries
- `EXISTS` / `NOT EXISTS`
- `ANY` / `ALL`
- `UNION` / `UNION ALL` / `INTERSECT` / `EXCEPT`
- Common Table Expressions (CTEs): `WITH ... AS (...)`

**Practice:** Rewrite a few join queries as subqueries/CTEs and compare readability & plans (`EXPLAIN`).

---

## Stage 5 — Window Functions (core — drill, highest interview leverage)
- `ROW_NUMBER()`, `RANK()`, `DENSE_RANK()`, `NTILE()`
- `OVER (PARTITION BY ... ORDER BY ...)`
- `LAG()`, `LEAD()`
- Running totals: `SUM() OVER (... ORDER BY ... ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW)`
- `FIRST_VALUE()`, `LAST_VALUE()`
- Frame clauses (`ROWS` vs `RANGE`)

**Practice:** Running total of sales per customer, rank products within each category, month-over-month growth with `LAG`.

---

## Stage 6 — Data Modification & Schema (DML/DDL) (light pass)
- `INSERT`, `UPDATE`, `DELETE`, `UPSERT` (`INSERT ... ON CONFLICT DO UPDATE`)
- `CREATE TABLE`, data types (int, numeric, text, varchar, boolean, date/timestamp, `jsonb`, arrays, `uuid`, `enum`)
- Constraints: `PRIMARY KEY`, `FOREIGN KEY`, `UNIQUE`, `CHECK`, `NOT NULL`, `DEFAULT`
- `ALTER TABLE` (add/drop column, change type, add constraint)
- `TRUNCATE` vs `DELETE`
- Sequences & `SERIAL`/`IDENTITY`

**Practice:** Design and build a small schema from scratch (e.g. a blog: users, posts, comments, tags) with proper keys/constraints, then seed it with INSERTs.

---

## Stage 7 — Transactions & Concurrency (light pass)
- `BEGIN` / `COMMIT` / `ROLLBACK`
- `SAVEPOINT`
- Isolation levels (`READ COMMITTED`, `REPEATABLE READ`, `SERIALIZABLE`)
- Locking basics (`SELECT ... FOR UPDATE`)
- Dirty reads, non-repeatable reads, phantom reads — what each means

**Practice:** Simulate a two-session conflict (open two `psql` sessions) and observe locking/isolation behavior.

---

## Stage 8 — Indexes & Performance (light pass)
- B-tree indexes (default), when they help
- `EXPLAIN` / `EXPLAIN ANALYZE` — reading query plans
- Composite indexes & column order
- Partial indexes, expression indexes
- `GIN`/`GiST` indexes (for `jsonb`, full-text search, arrays)
- Query optimization: avoiding `SELECT *`, sargable predicates, N+1 patterns

**Practice:** Take a slow query (large table, no index) → run `EXPLAIN ANALYZE` → add an index → re-run and compare plan/cost.

---

## Stage 9 — Views, Functions & Procedures (light pass)
- `CREATE VIEW` / `CREATE MATERIALIZED VIEW` (+ `REFRESH MATERIALIZED VIEW`)
- `CREATE FUNCTION` in `plpgsql`
- `CREATE PROCEDURE` (callable with `CALL`, supports transactions)
- Triggers (`CREATE TRIGGER`, `BEFORE`/`AFTER`, row vs statement level)

**Practice:** Write a trigger that maintains an `updated_at` timestamp automatically; write a function that computes a derived value.

---

## Stage 10 — PostgreSQL-Specific Power Features (light pass)
- `jsonb` querying (`->`, `->>`, `@>`, `jsonb_path_query`)
- Arrays and array functions
- Full-text search (`tsvector`, `tsquery`, `to_tsvector`, `@@`)
- `LATERAL` joins
- `DISTINCT ON`
- Recursive CTEs (`WITH RECURSIVE`) for hierarchical/tree data
- Window function frame edge cases
- `COPY` for bulk load/export

**Practice:** Recursive CTE for an org chart or category tree; a full-text search query; a `jsonb` column query.

---

## Stage 11 — Admin & psql Mastery (light pass)
- Roles & privileges: `CREATE ROLE`, `GRANT`, `REVOKE`
- Backup/restore: `pg_dump`, `pg_restore`, `psql -f`
- `\copy` (client-side) vs `COPY` (server-side)
- Connection/session info: `pg_stat_activity`
- Basic `pg_hba.conf`/`postgresql.conf` awareness (conceptual, not deep ops)

**Practice:** Dump your practice DB, drop it, restore it from the dump.

---

## Ongoing: Practice Question Sources
- Write 5–10 new query questions per stage against your own sample DB and solve them cold before checking.
- Good external practice banks: LeetCode (Database section), HackerRank (SQL track), StrataScratch, DataLemur, pgexercises.com (Postgres-specific, great for window functions/joins).
- Periodically redo earlier stages' hardest problems from memory — spaced repetition matters more than new content.

---

## Suggested Pace
| Week | Focus |
|------|-------|
| 1 | Stage 0–2 (setup, basics, aggregation) — drill until automatic |
| 2 | Stage 3–4 (joins, subqueries/CTEs) — drill until automatic |
| 3 | Stage 5 (window functions) — drill until automatic, this is the highest-leverage stage for interviews |
| 4 | Redo Stages 1–5's hardest questions from memory, timed, before moving on |
| 5 | Stage 6–9 (DML/DDL, transactions, performance, views/functions/triggers) — one lighter pass, conceptual familiarity over drilling |
| 6 | Stage 10–11 (Postgres-specific, admin) — same light pass, + spaced-repetition review of Stages 1–5 |

Adjust pace freely — the stage order matters more than the week numbers. The
important split is 1–5 (heavy, repeated practice) vs. 6–11 (read once, know it
exists, don't grind it) unless you know the role needs DB-admin depth.
