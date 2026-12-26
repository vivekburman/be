CREATE FUNCTION orders_for_customer(p_customer_id integer)
RETURNS TABLE (order_id integer, status text)
LANGUAGE sql
AS $$
  SELECT order_id, status FROM orders WHERE customer_id = p_customer_id ORDER BY order_id;
$$;

SELECT * FROM orders_for_customer(2);
