SELECT e.employee_id, e.name,
       round(100.0 * count(o.order_id) FILTER (WHERE o.status = 'cancelled') / nullif(count(o.order_id), 0), 1) AS pct_cancelled
FROM employees e
LEFT JOIN orders o ON o.employee_id = e.employee_id
GROUP BY e.employee_id, e.name
ORDER BY e.employee_id;
