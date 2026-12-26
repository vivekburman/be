-- your answer here
select c.customer_id as customer_id, c.first_name, c.last_name
from customers c
where exists (
    select 1
    from orders o
    where o.customer_id = c.customer_id and o.status = 'cancelled'
)
order by c.customer_id;