SELECT c.customer_id, c.first_name, c.last_name
FROM customers c
WHERE EXISTS (
  SELECT 1 FROM orders o
  WHERE o.customer_id = c.customer_id
  AND o.status = 'cancelled'
  AND EXISTS (
    SELECT 1
    FROM order_items oi
    JOIN products p ON p.product_id = oi.product_id
    JOIN categories cat ON cat.category_id = p.category_id
    WHERE oi.order_id = o.order_id
    AND (cat.category_id = 1 OR cat.parent_category_id = 1)
  )
)
ORDER BY c.customer_id;
