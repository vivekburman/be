-- your answer here
select status, count(*) as order_count
from orders
group by status
having count(*) > 40
order by order_count desc, status asc;