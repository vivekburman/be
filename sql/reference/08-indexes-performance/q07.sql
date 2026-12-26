SELECT customer_id, count(*) AS order_count
FROM orders
WHERE customer_id IN (1, 2, 3, 4, 5)
GROUP BY customer_id
ORDER BY customer_id;
