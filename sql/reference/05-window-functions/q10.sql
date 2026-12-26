SELECT o.customer_id, p.payment_date, p.amount,
       round(avg(p.amount) OVER (
         PARTITION BY o.customer_id
         ORDER BY p.payment_date, p.payment_id
         ROWS BETWEEN 2 PRECEDING AND CURRENT ROW
       ), 2) AS moving_avg_3
FROM payments p
JOIN orders o ON o.order_id = p.order_id
ORDER BY o.customer_id, p.payment_date, p.payment_id;
