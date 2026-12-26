CREATE VIEW active_orders AS
SELECT o.order_id, c.first_name, c.last_name, o.status
FROM orders o
JOIN customers c ON c.customer_id = o.customer_id
WHERE o.status != 'cancelled';

SELECT count(*) FROM active_orders;
