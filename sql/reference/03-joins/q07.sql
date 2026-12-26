SELECT e.employee_id, e.name, o.order_id, o.order_date
FROM employees e
LEFT JOIN orders o ON o.employee_id = e.employee_id AND o.status = 'shipped'
WHERE e.employee_id IN (4, 5, 6, 10)
ORDER BY e.employee_id, o.order_id;
