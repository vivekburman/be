-- your answer here
-- select e.name, e.salary
-- from (
--     select m.manager_id as manager_id, avg(m.salary) as avg_salary
--     from employees m
--     group by m.manager_id
-- ) as manager_table
-- join employees e on e.manager_id = manager_table.manager_id and e.salary > manager_table.avg_salary
-- order by e.name;
select e.name, e.salary
from employees e
where e.salary > (
    select avg(salary)
    from employees e2
    where e2.manager_id = e.manager_id
)
order by e.name;