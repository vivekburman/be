begin isolation level read committed;
select 'read committed' as level, current_setting('transaction_isolation') as actual;
rollback;

begin isolation level repeatable read;
select 'repeatable read' as level, current_setting('transaction_isolation') as actual;
rollback;

begin isolation level serializable;
select 'serializable' as level, current_setting('transaction_isolation') as actual;
rollback;
