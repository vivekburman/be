SELECT o.customer_id, p.payment_id, p.amount,
       round(avg(p.amount) OVER (PARTITION BY o.customer_id), 2) AS customer_avg_amount
FROM payments p
JOIN orders o ON o.order_id = p.order_id
ORDER BY o.customer_id, p.payment_id;
