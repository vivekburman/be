-- your answer here
select customer_id, payment_date, amount, lead(amount) over(partition by customer_id order by payment_date) as next_payment_amount
from orders o
join payments p on p.order_id = o.order_id
order by customer_id, payment_date;