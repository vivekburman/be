SELECT m.name AS manager, count(*) AS direct_reports
FROM employees e
JOIN employees m ON m.employee_id = e.manager_id
GROUP BY m.name
ORDER BY direct_reports DESC, manager;
