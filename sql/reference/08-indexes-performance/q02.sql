CREATE INDEX idx_order_items_order_product ON order_items (order_id, product_id);

SELECT indexname, indexdef
FROM pg_indexes
WHERE indexname = 'idx_order_items_order_product';
