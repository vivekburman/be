SELECT 'urls table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'urls'
)
UNION ALL
SELECT 'url_clicks table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'url_clicks'
)
UNION ALL
SELECT 'urls needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'urls' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'urls.short_code must exist, be NOT NULL, and be UNIQUE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'UNIQUE'
  WHERE c.table_schema = 'design' AND c.table_name = 'urls' AND c.column_name = 'short_code' AND c.is_nullable = 'NO'
)
UNION ALL
SELECT 'urls.long_url must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'urls' AND column_name = 'long_url' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'urls.created_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'urls' AND column_name = 'created_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'url_clicks needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'url_clicks' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'url_clicks.url_id must exist, be NOT NULL, and be a FOREIGN KEY referencing urls, ON DELETE CASCADE'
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
  WHERE c.table_schema = 'design' AND c.table_name = 'url_clicks' AND c.column_name = 'url_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'urls' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'url_clicks.clicked_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'url_clicks' AND column_name = 'clicked_at' AND column_default IS NOT NULL
);
