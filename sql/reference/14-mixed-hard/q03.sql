with ranked_orders as (
  select customer_id, order_id, order_date, status,
         row_number() over (partition by customer_id order by order_date desc, order_id desc) as rn
  from orders
)
select r.customer_id
from ranked_orders r
where r.rn = 1 and r.status = 'cancelled'
  and exists (
    select 1 from orders o2
    where o2.customer_id = r.customer_id and o2.status = 'delivered'
  )
order by r.customer_id;
