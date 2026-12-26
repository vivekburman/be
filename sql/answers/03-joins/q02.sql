-- your answer here
select o.order_id as order_id, p.name as product_name, oi.quantity
from orders o
join order_items oi on oi.order_id = o.order_id
join products p on p.product_id = oi.product_id
where o.status = 'cancelled'
order by o.order_id, product_name;