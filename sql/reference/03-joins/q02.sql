SELECT o.order_id, p.name AS product_name, oi.quantity
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
JOIN products p ON p.product_id = oi.product_id
WHERE o.status = 'cancelled'
ORDER BY o.order_id, p.name;
