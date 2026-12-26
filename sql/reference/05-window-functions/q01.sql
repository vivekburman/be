SELECT category_id, name, price,
       row_number() OVER (PARTITION BY category_id ORDER BY price DESC, name ASC) AS price_rank
FROM products
ORDER BY category_id, price_rank;
