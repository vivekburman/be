-- your answer here
select o.order_id, c.first_name, c.last_name, o.order_date, o.status
from orders o
join customers c on c.customer_id = o.customer_id
order by order_id;