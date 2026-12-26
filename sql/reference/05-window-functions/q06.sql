SELECT product_id, name, price,
       ntile(4) OVER (ORDER BY price, product_id) AS price_quartile
FROM products
ORDER BY price_quartile, price, product_id;
