SELECT c.name AS category_name,
       count(p.product_id) AS product_count,
       round(100.0 * count(p.product_id) / (SELECT count(*) FROM products), 1) AS pct_of_total
FROM categories c
JOIN products p ON p.category_id = c.category_id
GROUP BY c.name
ORDER BY pct_of_total DESC, category_name;
