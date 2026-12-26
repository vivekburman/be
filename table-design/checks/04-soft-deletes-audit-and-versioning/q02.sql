SELECT 'users table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'users'
)
UNION ALL
SELECT 'users needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'users' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'users.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'users.created_at must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'created_at'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'users.updated_at must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'updated_at'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'users needs a BEFORE UPDATE, FOR EACH ROW trigger that keeps updated_at current'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_trigger trg
  JOIN pg_class rel ON rel.oid = trg.tgrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_proc proc ON proc.oid = trg.tgfoid
  WHERE nsp.nspname = 'design' AND rel.relname = 'users'
    AND NOT trg.tgisinternal
    AND (trg.tgtype & 2) <> 0   -- BEFORE
    AND (trg.tgtype & 16) <> 0  -- UPDATE
    AND (trg.tgtype & 1) <> 0   -- FOR EACH ROW
    AND pg_get_functiondef(proc.oid) ILIKE '%updated_at%'
    AND pg_get_functiondef(proc.oid) ILIKE '%now()%'
);
