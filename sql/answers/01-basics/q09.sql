-- your answer here
select concat(first_name, ' ', last_name) as full_name, email
from customers
order by full_name, email;