CREATE TABLE users (
    user_id  SERIAL PRIMARY KEY,
    username TEXT NOT NULL UNIQUE
);

CREATE TABLE conversations (
    conversation_id SERIAL PRIMARY KEY,
    created_at      TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE conversation_participants (
    conversation_id INTEGER NOT NULL REFERENCES conversations(conversation_id) ON DELETE CASCADE,
    user_id         INTEGER NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    PRIMARY KEY (conversation_id, user_id)
);

CREATE TABLE messages (
    message_id      SERIAL PRIMARY KEY,
    conversation_id INTEGER NOT NULL REFERENCES conversations(conversation_id) ON DELETE CASCADE,
    sender_id       INTEGER NOT NULL REFERENCES users(user_id),
    body            TEXT NOT NULL,
    sent_at         TIMESTAMP NOT NULL DEFAULT now()
);
