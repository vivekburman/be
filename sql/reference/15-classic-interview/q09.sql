select o.customer_id, count(distinct p.category_id) as categories_covered
from orders o
join order_items oi on oi.order_id = o.order_id
join products p on p.product_id = oi.product_id
group by o.customer_id
having count(distinct p.category_id) >= 5
order by o.customer_id;
