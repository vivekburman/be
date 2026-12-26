-- your answer here
select c.name as category, round(avg(price), 2) as avg_price
from products p
join categories c on c.category_id = p.category_id
group by c.name
having round(avg(price), 2) > 50
order by avg_price desc, category asc;