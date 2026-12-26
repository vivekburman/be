select m.employee_id as manager_id, m.name as manager_name,
       count(e.employee_id) as direct_reports, sum(e.salary) as team_salary
from employees m
join employees e on e.manager_id = m.employee_id
group by m.employee_id, m.name
order by m.employee_id;
