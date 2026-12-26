-- your answer here
select product_id, category_id, price,
first_value(price) over(partition by category_id order by price asc rows between unbounded preceding and unbounded following) as cheapest_in_category,
last_value(price) over(partition by category_id order by price asc rows between unbounded preceding and unbounded following) as most_expensive_in_category
from products
order by category_id asc, price asc, product_id asc;