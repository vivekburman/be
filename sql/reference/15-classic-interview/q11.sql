select c.customer_id, c.signup_date, min(o.order_date) as first_order_date,
       (min(o.order_date) - c.signup_date) as days_to_first_order
from customers c
join orders o on o.customer_id = c.customer_id
group by c.customer_id, c.signup_date
order by c.customer_id;
