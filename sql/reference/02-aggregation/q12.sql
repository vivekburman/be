SELECT EXTRACT(quarter FROM order_date)::int AS quarter, status, count(*) AS order_count
FROM orders
GROUP BY quarter, status
ORDER BY quarter, status;
