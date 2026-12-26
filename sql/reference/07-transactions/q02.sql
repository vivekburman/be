begin;

create temporary table scratch_savepoint_demo (id int, label text);
insert into scratch_savepoint_demo values (1, 'kept');

savepoint sp1;
insert into scratch_savepoint_demo values (2, 'discarded');
rollback to savepoint sp1;

insert into scratch_savepoint_demo values (3, 'also kept');

select id, label from scratch_savepoint_demo order by id;

rollback;
