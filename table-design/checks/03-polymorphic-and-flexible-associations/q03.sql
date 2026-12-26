SELECT 'products table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'products'
)
UNION ALL
SELECT 'products needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'products' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'products.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'products' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'products.attributes must exist, be jsonb, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'products' AND column_name = 'attributes'
    AND udt_name = 'jsonb' AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'products needs a CHECK constraint requiring attributes to be a JSON object (jsonb_typeof(attributes) = ''object'')'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'products' AND con.contype = 'c'
    AND pg_get_constraintdef(con.oid) ILIKE '%jsonb_typeof%attributes%'
    AND pg_get_constraintdef(con.oid) ILIKE '%object%'
);
