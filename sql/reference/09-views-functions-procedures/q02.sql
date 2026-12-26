CREATE MATERIALIZED VIEW product_revenue_snapshot AS
SELECT product_id, sum(quantity * unit_price) AS revenue
FROM order_items
WHERE product_id = 1
GROUP BY product_id;

SELECT revenue FROM product_revenue_snapshot;

UPDATE order_items SET unit_price = unit_price + 1000 WHERE product_id = 1;

SELECT revenue FROM product_revenue_snapshot;

REFRESH MATERIALIZED VIEW product_revenue_snapshot;

SELECT revenue FROM product_revenue_snapshot;
