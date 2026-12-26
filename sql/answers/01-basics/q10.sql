-- your answer here
select name, price
from products
order by price, product_id
limit 5
offset 5;