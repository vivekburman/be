CREATE TABLE products (
    product_id SERIAL PRIMARY KEY,
    sku        TEXT NOT NULL,
    name       TEXT NOT NULL,
    deleted_at TIMESTAMP
);

CREATE UNIQUE INDEX products_sku_active_idx ON products (sku) WHERE deleted_at IS NULL;
