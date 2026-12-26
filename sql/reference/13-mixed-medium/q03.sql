with totals as (
  select o.order_id, o.customer_id,
         sum(oi.quantity * oi.unit_price) as order_total
  from orders o
  join order_items oi on oi.order_id = o.order_id
  group by o.order_id, o.customer_id
),
ranked as (
  select *, dense_rank() over (partition by customer_id order by order_total desc) as rnk
  from totals
)
select customer_id, order_id, order_total
from ranked
where rnk = 2
order by customer_id;
