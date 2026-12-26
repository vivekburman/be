CREATE INDEX idx_customers_email_lower ON customers (lower(email));

SELECT indexname, indexdef
FROM pg_indexes
WHERE indexname = 'idx_customers_email_lower';
