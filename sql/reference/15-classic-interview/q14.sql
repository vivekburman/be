select 'customer' as role, customer_id as person_id, first_name || ' ' || last_name as full_name
from customers
union all
select 'employee' as role, employee_id as person_id, name as full_name
from employees
order by full_name, role, person_id;
