SELECT e.employee_id, e.name
FROM employees e
LEFT JOIN orders o ON o.employee_id = e.employee_id
WHERE o.order_id IS NULL
ORDER BY e.employee_id;
