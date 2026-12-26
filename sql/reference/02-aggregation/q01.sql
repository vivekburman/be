SELECT country, count(*) AS customer_count
FROM customers
GROUP BY country
ORDER BY country;
