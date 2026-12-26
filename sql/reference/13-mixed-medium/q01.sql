with spend as (
  select o.customer_id, oi.product_id, p.name,
         sum(oi.quantity * oi.unit_price) as total_spent
  from orders o
  join order_items oi on oi.order_id = o.order_id
  join products p on p.product_id = oi.product_id
  group by o.customer_id, oi.product_id, p.name
),
ranked as (
  select *, rank() over (partition by customer_id order by total_spent desc) as rnk
  from spend
)
select customer_id, product_id, name, total_spent
from ranked
where rnk = 1
order by customer_id, product_id;
