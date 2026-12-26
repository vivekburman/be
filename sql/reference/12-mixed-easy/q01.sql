select c.category_id, c.name,
       count(p.product_id) filter (where p.price > 50) as products_over_50
from categories c
left join products p on p.category_id = c.category_id
group by c.category_id, c.name
order by c.category_id;
