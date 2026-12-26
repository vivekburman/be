-- your answer here
select c.customer_id, c.first_name, c.last_name, sum(p.amount) as total_paid
from customers c
join orders o on c.customer_id = o.customer_id
join payments p on p.order_id = o.order_id
group by c.customer_id, c.first_name, c.last_name
order by total_paid desc
limit 5;