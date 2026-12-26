SELECT o.customer_id, p.payment_date, p.amount,
       sum(p.amount) OVER (
         PARTITION BY o.customer_id
         ORDER BY p.payment_date, p.payment_id
         ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
       ) AS running_total
FROM payments p
JOIN orders o ON o.order_id = p.order_id
ORDER BY o.customer_id, p.payment_date, p.payment_id;
