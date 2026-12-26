SELECT 'rate_limit_counters table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'rate_limit_counters'
)
UNION ALL
SELECT 'rate_limit_counters.api_key must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'rate_limit_counters' AND column_name = 'api_key' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'rate_limit_counters.window_start must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'rate_limit_counters' AND column_name = 'window_start' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'rate_limit_counters.request_count must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'rate_limit_counters' AND column_name = 'request_count'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'rate_limit_counters needs a composite PRIMARY KEY on exactly (api_key, window_start)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'rate_limit_counters' AND con.contype = 'p'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['api_key', 'window_start']::name[]
);
