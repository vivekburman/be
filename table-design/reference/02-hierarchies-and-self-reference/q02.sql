CREATE TABLE categories (
    category_id SERIAL PRIMARY KEY,
    name        TEXT NOT NULL
);

CREATE TABLE category_paths (
    ancestor_id   INTEGER NOT NULL REFERENCES categories(category_id) ON DELETE CASCADE,
    descendant_id INTEGER NOT NULL REFERENCES categories(category_id) ON DELETE CASCADE,
    depth         INTEGER NOT NULL,
    PRIMARY KEY (ancestor_id, descendant_id)
);
