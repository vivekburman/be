-- your answer here
select e.name as employee, m.name as manager
from employees e
left join employees m on e.manager_id = m.employee_id
order by employee;