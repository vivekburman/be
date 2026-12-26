select parent.category_id as parent_category_id, parent.name as parent_category_name,
       sum(oi.quantity * oi.unit_price) as total_revenue
from categories parent
join categories child on child.parent_category_id = parent.category_id
join products p on p.category_id = child.category_id
join order_items oi on oi.product_id = p.product_id
group by parent.category_id, parent.name
order by parent.category_id;
