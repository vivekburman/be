SELECT customer_id,
       count(*) FILTER (WHERE status = 'pending')   AS pending_count,
       count(*) FILTER (WHERE status = 'shipped')    AS shipped_count,
       count(*) FILTER (WHERE status = 'delivered')  AS delivered_count,
       count(*) FILTER (WHERE status = 'cancelled')  AS cancelled_count
FROM orders
GROUP BY customer_id
ORDER BY customer_id;
