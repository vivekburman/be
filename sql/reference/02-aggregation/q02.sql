SELECT rating, count(*) AS review_count
FROM reviews
GROUP BY rating
ORDER BY rating;
