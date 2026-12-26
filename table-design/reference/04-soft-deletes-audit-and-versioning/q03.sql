CREATE TABLE articles (
    article_id SERIAL PRIMARY KEY,
    title      TEXT NOT NULL,
    body       TEXT,
    updated_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE article_versions (
    version_id      SERIAL PRIMARY KEY,
    article_id      INTEGER NOT NULL REFERENCES articles(article_id) ON DELETE CASCADE,
    version_number  INTEGER NOT NULL,
    title           TEXT NOT NULL,
    body            TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT now(),
    UNIQUE (article_id, version_number)
);
