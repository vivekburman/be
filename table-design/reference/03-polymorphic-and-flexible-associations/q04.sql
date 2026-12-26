CREATE TABLE tickets (
    ticket_id SERIAL PRIMARY KEY,
    subject   TEXT NOT NULL
);

CREATE TABLE projects (
    project_id SERIAL PRIMARY KEY,
    name       TEXT NOT NULL
);

CREATE TABLE tasks (
    task_id SERIAL PRIMARY KEY,
    title   TEXT NOT NULL
);

CREATE TABLE attachments (
    attachment_id SERIAL PRIMARY KEY,
    ticket_id     INTEGER REFERENCES tickets(ticket_id) ON DELETE CASCADE,
    project_id    INTEGER REFERENCES projects(project_id) ON DELETE CASCADE,
    task_id       INTEGER REFERENCES tasks(task_id) ON DELETE CASCADE,
    file_url      TEXT NOT NULL,
    CHECK (num_nonnulls(ticket_id, project_id, task_id) = 1)
);
