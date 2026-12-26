WITH RECURSIVE category_path AS (
  SELECT category_id, name, parent_category_id, name AS path, 0 AS depth
  FROM categories
  WHERE parent_category_id IS NULL

  UNION ALL

  SELECT c.category_id, c.name, c.parent_category_id, cp.path || ' > ' || c.name AS path, cp.depth + 1
  FROM categories c
  JOIN category_path cp ON cp.category_id = c.parent_category_id
)
SELECT category_id, path, depth
FROM category_path
ORDER BY category_id;
