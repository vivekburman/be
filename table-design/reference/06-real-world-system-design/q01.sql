CREATE TABLE urls (
    url_id     SERIAL PRIMARY KEY,
    short_code TEXT NOT NULL UNIQUE,
    long_url   TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE url_clicks (
    click_id   SERIAL PRIMARY KEY,
    url_id     INTEGER NOT NULL REFERENCES urls(url_id) ON DELETE CASCADE,
    clicked_at TIMESTAMP NOT NULL DEFAULT now()
);
