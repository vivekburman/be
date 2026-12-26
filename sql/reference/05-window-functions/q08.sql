SELECT category_id, name, price,
       first_value(name) OVER (
         PARTITION BY category_id ORDER BY price ASC, name ASC
       ) AS cheapest_in_category
FROM products
ORDER BY category_id, price, name;
