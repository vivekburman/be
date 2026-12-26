CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    name    TEXT NOT NULL
);

CREATE TABLE notifications (
    notification_id SERIAL PRIMARY KEY,
    user_id         INTEGER NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    type            TEXT NOT NULL,
    payload         JSONB,
    read_at         TIMESTAMP,
    created_at      TIMESTAMP NOT NULL DEFAULT now()
);
