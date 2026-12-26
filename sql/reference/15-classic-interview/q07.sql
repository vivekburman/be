select e.employee_id, e.name, count(o.order_id) as orders_processed
from employees e
left join orders o on o.employee_id = e.employee_id
group by e.employee_id, e.name
order by e.employee_id;
