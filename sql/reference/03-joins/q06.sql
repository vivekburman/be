SELECT e.employee_id, e.name, count(o.order_id) AS order_count
FROM employees e
LEFT JOIN orders o ON o.employee_id = e.employee_id
GROUP BY e.employee_id, e.name
ORDER BY order_count DESC, e.name;
