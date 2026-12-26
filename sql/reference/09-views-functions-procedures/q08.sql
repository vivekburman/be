CREATE TABLE trigger_fire_log (kind text);

CREATE FUNCTION log_row_fire() RETURNS trigger LANGUAGE plpgsql AS $$
BEGIN
  INSERT INTO trigger_fire_log VALUES ('row');
  RETURN NULL;
END;
$$;

CREATE FUNCTION log_statement_fire() RETURNS trigger LANGUAGE plpgsql AS $$
BEGIN
  INSERT INTO trigger_fire_log VALUES ('statement');
  RETURN NULL;
END;
$$;

CREATE TRIGGER trg_row_level
AFTER UPDATE ON products
FOR EACH ROW
EXECUTE FUNCTION log_row_fire();

CREATE TRIGGER trg_statement_level
AFTER UPDATE ON products
FOR EACH STATEMENT
EXECUTE FUNCTION log_statement_fire();

UPDATE products SET price = price + 1 WHERE category_id = 9;

SELECT kind, count(*) FROM trigger_fire_log GROUP BY kind ORDER BY kind;
