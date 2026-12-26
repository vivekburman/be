CREATE FUNCTION customer_lifetime_value(p_customer_id integer)
RETURNS numeric
LANGUAGE plpgsql
AS $$
DECLARE
  total numeric;
BEGIN
  SELECT coalesce(sum(amount), 0) INTO total
  FROM payments p
  JOIN orders o ON o.order_id = p.order_id
  WHERE o.customer_id = p_customer_id;
  RETURN total;
END;
$$;

SELECT customer_lifetime_value(1) AS ltv;
