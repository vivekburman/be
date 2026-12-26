select o.order_id, o.customer_id, o.order_date,
       sum(oi.quantity * oi.unit_price) as order_total
from orders o
join order_items oi on oi.order_id = o.order_id
where o.status = 'delivered'
group by o.order_id, o.customer_id, o.order_date
order by o.order_id;
