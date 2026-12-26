SELECT status, count(*) AS order_count
FROM orders
GROUP BY status
HAVING count(*) > 40
ORDER BY order_count DESC, status;
