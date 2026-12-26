SELECT 'users table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'users'
)
UNION ALL
SELECT 'notifications table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'notifications'
)
UNION ALL
SELECT 'users.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'notifications needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'notifications' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'notifications.user_id must exist, be NOT NULL, and be a FOREIGN KEY referencing users, ON DELETE CASCADE'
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
  WHERE c.table_schema = 'design' AND c.table_name = 'notifications' AND c.column_name = 'user_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'users' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'notifications.type must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'notifications' AND column_name = 'type' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'notifications.payload must exist, be jsonb, and be nullable'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'notifications' AND column_name = 'payload'
    AND udt_name = 'jsonb' AND is_nullable = 'YES'
)
UNION ALL
SELECT 'notifications.read_at must exist and be nullable'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'notifications' AND column_name = 'read_at' AND is_nullable = 'YES'
)
UNION ALL
SELECT 'notifications.created_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'notifications' AND column_name = 'created_at' AND column_default IS NOT NULL
);
