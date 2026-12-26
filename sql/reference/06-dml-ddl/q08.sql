ALTER TABLE products ADD CONSTRAINT chk_products_price_positive CHECK (price > 0);

SELECT conname, pg_get_constraintdef(oid) AS definition
FROM pg_constraint
WHERE conname = 'chk_products_price_positive';
