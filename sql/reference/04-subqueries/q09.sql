SELECT c.customer_id, c.first_name, c.last_name
FROM customers c
WHERE c.customer_id IN (
  SELECT customer_id FROM orders WHERE status = 'cancelled'
  INTERSECT
  SELECT customer_id FROM reviews WHERE rating = 1
)
ORDER BY c.customer_id;
