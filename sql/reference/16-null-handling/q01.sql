SELECT c.category_id, c.name,
       coalesce(round(avg(p.price), 2), 0) AS avg_price
FROM categories c
LEFT JOIN products p ON p.category_id = c.category_id
GROUP BY c.category_id, c.name
ORDER BY c.category_id;
