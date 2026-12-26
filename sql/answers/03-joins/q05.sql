-- your answer here
select c.category_id as category_id, c.name
from products p
right join categories c on c.category_id = p.category_id
where p.product_id is NULL
order by category_id;
