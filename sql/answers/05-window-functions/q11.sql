-- your answer here
select name, price, sum(price) over(partition by category_id order by price, name rows between unbounded preceding and current row) as running_sum_rows, sum(price) over(partition by category_id order by price range between unbounded preceding and current row) as running_sum_range
from products
where category_id = 9
order by price, name;