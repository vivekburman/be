-- your answer here
select c.name as category, o.status
from (select name from categories where parent_category_id is null) c
cross join (select distinct status from orders) o
order by category, status;