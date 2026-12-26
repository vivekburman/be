CREATE TABLE rate_limit_counters (
    api_key        TEXT NOT NULL,
    window_start   TIMESTAMP NOT NULL,
    request_count  INTEGER NOT NULL DEFAULT 0,
    PRIMARY KEY (api_key, window_start)
);
