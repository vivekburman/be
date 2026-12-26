SELECT 'posts table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'posts'
)
UNION ALL
SELECT 'posts needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'posts' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'posts.author_id must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'posts' AND column_name = 'author_id' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'posts.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'posts' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'posts.created_at must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'posts' AND column_name = 'created_at'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'posts needs an index starting with (author_id, created_at), in that order'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_index idx
  JOIN pg_class trel ON trel.oid = idx.indrelid
  JOIN pg_namespace nsp ON nsp.oid = trel.relnamespace
  WHERE nsp.nspname = 'design' AND trel.relname = 'posts'
    AND (idx.indkey::int2[])[0:1] = ARRAY[
      (SELECT attnum FROM pg_attribute WHERE attrelid = trel.oid AND attname = 'author_id'),
      (SELECT attnum FROM pg_attribute WHERE attrelid = trel.oid AND attname = 'created_at')
    ]::int2[]
);
