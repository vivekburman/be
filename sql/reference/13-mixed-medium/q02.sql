with avgs as (
  select product_id, name, category_id, price,
         avg(price) over (partition by category_id) as category_avg
  from products
)
select product_id, name, category_id, price, round(category_avg, 2) as category_avg
from avgs
where price > category_avg
order by category_id, product_id;
