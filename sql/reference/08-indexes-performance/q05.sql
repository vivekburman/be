CREATE INDEX idx_products_attributes_gin ON products USING gin (attributes);

SELECT indexname, indexdef
FROM pg_indexes
WHERE indexname = 'idx_products_attributes_gin';
