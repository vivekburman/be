SELECT category_id, name, price
FROM (
  SELECT category_id, name, price,
         row_number() OVER (PARTITION BY category_id ORDER BY price ASC, name ASC) AS rn
  FROM products
) ranked
WHERE rn = 1
ORDER BY category_id;
