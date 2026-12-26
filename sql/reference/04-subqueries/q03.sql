SELECT top.name AS top_level_category, sum(pc.product_count) AS total_products
FROM (
  SELECT category_id, count(*) AS product_count
  FROM products
  GROUP BY category_id
) pc
JOIN categories child ON child.category_id = pc.category_id
JOIN categories top ON top.category_id = child.parent_category_id
GROUP BY top.name
ORDER BY total_products DESC, top_level_category ASC;
