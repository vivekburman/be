with monthly as (
  select date_trunc('month', payment_date)::date as pay_month, sum(amount) as monthly_total
  from payments
  group by date_trunc('month', payment_date)
)
select pay_month, monthly_total,
       sum(monthly_total) over (order by pay_month rows between unbounded preceding and current row) as running_total
from monthly
order by pay_month;
