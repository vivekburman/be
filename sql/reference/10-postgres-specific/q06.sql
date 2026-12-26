SELECT product_id, name
FROM products
WHERE to_tsvector('english', name) @@ to_tsquery('english', 'phone | tablet')
ORDER BY product_id;
