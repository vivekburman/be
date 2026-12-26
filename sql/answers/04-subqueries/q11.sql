-- your answer here
with product_revenue as (
    select oi.product_id, sum(quantity * unit_price) as revenue
    from order_items oi
    join orders o on o.order_id = oi.order_id
    where o.status != 'cancelled'
    group by oi.product_id
),
category_revenue as (
    select p.category_id, sum(pr.revenue) as revenue
    from product_revenue pr
    join products p on p.product_id = pr.product_id
    group by p.category_id
)
select top.name as top_level_category, sum(cr.revenue) as revenue
from category_revenue cr
join categories child on child.category_id = cr.category_id
join categories top on top.category_id = child.parent_category_id
group by top.name
order by revenue desc, top_level_category asc;
