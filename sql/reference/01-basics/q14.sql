SELECT customer_id, first_name, last_name, country
FROM customers
WHERE country IN ('USA', 'Canada', 'UK')
ORDER BY country, customer_id;
