-- your answer here
select customer_id, first_name, last_name
from customers
where city is null
order by customer_id;