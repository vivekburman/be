SELECT order_id, order_date
FROM orders
WHERE status = 'cancelled'
ORDER BY order_date, order_id;
