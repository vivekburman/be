SELECT o.customer_id, p.payment_date,
       p.payment_date - lag(p.payment_date) OVER (
         PARTITION BY o.customer_id ORDER BY p.payment_date, p.payment_id
       ) AS days_since_last_payment
FROM payments p
JOIN orders o ON o.order_id = p.order_id
ORDER BY o.customer_id, p.payment_date, p.payment_id;
