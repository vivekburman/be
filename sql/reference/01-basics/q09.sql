SELECT first_name || ' ' || last_name AS full_name, email
FROM customers
ORDER BY full_name, email;
