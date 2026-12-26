SELECT e.name, e.salary
FROM employees e
WHERE e.salary > (
  SELECT avg(e2.salary)
  FROM employees e2
  WHERE e2.manager_id = e.manager_id
)
ORDER BY e.name;
