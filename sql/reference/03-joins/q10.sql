SELECT mgr.name AS manager_name, rep.name AS report_name
FROM employees mgr
FULL OUTER JOIN employees rep ON rep.manager_id = mgr.employee_id
ORDER BY manager_name NULLS FIRST, report_name NULLS FIRST;
