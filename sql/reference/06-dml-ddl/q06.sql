CREATE TABLE scratch_wishlists (
    wishlist_id   SERIAL PRIMARY KEY,
    customer_id   INTEGER NOT NULL REFERENCES customers(customer_id),
    product_id    INTEGER NOT NULL REFERENCES products(product_id),
    note          TEXT,
    added_on      DATE NOT NULL DEFAULT CURRENT_DATE,
    UNIQUE (customer_id, product_id)
);

SELECT column_name, data_type, is_nullable, column_default
FROM information_schema.columns
WHERE table_name = 'scratch_wishlists'
ORDER BY ordinal_position;
