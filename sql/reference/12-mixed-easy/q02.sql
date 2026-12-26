select o.order_id, o.customer_id, o.status
from orders o
left join payments pay on pay.order_id = o.order_id
where pay.payment_id is null
order by o.order_id;
