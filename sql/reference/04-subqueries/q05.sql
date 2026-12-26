SELECT c.customer_id, c.first_name, c.last_name
FROM customers c
WHERE NOT EXISTS (
  SELECT 1 FROM reviews r
  WHERE r.customer_id = c.customer_id AND r.rating = 1
)
ORDER BY c.customer_id;
