SELECT e.employee_id, e.name,
       count(o.order_id) AS order_count,
       count(DISTINCT o.customer_id) AS distinct_customer_count
FROM employees e
LEFT JOIN orders o ON o.employee_id = e.employee_id
GROUP BY e.employee_id, e.name
ORDER BY e.employee_id;
