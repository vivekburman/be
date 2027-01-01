SELECT c.category_id, c.name,
       round(100.0 * count(p.product_id) FILTER (WHERE p.price > 100) / nullif(count(p.product_id), 0), 1) AS pct_over_100
FROM categories c
LEFT JOIN products p ON p.category_id = c.category_id
GROUP BY c.category_id, c.name
ORDER BY c.category_id;
