CREATE TABLE users (
    user_id    SERIAL PRIMARY KEY,
    username   TEXT NOT NULL UNIQUE,
    email      TEXT NOT NULL UNIQUE
);

CREATE TABLE posts (
    post_id    SERIAL PRIMARY KEY,
    user_id    INTEGER NOT NULL REFERENCES users(user_id),
    title      TEXT NOT NULL,
    body       TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);
