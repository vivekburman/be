-- your answer here
select customer_id, payment_date, amount, sum(amount) over (partition by customer_id order by payment_date) as running_total
from orders o
join payments p on p.order_id = o.order_id
order by customer_id, payment_date;