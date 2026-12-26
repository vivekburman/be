SELECT name, price,
       sum(price) OVER (ORDER BY price, name ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) AS running_sum_rows,
       sum(price) OVER (ORDER BY price RANGE BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW) AS running_sum_range
FROM products
WHERE category_id = 9
ORDER BY price, name;
