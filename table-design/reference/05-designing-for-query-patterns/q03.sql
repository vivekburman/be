CREATE TABLE daily_sales_summary (
    sale_date    DATE PRIMARY KEY,
    total_sales  NUMERIC(12,2) NOT NULL DEFAULT 0,
    order_count  INTEGER NOT NULL DEFAULT 0
);
