INSERT INTO customers (first_name, last_name, email, city, country, signup_date)
VALUES ('Alice', 'Smith', 'alice.smith1@example.com', 'Vancouver', 'Canada', '2024-01-01')
ON CONFLICT (email) DO UPDATE SET city = excluded.city, country = excluded.country;

SELECT first_name, last_name, email, city, country
FROM customers
WHERE email = 'alice.smith1@example.com';
