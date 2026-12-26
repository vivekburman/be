CREATE TABLE projects (
    project_id SERIAL PRIMARY KEY,
    name       TEXT NOT NULL
);

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    name    TEXT NOT NULL
);

CREATE TABLE tasks (
    task_id    SERIAL PRIMARY KEY,
    project_id INTEGER NOT NULL REFERENCES projects(project_id),
    title      TEXT NOT NULL,
    created_by INTEGER REFERENCES users(user_id) ON DELETE SET NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    deleted_at TIMESTAMP
);

CREATE UNIQUE INDEX tasks_project_title_active_idx ON tasks (project_id, title) WHERE deleted_at IS NULL;
