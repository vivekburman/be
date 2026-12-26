-- your answer here
select category_id, name, price, first_value(name) over (partition by category_id order by price, name) as cheapest_in_category
from products
order by category_id, price, name;