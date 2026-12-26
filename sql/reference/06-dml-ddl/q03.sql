UPDATE products SET price = round(price * 1.10, 2) WHERE category_id = 9;

SELECT name, price
FROM products
WHERE category_id = 9
ORDER BY name;
