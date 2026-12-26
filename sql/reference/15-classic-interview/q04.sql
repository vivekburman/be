select name, count(*) as occurrences
from products
group by name
having count(*) > 1
order by name;
