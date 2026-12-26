CREATE TABLE folders (
    folder_id SERIAL PRIMARY KEY,
    parent_id INTEGER REFERENCES folders(folder_id) ON DELETE CASCADE,
    name      TEXT NOT NULL,
    UNIQUE (parent_id, name)
);
