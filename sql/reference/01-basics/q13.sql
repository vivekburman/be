SELECT product_id, name, upper(name) AS name_upper, length(name) AS name_length
FROM products
WHERE length(name) > 15
ORDER BY name_length DESC, product_id;
