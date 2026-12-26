SELECT product_id, name, price,
       CASE
         WHEN price < 20 THEN 'budget'
         WHEN price < 100 THEN 'mid-range'
         ELSE 'premium'
       END AS price_tier
FROM products
ORDER BY price, product_id;
