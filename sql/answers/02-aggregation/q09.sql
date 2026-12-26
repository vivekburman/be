-- your answer here
select e.name as manager, count(*) as direct_reports
from employees e
join employees m on m.manager_id = e.employee_id
group by e.name
order by direct_reports desc, manager;