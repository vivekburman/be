SELECT 'counter_shards table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'counter_shards'
)
UNION ALL
SELECT 'counter_shards.counter_name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'counter_shards' AND column_name = 'counter_name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'counter_shards.shard_id must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'counter_shards' AND column_name = 'shard_id' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'counter_shards.value must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'counter_shards' AND column_name = 'value'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'counter_shards needs a composite PRIMARY KEY on exactly (counter_name, shard_id)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'counter_shards' AND con.contype = 'p'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['counter_name', 'shard_id']::name[]
);
