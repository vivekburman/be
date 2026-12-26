INSERT INTO products (name, category_id, price, description)
VALUES
  ('Scratch Widget A', 9, 19.99, 'test product A'),
  ('Scratch Widget B', 9, 24.99, 'test product B');

SELECT name, price
FROM products
WHERE name LIKE 'Scratch Widget%'
ORDER BY name;
