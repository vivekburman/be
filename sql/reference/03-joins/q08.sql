SELECT c.customer_id, c.first_name, c.last_name, count(DISTINCT oi.product_id) AS distinct_products
FROM customers c
JOIN orders o ON o.customer_id = c.customer_id
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY c.customer_id, c.first_name, c.last_name
ORDER BY distinct_products DESC, c.customer_id
LIMIT 5;
