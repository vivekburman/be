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
SELECT 'users.email must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'email' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'users needs a UNIQUE index on lower(email), not a plain UNIQUE constraint on email'
WHERE NOT EXISTS (
  SELECT 1 FROM pg_indexes
  WHERE schemaname = 'design' AND tablename = 'users'
    AND indexdef ILIKE '%UNIQUE%' AND indexdef ILIKE '%lower(email)%'
);
