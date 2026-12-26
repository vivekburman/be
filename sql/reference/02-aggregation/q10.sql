SELECT status, count(DISTINCT customer_id) AS distinct_customers, count(*) AS order_count
FROM orders
GROUP BY status
ORDER BY status;
