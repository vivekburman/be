CREATE TABLE posts (
    post_id    SERIAL PRIMARY KEY,
    author_id  INTEGER NOT NULL,
    title      TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX posts_author_created_idx ON posts (author_id, created_at DESC);
