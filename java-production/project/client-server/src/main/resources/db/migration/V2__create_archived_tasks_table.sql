-- Destination table for Stage 6's scheduled archiving job: completed
-- tasks are moved here out of `tasks`, with a timestamp of when that
-- happened.
CREATE TABLE archived_tasks (
    id          BIGINT PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    archived_at TIMESTAMP NOT NULL DEFAULT now()
);
