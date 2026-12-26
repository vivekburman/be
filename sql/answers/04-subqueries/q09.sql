-- your answer here
-- your answer here
select c.customer_id as customer_id, first_name, last_name
from customers c
join orders o on c.customer_id = o.customer_id
where o.status = 'cancelled'
intersect
select c.customer_id as customer_id, first_name, last_name
from customers c
join reviews r on r.customer_id = c.customer_id
where r.rating = 1
order by customer_id
