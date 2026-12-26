with spend as (
  select o.customer_id, sum(oi.quantity * oi.unit_price) as total_spend
  from orders o
  join order_items oi on oi.order_id = o.order_id
  group by o.customer_id
)
select customer_id, total_spend
from spend
where total_spend > (select avg(total_spend) from spend)
order by customer_id;
