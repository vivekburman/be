-- your answer here
select product_id, name, price, ntile(4) over (order by price, product_id) as price_quartile
from products
order by price_quartile, price, product_id;