-- your answer here
select customer_id, payment_date, payment_date - lag(payment_date, 1) over (partition by customer_id order by payment_date) as days_since_last_payment
from orders o
join payments p on p.order_id = o.order_id
order by customer_id, payment_date;