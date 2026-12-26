-- your answer here
select c.customer_id, c.first_name, c.last_name
from customers c
where not exists (
    select 1
    from reviews r
    where c.customer_id = r.customer_id and r.rating = 1
)
order by c.customer_id;