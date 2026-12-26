CREATE PROCEDURE apply_category_discount(p_category_id integer, p_discount_pct numeric)
LANGUAGE plpgsql
AS $$
BEGIN
  UPDATE products
  SET price = round(price * (1 - p_discount_pct / 100.0), 2)
  WHERE category_id = p_category_id;
END;
$$;

CALL apply_category_discount(9, 10);

SELECT name, price FROM products WHERE category_id = 9 ORDER BY name;
