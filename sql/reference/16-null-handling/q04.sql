SELECT category_id,
       count(CASE WHEN price < 50 THEN 1 END)                  AS cheap_count,
       count(CASE WHEN price BETWEEN 50 AND 150 THEN 1 END)    AS mid_count,
       count(CASE WHEN price > 150 THEN 1 END)                 AS expensive_count
FROM products
GROUP BY category_id
ORDER BY category_id;
