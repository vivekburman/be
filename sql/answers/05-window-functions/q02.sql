-- your answer here
select name, price, rank() over (partition by category_id order by price desc) as price_rank, dense_rank() over (partition by category_id order by price desc) as price_dense_rank
from products
where category_id = 9
order by price desc, name;