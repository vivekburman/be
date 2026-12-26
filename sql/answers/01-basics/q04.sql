-- your answer here
select name, price
from products
where name ilike '%pro%'
order by name, price;