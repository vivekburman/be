SELECT 'categories table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'categories'
)
UNION ALL
SELECT 'category_paths table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'category_paths'
)
UNION ALL
SELECT 'categories needs a PRIMARY KEY on category_id'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'categories'
    AND con.contype = 'p' AND att.attname = 'category_id'
)
UNION ALL
SELECT 'categories.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'categories' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'category_paths.ancestor_id must be a FOREIGN KEY referencing categories, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'category_paths' AND kcu.column_name = 'ancestor_id'
    AND ccu.table_name = 'categories' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'category_paths.descendant_id must be a FOREIGN KEY referencing categories, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'category_paths' AND kcu.column_name = 'descendant_id'
    AND ccu.table_name = 'categories' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'category_paths.depth must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'category_paths' AND column_name = 'depth' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'category_paths needs a composite PRIMARY KEY on exactly (ancestor_id, descendant_id)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'category_paths' AND con.contype = 'p'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['ancestor_id', 'descendant_id']::name[]
);
