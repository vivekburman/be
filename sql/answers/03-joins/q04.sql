-- your answer here
select e.employee_id as employee_id, e.name
from employees e
left join orders o on o.employee_id = e.employee_id
where o.order_id is null
order by employee_id;