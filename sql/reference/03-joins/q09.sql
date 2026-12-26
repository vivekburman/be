SELECT c.name AS category, o.status
FROM (SELECT name FROM categories WHERE parent_category_id IS NULL) c
CROSS JOIN (SELECT DISTINCT status FROM orders) o
ORDER BY c.name, o.status;
