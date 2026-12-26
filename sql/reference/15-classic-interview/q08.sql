select c.category_id, c.name, sum(oi.quantity * oi.unit_price) as total_revenue
from categories c
join products p on p.category_id = c.category_id
join order_items oi on oi.product_id = p.product_id
group by c.category_id, c.name
order by total_revenue desc, c.category_id
limit 3;
