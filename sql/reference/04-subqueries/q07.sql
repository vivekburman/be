SELECT name, price
FROM products
WHERE price > ALL (
  SELECT price FROM products
  WHERE category_id = (SELECT category_id FROM categories WHERE name = 'Decor')
)
ORDER BY price DESC, name ASC;
