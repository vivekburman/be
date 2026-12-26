SELECT product_id, name, category_id, price,
       round(percent_rank() OVER (PARTITION BY category_id ORDER BY price)::numeric, 4) AS price_percent_rank
FROM products
ORDER BY category_id, price, product_id;
