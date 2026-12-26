SELECT customer_id, first_name, last_name
FROM customers
WHERE city IS NULL
ORDER BY customer_id;
