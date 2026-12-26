SELECT 'orders table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables
  WHERE table_schema = 'design' AND table_name = 'orders'
)
UNION ALL
SELECT 'order_items table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables
  WHERE table_schema = 'design' AND table_name = 'order_items'
)
UNION ALL
SELECT 'orders needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'orders' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'order_items needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'order_items' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'orders.status must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'orders' AND column_name = 'status' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'orders.created_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'orders' AND column_name = 'created_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'order_items.product_name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'order_items' AND column_name = 'product_name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'order_items.unit_price must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'order_items' AND column_name = 'unit_price' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'order_items.quantity must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'order_items' AND column_name = 'quantity' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'order_items.quantity needs a CHECK constraint (quantity > 0)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'order_items'
    AND con.contype = 'c' AND att.attname = 'quantity'
)
UNION ALL
SELECT 'order_items.order_id must exist, be NOT NULL, and be a FOREIGN KEY referencing orders'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'order_items' AND c.column_name = 'order_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'orders'
)
UNION ALL
SELECT 'order_items.order_id''s foreign key must be ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'order_items' AND kcu.column_name = 'order_id'
    AND rc.delete_rule = 'CASCADE'
);
