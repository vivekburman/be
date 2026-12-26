INSERT INTO customers (first_name, last_name, email, city, country, signup_date)
VALUES ('Nora', 'Ellison', 'nora.ellison@example.com', 'Austin', 'USA', '2024-03-15');

SELECT first_name, last_name, email, city, country, signup_date
FROM customers
WHERE email = 'nora.ellison@example.com';
