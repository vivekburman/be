-- Flyway migration, not a hand-run DDL script: this file is the one and
-- only source of truth for the schema. Flyway tracks which migrations have
-- already run (in its own flyway_schema_history table) and applies new
-- ones in order on every startup, so every environment -- a developer's
-- machine, CI, production -- ends up with exactly the same schema, built
-- the same way, instead of someone remembering to run a script by hand.
CREATE TABLE tasks (
    id    BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    done  BOOLEAN NOT NULL DEFAULT FALSE
);
