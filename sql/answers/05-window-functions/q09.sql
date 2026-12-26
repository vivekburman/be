-- your answer here
with cp as (
    select category_id, name, price, row_number() over (partition by category_id order by price, name) as cheapest_product
    from products
)
select category_id, name, price
from cp
where cheapest_product = 1
order by category_id;