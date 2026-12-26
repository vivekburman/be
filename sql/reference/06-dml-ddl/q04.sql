DELETE FROM reviews
WHERE rating = 1
  AND product_id IN (SELECT product_id FROM products WHERE category_id = 9);

SELECT count(*)
FROM reviews
WHERE rating = 1
  AND product_id IN (SELECT product_id FROM products WHERE category_id = 9);
