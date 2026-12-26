SELECT c.customer_id, c.first_name, o.order_id, o.order_date
FROM customers c
JOIN LATERAL (
  SELECT order_id, order_date
  FROM orders o
  WHERE o.customer_id = c.customer_id
  ORDER BY order_date DESC, order_id DESC
  LIMIT 1
) o ON true
ORDER BY c.customer_id;
