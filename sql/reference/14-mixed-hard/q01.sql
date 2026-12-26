with months as (
  select distinct o.customer_id,
         date_trunc('month', p.payment_date)::date as pay_month
  from payments p
  join orders o on o.order_id = p.order_id
),
numbered as (
  select customer_id, pay_month,
         row_number() over (partition by customer_id order by pay_month) as rn
  from months
),
islands as (
  select customer_id,
         (pay_month - (rn || ' months')::interval)::date as grp
  from numbered
),
streaks as (
  select customer_id, grp, count(*) as streak_length
  from islands
  group by customer_id, grp
)
select customer_id, max(streak_length) as streak_length
from streaks
group by customer_id
order by customer_id;
