-- your answer here
select product_id, name, category_id, price, round(100.0 * price / sum(price) over (partition by category_id), 1) as pct_of_category
from products
order by category_id, pct_of_category desc, product_id;