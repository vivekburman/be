-- your answer here
select name, price
from products
where price > all (
    select p.price as decor_price
    from products p
    join categories c on p.category_id = c.category_id
    where c.name = 'Decor'
)
order by price desc, name;