CREATE INDEX idx_orders_customer_id ON orders (customer_id);

SELECT indexname, indexdef
FROM pg_indexes
WHERE indexname = 'idx_orders_customer_id';
