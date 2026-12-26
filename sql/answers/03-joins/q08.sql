-- your answer here
select c.customer_id as customer_id, c.first_name, c.last_name, count(distinct(oi.product_id)) as distinct_products
from customers c
join orders o on o.customer_id = c.customer_id
join order_items oi on oi.order_id = o.order_id
group by c.customer_id
order by distinct_products desc, customer_id
limit 5;