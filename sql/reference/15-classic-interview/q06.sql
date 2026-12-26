with monthly as (
  select date_trunc('month', payment_date)::date as pay_month, sum(amount) as monthly_total
  from payments
  group by date_trunc('month', payment_date)
)
select pay_month, monthly_total,
       round(monthly_total - lag(monthly_total) over (order by pay_month), 2) as change_from_prev_month
from monthly
order by pay_month;
