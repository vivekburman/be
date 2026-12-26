CREATE TABLE price_change_log (
  product_id integer,
  old_price numeric,
  new_price numeric
);

CREATE FUNCTION log_price_change()
RETURNS trigger
LANGUAGE plpgsql
AS $$
BEGIN
  INSERT INTO price_change_log (product_id, old_price, new_price)
  VALUES (old.product_id, old.price, new.price);
  RETURN new;
END;
$$;

CREATE TRIGGER trg_log_price_change
AFTER UPDATE ON products
FOR EACH ROW
WHEN (old.price IS DISTINCT FROM new.price)
EXECUTE FUNCTION log_price_change();

UPDATE products SET price = round(price * 1.10, 2) WHERE category_id = 9;
UPDATE products SET name = name || ' (v2)' WHERE category_id = 2;

SELECT count(*) FROM price_change_log;
