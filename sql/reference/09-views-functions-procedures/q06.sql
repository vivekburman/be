ALTER TABLE products ADD COLUMN created_at timestamp NOT NULL DEFAULT '2020-01-01 00:00:00';
ALTER TABLE products ADD COLUMN updated_at timestamp NOT NULL DEFAULT '2020-01-01 00:00:00';

CREATE FUNCTION set_updated_at()
RETURNS trigger
LANGUAGE plpgsql
AS $$
BEGIN
  NEW.updated_at = clock_timestamp();
  RETURN NEW;
END;
$$;

CREATE TRIGGER trg_products_updated_at
BEFORE UPDATE ON products
FOR EACH ROW
EXECUTE FUNCTION set_updated_at();

SELECT updated_at = created_at AS still_equal_before_update FROM products WHERE product_id = 1;

UPDATE products SET price = price + 1 WHERE product_id = 1;

SELECT updated_at > created_at AS updated_at_advanced FROM products WHERE product_id = 1;
