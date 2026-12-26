SELECT first_name, last_name, signup_date
FROM customers
WHERE country = 'USA' AND signup_date > DATE '2022-06-01'
ORDER BY signup_date;
