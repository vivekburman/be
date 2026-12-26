SELECT
  count(*) FILTER (WHERE attributes ? 'color') AS has_color,
  count(*) FILTER (WHERE attributes ? 'discontinued') AS has_discontinued
FROM products;
