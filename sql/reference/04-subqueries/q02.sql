SELECT p.product_id, p.name, p.price,
       (SELECT round(avg(p2.price), 2)
        FROM products p2
        WHERE p2.category_id = p.category_id) AS category_avg_price
FROM products p
ORDER BY p.product_id;
