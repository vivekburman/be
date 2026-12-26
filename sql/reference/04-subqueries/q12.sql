WITH customer_spend AS (
  SELECT c.customer_id, c.country, sum(p.amount) AS total_spent
  FROM customers c
  JOIN orders o ON o.customer_id = c.customer_id
  JOIN payments p ON p.order_id = o.order_id
  GROUP BY c.customer_id, c.country
)
SELECT cs.country, cs.customer_id, cs.total_spent
FROM customer_spend cs
WHERE cs.total_spent = (
  SELECT max(cs2.total_spent) FROM customer_spend cs2 WHERE cs2.country = cs.country
)
ORDER BY cs.country, cs.customer_id;
