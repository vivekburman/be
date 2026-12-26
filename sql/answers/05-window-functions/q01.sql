-- your answer here
select category_id, name, price, row_number() over(partition by category_id order by price desc, name asc) as price_rank
from products
order by category_id, price_rank;