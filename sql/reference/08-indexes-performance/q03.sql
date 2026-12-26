CREATE INDEX idx_orders_cancelled ON orders (order_id) WHERE status = 'cancelled';

SELECT indexname, indexdef
FROM pg_indexes
WHERE indexname = 'idx_orders_cancelled';
