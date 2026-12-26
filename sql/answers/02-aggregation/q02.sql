-- your answer here
select rating, count(*) as review_count
from reviews
group by rating
order by rating;