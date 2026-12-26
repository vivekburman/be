SELECT first_name, last_name, signup_date, EXTRACT(month FROM signup_date)::int AS signup_month
FROM customers
WHERE EXTRACT(month FROM signup_date) BETWEEN 4 AND 6
ORDER BY signup_date, customer_id;
