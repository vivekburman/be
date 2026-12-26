ALTER TABLE products ADD COLUMN is_featured BOOLEAN NOT NULL DEFAULT false;

SELECT count(*) FROM products WHERE is_featured = false;
