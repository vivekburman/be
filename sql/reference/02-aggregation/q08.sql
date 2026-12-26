SELECT date_trunc('month', o.order_date)::date AS month,
       count(DISTINCT o.order_id) AS order_count,
       round(sum(oi.quantity * oi.unit_price), 2) AS revenue
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
WHERE o.status = 'delivered'
GROUP BY month
ORDER BY month;
