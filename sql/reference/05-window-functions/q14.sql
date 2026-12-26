SELECT product_id, category_id, price,
       first_value(price) OVER w AS cheapest_in_category,
       last_value(price) OVER w AS most_expensive_in_category
FROM products
WINDOW w AS (
  PARTITION BY category_id ORDER BY price
  ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING
)
ORDER BY category_id, price, product_id;
