SELECT c.customer_id, c.first_name, c.last_name, sum(pay.amount) AS total_paid
FROM payments pay
JOIN orders o ON o.order_id = pay.order_id
JOIN customers c ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.first_name, c.last_name
ORDER BY total_paid DESC, c.customer_id
LIMIT 5;
