-- your answer here
select e.employee_id as employee_id, e.name, count(o.order_id) as order_count
from employees e
left join orders o on o.employee_id = e.employee_id
group by e.employee_id
order by order_count desc, e.name;