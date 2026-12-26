SELECT c.name AS category, round(avg(p.price), 2) AS avg_price
FROM products p
JOIN categories c ON c.category_id = p.category_id
GROUP BY c.name
HAVING avg(p.price) > 50
ORDER BY avg_price DESC, c.name;
