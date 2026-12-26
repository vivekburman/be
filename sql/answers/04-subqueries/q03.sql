-- your answer here
select c.name as top_level_category, (
    select count(*)
    from products p
    join categories c2 on p.category_id = c2.category_id
    where c2.parent_category_id = c.category_id
) as total_products
from categories c
where c.parent_category_id is NULL
order by total_products desc, top_level_category;


-- select top.name as top_level_category, sum(pc.product_count) as total_products
-- from (
--   select category_id, count(*) as product_count
--   from products
--   group by category_id
-- ) pc
-- join categories child on child.category_id = pc.category_id
-- join categories top on top.category_id = child.parent_category_id
-- group by top.name
-- order by total_products desc, top_level_category asc;