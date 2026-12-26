select p.product_id, p.name,
       count(distinct o.customer_id) as distinct_buyers,
       round(avg(r.rating), 2) as avg_rating
from products p
join order_items oi on oi.product_id = p.product_id
join orders o on o.order_id = oi.order_id
join reviews r on r.product_id = p.product_id
group by p.product_id, p.name
having count(distinct o.customer_id) >= 3 and avg(r.rating) < 2
order by p.product_id;
