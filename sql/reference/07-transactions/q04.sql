begin;

select product_id, price from products where product_id = 1 for update;

select c.relname, l.mode, l.granted
from pg_locks l
join pg_class c on c.oid = l.relation
where l.pid = pg_backend_pid() and c.relname = 'products';

rollback;
