-- your answer here
select order_id, order_date
from orders
where status = 'cancelled'
order by order_date, order_id;