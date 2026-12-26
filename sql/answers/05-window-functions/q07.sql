-- your answer here
-- select customer_id, payment_id, amount, round(customer_avg_amount, 2)
-- from (
--     select customer_id, payment_id, amount, avg(amount) over (partition by customer_id) as customer_avg_amount
--     from orders o
--     join payments p on p.order_id = o.order_id
-- )
-- order by customer_id, payment_id;


select customer_id, payment_id, amount, round(customer_avg_amount, 2)
from (
    select customer_id, payment_id, amount, (
        select avg(amount)
        from orders o2
        join payments p on p.order_id = o2.order_id
        where o2.customer_id = o.customer_id
    ) as customer_avg_amount
    from orders o
    join payments p on p.order_id = o.order_id
)
order by customer_id, payment_id;