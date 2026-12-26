-- your answer here
select customer_id, payment_date, amount, round(moving_avg_3, 2)
from (
    select customer_id, payment_date, amount, avg(amount) over(partition by customer_id order by payment_date rows between 2 preceding and current row) as moving_avg_3
    from payments p
    join orders o on o.order_id = p.order_id
)
order by customer_id, payment_date;