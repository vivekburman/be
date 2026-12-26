select category_id,
       percentile_cont(0.5) within group (order by price) as median_price
from products
group by category_id
order by category_id;
