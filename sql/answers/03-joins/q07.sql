-- your answer here
select e.employee_id as employee_id, e.name, o.order_id, o.order_date
from employees e
left join orders o on o.employee_id = e.employee_id and status = 'shipped'
where e.employee_id in (4,5,6,10)
order by employee_id, order_id;