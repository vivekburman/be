SELECT product_id, name, category_id, price,
       round(100.0 * price / sum(price) OVER (PARTITION BY category_id), 1) AS pct_of_category
FROM products
ORDER BY category_id, pct_of_category DESC, product_id;
