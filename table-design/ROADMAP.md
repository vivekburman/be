# Table / Schema Design Learning Roadmap

Goal: get fluent at *designing* relational schemas from a scenario or
requirements description — the part of a SQL interview (or a take-home, or a
real project kickoff) that comes before you ever write a `SELECT`.

This is deliberately a separate track from [`sql/ROADMAP.md`](../sql/ROADMAP.md),
which is about querying a schema that already exists. The two feed each other
(a badly designed schema makes every subsequent query harder to write), but
they're different skills and get practiced separately here.

How to use this roadmap: work top to bottom. Each stage lists concepts + a
practice task. For every question, write the DDL *before* looking at the
reference design, and be ready to explain *why* you made each choice (key
type, nullability, `ON DELETE` behavior, normalization level) — that
explanation is usually most of what an interviewer is actually listening for.

---

## Stage 1 — Normalization & Keys
- Primary keys: surrogate (`SERIAL`/`IDENTITY`) vs. natural keys, and why surrogate is usually the safer default
- `NOT NULL`, `UNIQUE`, `CHECK`, `DEFAULT`
- One-to-many relationships via a foreign key column
- Choosing `ON DELETE` behavior (`CASCADE`, `RESTRICT`/`NO ACTION`, `SET NULL`) deliberately, not by default
- Many-to-many relationships via a junction table with a composite primary key
- Enforcing a constraint an ordinary `UNIQUE`/`CHECK` can't express directly, via an expression index

**Practice:** the 4 questions in `questions/01-normalization-and-keys/`.

---

## Stage 2 — Hierarchies & Self-Referencing Data
- Adjacency list (`parent_id` self-FK) vs. when you'd reach for a closure
  table or materialized path instead, and the tradeoffs of each
- Org charts, category trees, threaded comments
- Constraints that prevent a node from being its own ancestor (at the design
  level — full cycle prevention usually needs a trigger, which is out of
  scope here but worth knowing about)

**Practice:** the 4 questions in `questions/02-hierarchies-and-self-reference/`.

---

## Stage 3 — Polymorphic & Flexible Associations
- The "polymorphic association" anti-pattern (a single `commentable_id` +
  `commentable_type` column pair with no real foreign key) and why it breaks
  referential integrity
- Alternatives: exclusive-arc tables (one nullable FK per target type, with a
  `CHECK` that exactly one is set), or a supertype/subtype table split
- When a `jsonb` column is a legitimate design choice vs. a way to avoid
  modeling the data properly

**Practice:** the 4 questions in
`questions/03-polymorphic-and-flexible-associations/`.

---

## Stage 4 — Soft Deletes, Audit & Versioning
- Soft deletes (`deleted_at`) and what they cost you (every query needs a
  filter, unique constraints need to account for "deleted" rows, FKs still
  point at "deleted" parents)
- Audit columns (`created_at`, `updated_at`, `created_by`) and keeping them
  accurate without relying on the application to remember
- Append-only history/versioning tables vs. mutating a row in place

**Practice:** the 4 questions in
`questions/04-soft-deletes-audit-and-versioning/`.

---

## Stage 5 — Designing for Query Patterns
- Letting the read patterns you expect (not just "what's normalized") inform
  denormalization, redundant columns, and summary/rollup tables
- Where an index belongs as part of the *design* conversation, not an
  afterthought bolted on after the schema ships
- Recognizing when a design will create hot rows/contention under write load

**Practice:** the 4 questions in `questions/05-designing-for-query-patterns/`.

---

## Stage 6 — Real-World System Design Schemas
- End-to-end scenarios of the kind that show up in "design the database for
  X" interview questions: a URL shortener, a rate limiter, a simple chat
  app, a ride-hailing trip log, a notification system
- Practice scoping the schema to the question actually asked, instead of
  modeling every entity you can think of

**Practice:** the 5 questions in `questions/06-real-world-system-design/`.

---

## Suggested Pace
| Week | Focus |
|------|-------|
| 1 | Stage 1 (normalization & keys) — this is the one that shows up most often, spend real time here |
| 2 | Stage 2–3 (hierarchies, polymorphic associations) |
| 3 | Stage 4–5 (soft deletes/audit, designing for query patterns) |
| 4 | Stage 6 (full system-design-style scenarios) + review |

Adjust pace freely. Stage 1 is the highest-leverage one for a typical
interview; Stages 2 onward are where things get closer to real system-design
territory and matter more the more senior/backend-focused the role is.
