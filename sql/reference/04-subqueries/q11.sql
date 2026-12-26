WITH product_revenue AS (
  SELECT oi.product_id, sum(oi.quantity * oi.unit_price) AS revenue
  FROM order_items oi
  JOIN orders o ON o.order_id = oi.order_id
  WHERE o.status <> 'cancelled'
  GROUP BY oi.product_id
),
category_revenue AS (
  SELECT p.category_id, sum(pr.revenue) AS revenue
  FROM product_revenue pr
  JOIN products p ON p.product_id = pr.product_id
  GROUP BY p.category_id
)
SELECT top.name AS top_level_category, sum(cr.revenue) AS revenue
FROM category_revenue cr
JOIN categories child ON child.category_id = cr.category_id
JOIN categories top ON top.category_id = child.parent_category_id
GROUP BY top.name
ORDER BY revenue DESC, top_level_category ASC;
