# Table / Schema Design Practice

A separate module from [`sql`](../sql) and the `java-*` modules — this one is
about *designing* schemas (normalization, keys, relationships, constraints),
not writing queries against an existing one. See [ROADMAP.md](ROADMAP.md) for
the full learning path.

## How it works

- `scripts/setup.sh` — starts a local, empty Postgres (via Docker). Unlike
  `sql/`, there's no seed data — each question gets its own blank schema.
- `questions/<stage>/qNN.md` — a scenario + a requirements checklist.
- `answers/<stage>/qNN.sql` — **you write your `CREATE TABLE` (and friends)
  statements here.** Templates start as `-- your answer here`.
- `checks/<stage>/qNN.sql` — the grading logic for that question: a SQL
  script that queries `information_schema`/`pg_catalog` and returns a row
  for each unmet requirement. Zero rows back means every requirement is met.
- `reference/<stage>/qNN.sql` — *a* valid reference design — not the only
  correct one, since schema design is rarely one-size-fits-all. Compare your
  own naming/structure choices against it after you've attempted the
  question, rather than treating it as the one true answer.
- `scripts/verify.sh` — for each answer file you've touched: resets the
  scratch schema, runs your DDL (fails loudly on a SQL error), then runs
  that question's checks against what you built.

```bash
./scripts/setup.sh                                  # one-time (or to restart the DB)
./scripts/verify.sh                                  # check everything you've attempted
./scripts/verify.sh 01-normalization-and-keys        # check just one stage
./scripts/verify.sh 01-normalization-and-keys q03    # check just one question
```

Connect manually any time with:

```bash
PGPASSWORD=design psql -h localhost -p 5545 -U design -d design
```

## Why this is graded differently from `sql/`

A SQL query has one correct result set (or a small family of equivalent ones)
you can diff row-for-row. A schema design doesn't — two people can design a
perfectly good `users`/`posts` schema with different column names, different
primary key styles, extra audit columns, and so on. So instead of comparing
output, each question's `checks/qNN.sql` asserts the *structural* properties
the question actually asked for: the right tables exist, the right columns
exist with the right nullability, the right keys and foreign keys (with the
right `ON DELETE` behavior where it matters) exist. Each question's write-up
says exactly which table and column names are checked by name, and calls out
where you have real freedom (primary key naming/typing, extra columns). This
is closer to how a real interviewer evaluates a schema-design answer: they
care about the structure and your reasoning, not whether you happened to name
a column exactly the way they would have.

## What's here so far

- **Stage 1 — Normalization & Keys** (one-to-many with a proper foreign key,
  choosing `ON DELETE` behavior, many-to-many via a junction table with a
  composite primary key, case-insensitive uniqueness via an expression index,
  4 questions)

More stages are planned — see [ROADMAP.md](ROADMAP.md) for what's coming
(hierarchies/trees, polymorphic associations, soft deletes & audit columns,
indexing driven by query patterns, and real-world system-design-style
schemas). They'll get built out incrementally, the same way `sql/` and
`java-cp/` were.
