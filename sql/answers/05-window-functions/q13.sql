-- your answer here
select product_id, name, category_id, price,
round(percent_rank() over(partition by category_id order by price asc)::numeric, 4) as price_percent_rank
from products
order by category_id asc, price asc, product_id asc;