CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    name    TEXT NOT NULL
);

CREATE TABLE trips (
    trip_id       SERIAL PRIMARY KEY,
    rider_id      INTEGER NOT NULL REFERENCES users(user_id),
    driver_id     INTEGER REFERENCES users(user_id),
    status        TEXT NOT NULL CHECK (status IN ('requested', 'matched', 'in_progress', 'completed', 'cancelled')),
    requested_at  TIMESTAMP NOT NULL DEFAULT now(),
    completed_at  TIMESTAMP,
    fare_amount   NUMERIC(10,2)
);
