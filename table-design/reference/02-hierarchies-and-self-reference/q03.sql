CREATE TABLE comments (
    comment_id        SERIAL PRIMARY KEY,
    parent_comment_id INTEGER REFERENCES comments(comment_id) ON DELETE CASCADE,
    body              TEXT NOT NULL,
    path              TEXT NOT NULL
);
