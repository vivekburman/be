-- your answer here
select country, count(*) as customer_count
from customers
group by country
order by country;