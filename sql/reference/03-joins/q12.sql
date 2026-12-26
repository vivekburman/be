SELECT o.order_id,
       count(DISTINCT oi.product_id) AS distinct_product_count,
       round(sum(oi.quantity * oi.unit_price), 2) AS order_total
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY o.order_id
HAVING count(DISTINCT oi.product_id) = 3
ORDER BY order_total DESC, o.order_id;
