CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    email   TEXT NOT NULL
);

CREATE UNIQUE INDEX users_email_lower_idx ON users (lower(email));
