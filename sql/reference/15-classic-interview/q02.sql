select e.employee_id, e.name, e.salary, m.name as manager_name, m.salary as manager_salary,
       (m.salary - e.salary) as gap_to_manager
from employees e
join employees m on m.employee_id = e.manager_id
order by e.employee_id;
