-- your answer here
select product_id, name, price, (
    select round(avg(p2.price), 2)
    from products p2
    where p.category_id = p2.category_id
) as category_avg_price
from products p
order by product_id;