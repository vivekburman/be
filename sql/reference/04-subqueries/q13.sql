SELECT o.order_id,
       round(sum(oi.quantity * oi.unit_price), 2) AS order_total,
       round(100.0 * sum(oi.quantity * oi.unit_price) / (
         SELECT avg(sub.total) FROM (
           SELECT sum(oi2.quantity * oi2.unit_price) AS total
           FROM orders o2
           JOIN order_items oi2 ON oi2.order_id = o2.order_id
           WHERE o2.status <> 'cancelled'
           GROUP BY o2.order_id
         ) sub
       ), 1) AS pct_of_avg_order
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
WHERE o.status <> 'cancelled'
GROUP BY o.order_id
ORDER BY o.order_id;
