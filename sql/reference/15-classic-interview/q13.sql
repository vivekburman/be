select a.product_id as product_a, a.name as name_a,
       b.product_id as product_b, b.name as name_b,
       a.category_id, a.price
from products a
join products b on a.category_id = b.category_id
                and a.price = b.price
                and a.product_id < b.product_id
order by a.category_id, a.price, a.product_id;
