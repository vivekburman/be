-- your answer here
select o.status, round(sum(ot.quantity * ot.unit_price), 2)
from orders o
join order_items ot on ot.order_id = o.order_id
group by o.status
order by o.status;
