-- your answer here
select first_name, last_name, signup_date
from customers
where country = 'USA' and signup_date > '2022-06-01';