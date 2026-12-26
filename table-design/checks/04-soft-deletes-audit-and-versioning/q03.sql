SELECT 'articles table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'articles'
)
UNION ALL
SELECT 'article_versions table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'article_versions'
)
UNION ALL
SELECT 'articles needs a PRIMARY KEY on article_id'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'articles'
    AND con.contype = 'p' AND att.attname = 'article_id'
)
UNION ALL
SELECT 'articles.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'articles' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'articles.body must exist'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'articles' AND column_name = 'body'
)
UNION ALL
SELECT 'articles.updated_at must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'articles' AND column_name = 'updated_at'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'article_versions needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'article_versions' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'article_versions.article_id must exist, be NOT NULL, and be a FOREIGN KEY referencing articles, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'article_versions' AND c.column_name = 'article_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'articles' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'article_versions.version_number must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'article_versions' AND column_name = 'version_number' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'article_versions.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'article_versions' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'article_versions.body must exist'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'article_versions' AND column_name = 'body'
)
UNION ALL
SELECT 'article_versions.created_at must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'article_versions' AND column_name = 'created_at'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'article_versions needs a UNIQUE constraint on (article_id, version_number)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'article_versions' AND con.contype = 'u'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['article_id', 'version_number']::name[]
);
