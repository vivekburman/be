CREATE TABLE posts (
    post_id SERIAL PRIMARY KEY,
    title   TEXT NOT NULL
);

CREATE TABLE videos (
    video_id SERIAL PRIMARY KEY,
    title    TEXT NOT NULL
);

CREATE TABLE comments (
    comment_id SERIAL PRIMARY KEY,
    post_id    INTEGER REFERENCES posts(post_id) ON DELETE CASCADE,
    video_id   INTEGER REFERENCES videos(video_id) ON DELETE CASCADE,
    body       TEXT NOT NULL,
    CHECK (num_nonnulls(post_id, video_id) = 1)
);
