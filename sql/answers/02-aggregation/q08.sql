-- your answer here
select date_trunc('month', o.order_date)::date as month, count(*) as order_count, sum(p.amount) as revenue
from orders o
join payments p on p.order_id = o.order_id
where o.status = 'delivered'
group by date_trunc('month', o.order_date)::date
order by month;