SELECT name, price,
       rank() OVER (ORDER BY price DESC) AS price_rank,
       dense_rank() OVER (ORDER BY price DESC) AS price_dense_rank
FROM products
WHERE category_id = 9
ORDER BY price DESC, name ASC;
