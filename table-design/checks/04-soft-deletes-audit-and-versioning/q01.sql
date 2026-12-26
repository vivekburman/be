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
SELECT 'products.sku must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'products' AND column_name = 'sku' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'products.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'products' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'products.deleted_at must exist and be nullable'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'products' AND column_name = 'deleted_at' AND is_nullable = 'YES'
)
UNION ALL
SELECT 'products needs a UNIQUE partial index on sku WHERE deleted_at IS NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM pg_indexes
  WHERE schemaname = 'design' AND tablename = 'products'
    AND indexdef ILIKE '%UNIQUE%' AND indexdef ILIKE '%(sku)%' AND indexdef ILIKE '%deleted_at IS NULL%'
);
