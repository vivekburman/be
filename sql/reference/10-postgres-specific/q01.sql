SELECT product_id, name, attributes->>'color' AS color, attributes->'weight_kg' AS weight_kg
FROM products
WHERE product_id IN (1, 2, 3)
ORDER BY product_id;
