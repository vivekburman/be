-- Deterministic seed data. Safe to re-run after schema.sql.

-- ===== categories (hierarchical: 3 top-level, each with 3 children) =====
INSERT INTO categories (name, parent_category_id) VALUES
 ('Electronics', NULL),
 ('Home & Kitchen', NULL),
 ('Books', NULL);

INSERT INTO categories (name, parent_category_id) VALUES
 ('Laptops', 1), ('Phones', 1), ('Audio', 1),
 ('Cookware', 2), ('Furniture', 2), ('Decor', 2),
 ('Fiction', 3), ('Non-Fiction', 3), ('Children', 3);

-- ===== customers (40 rows) =====
WITH fn AS (SELECT ARRAY['Alice','Bob','Carlos','Diana','Ethan','Fiona','George','Hannah','Ivan','Julia',
                          'Kevin','Laura','Miguel','Nina','Oscar','Priya','Quinn','Rosa','Sam','Tara'] AS a),
     ln AS (SELECT ARRAY['Smith','Johnson','Garcia','Brown','Davis','Martinez','Wilson','Anderson','Taylor','Thomas',
                          'Moore','Jackson','Martin','Lee','Perez','Thompson','White','Harris','Clark','Lewis'] AS a),
     ci AS (SELECT ARRAY['New York','London','Toronto','Sydney','Berlin','Mumbai','Tokyo','Paris','Dublin','Austin'] AS a),
     co AS (SELECT ARRAY['USA','UK','Canada','Australia','Germany','India','Japan','France','Ireland','USA'] AS a)
INSERT INTO customers (first_name, last_name, email, city, country, signup_date)
SELECT
  fn.a[((i-1)%20)+1],
  ln.a[((i-1)%20)+1],
  lower(fn.a[((i-1)%20)+1]) || '.' || lower(ln.a[((i-1)%20)+1]) || i || '@example.com',
  CASE WHEN i % 13 = 0 THEN NULL ELSE ci.a[((i-1)%10)+1] END,
  co.a[((i-1)%10)+1],
  DATE '2022-01-01' + ((i*7) || ' days')::interval
FROM generate_series(1,40) AS i, fn, ln, ci, co;

-- ===== employees (10 rows, 1 CEO -> 2 managers -> 7 reports) =====
INSERT INTO employees (name, manager_id, title, hire_date, salary) VALUES
 ('Grace Hopper', NULL, 'CEO', '2015-01-10', 220000),
 ('Alan Turing', 1, 'VP Sales', '2016-03-01', 160000),
 ('Ada Lovelace', 1, 'VP Operations', '2016-06-15', 158000),
 ('Linus Torvalds', 2, 'Sales Rep', '2018-02-01', 72000),
 ('Margaret Hamilton', 2, 'Sales Rep', '2018-05-20', 74000),
 ('Donald Knuth', 2, 'Sales Rep', '2019-01-15', 70000),
 ('Barbara Liskov', 3, 'Ops Analyst', '2017-09-01', 85000),
 ('Edsger Dijkstra', 3, 'Ops Analyst', '2019-11-01', 83000),
 ('Katherine Johnson', 3, 'Ops Analyst', '2020-03-10', 81000),
 ('Tim Berners-Lee', 2, 'Sales Rep', '2021-07-01', 68000);

-- ===== products (60 rows across the 9 leaf categories) =====
WITH adj AS (SELECT ARRAY['Compact','Pro','Classic','Deluxe','Essential','Ultra','Smart','Portable','Premium','Basic'] AS a),
     noun AS (SELECT ARRAY['Laptop','Phone','Speaker','Headphones','Pan','Chair','Lamp','Novel','Guide','Blocks',
                            'Notebook','Tablet','Earbuds','Kettle','Desk','Mirror','Thriller','Manual','Puzzle','Case'] AS a)
INSERT INTO products (name, category_id, price, tags, attributes, description)
SELECT
  adj.a[((i-1)%10)+1] || ' ' || noun.a[((i-1)%20)+1],
  ((i-1) % 9) + 4,                                   -- cycles through the 9 leaf categories (ids 4..12)
  9.99 + ((i % 15) * 7.5),
  CASE WHEN i % 4 = 0 THEN ARRAY['sale','new'] WHEN i % 4 = 1 THEN ARRAY['new'] ELSE ARRAY['sale'] END,
  jsonb_build_object('color', (ARRAY['black','white','blue','red'])[((i-1)%4)+1], 'weight_kg', round((0.2 + (i%5)*0.3)::numeric,1)),
  'A ' || lower(adj.a[((i-1)%10)+1]) || ' item, model #' || i
FROM generate_series(1,60) AS i, adj, noun;

-- ===== orders (300 rows across 2023) =====
INSERT INTO orders (customer_id, employee_id, order_date, status)
SELECT
  ((i-1) % 40) + 1,
  (ARRAY[4,5,6,10])[((i-1) % 4) + 1],
  DATE '2023-01-01' + ((i * 1.2)::int || ' days')::interval,
  (ARRAY['pending','shipped','delivered','delivered','delivered','cancelled'])[((i-1) % 6) + 1]
FROM generate_series(1,300) AS i;

-- ===== order_items (2-3 items per order, ~700 rows) =====
INSERT INTO order_items (order_id, product_id, quantity, unit_price)
SELECT
  o.order_id,
  (((o.order_id + n) * 7) % 60) + 1 AS product_id,
  ((o.order_id + n) % 4) + 1 AS quantity,
  p.price
FROM orders o
JOIN LATERAL generate_series(0, 1 + (o.order_id % 2)) AS n ON true
JOIN products p ON p.product_id = (((o.order_id + n) * 7) % 60) + 1;

-- ===== payments (one per non-cancelled order, amount = order total) =====
INSERT INTO payments (order_id, payment_date, amount, method)
SELECT
  o.order_id,
  o.order_date + 1,
  SUM(oi.quantity * oi.unit_price),
  (ARRAY['credit_card','paypal','credit_card','bank_transfer'])[((o.order_id-1) % 4) + 1]
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
WHERE o.status <> 'cancelled'
GROUP BY o.order_id, o.order_date;

-- ===== reviews (~150 rows) =====
INSERT INTO reviews (product_id, customer_id, rating, review_text, review_date)
SELECT
  ((i-1) % 60) + 1,
  ((i * 3 - 1) % 40) + 1,
  ((i-1) % 5) + 1,
  (ARRAY['Not worth it.','Could be better.','Does the job.','Really happy with this!','Exceeded expectations!'])[((i-1) % 5) + 1],
  DATE '2023-02-01' + (i || ' days')::interval
FROM generate_series(1,150) AS i;
