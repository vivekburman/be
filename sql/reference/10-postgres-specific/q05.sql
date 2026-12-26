SELECT tag, count(*)
FROM products, unnest(tags) AS tag
GROUP BY tag
ORDER BY tag;
