begin;

update products set price = 1.00 where product_id = 1;
select product_id, price from products where product_id = 1;

rollback;

select product_id, price from products where product_id = 1;
